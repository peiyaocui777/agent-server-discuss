package com.kernel.server.discuss.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kernel.server.discuss.config.DifyConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Dify API客户端
 * 用于调用Dify工作流平台（支持SSE流式输出）
 * 
 * @author kernel
 */
@Component
public class DifyClient {

    private static final Logger log = LoggerFactory.getLogger(DifyClient.class);

    private final WebClient webClient;
    private final DifyConfig config;
    private final ObjectMapper objectMapper;

    public DifyClient(DifyConfig config) {
        this.config = config;
        this.objectMapper = new ObjectMapper();
        this.webClient = WebClient.builder()
                .baseUrl(config.getUrl() != null ? config.getUrl() : "https://api.dify.ai")
                .defaultHeader("Content-Type", "application/json")
                .build();
    }

    /**
     * 调用工作流（阻塞模式）
     * 
     * @param inputs 输入参数Map
     * @param user 用户标识
     * @param apiKey 工作流专用API Key
     * @return 工作流输出结果
     */
    public String runWorkflowBlocking(Map<String, Object> inputs, String user, String apiKey) {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("inputs", inputs);
        requestBody.put("response_mode", "blocking");
        requestBody.put("user", user);

        try {
            String response = webClient.post()
                    .uri("/workflows/run")
                    .header("Authorization", "Bearer " + apiKey)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .timeout(Duration.ofMillis(config.getReadTimeout()))
                    .block();

            return extractOutputFromResponse(response);
        } catch (Exception e) {
            log.error("[DifyClient] 工作流调用失败: {}", e.getMessage(), e);
            throw new RuntimeException("Dify工作流调用失败: " + e.getMessage(), e);
        }
    }

    /**
     * 调用大纲生成工作流（阻塞模式）
     */
    public String runOutlineWorkflow(Map<String, Object> inputs, String user) {
        return runWorkflowBlocking(inputs, user, config.getOutlineApiKey());
    }

    /**
     * 调用报告生成工作流（阻塞模式）
     */
    public String runReportWorkflow(Map<String, Object> inputs, String user) {
        return runWorkflowBlocking(inputs, user, config.getReportApiKey());
    }

    /**
     * 调用工作流（流式模式）
     * 
     * @param inputs 输入参数Map
     * @param user 用户标识
     * @param apiKey 工作流专用API Key
     * @param chunkConsumer 流式片段消费者（接收text_chunk事件）
     * @return 完整输出文本的Mono
     */
    public Mono<String> runWorkflowStreaming(
            Map<String, Object> inputs,
            String user,
            String apiKey,
            Consumer<String> chunkConsumer) {

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("inputs", inputs);
        requestBody.put("response_mode", "streaming");
        requestBody.put("user", user);

        StringBuilder fullOutput = new StringBuilder();

        return webClient.post()
                .uri("/workflows/run")
                .header("Authorization", "Bearer " + apiKey)
                .accept(MediaType.TEXT_EVENT_STREAM)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToFlux(String.class)
                .timeout(Duration.ofMillis(config.getReadTimeout()))
                .doOnNext(sseEvent -> {
                    // 解析SSE事件
                    String textChunk = parseSSEEvent(sseEvent);
                    if (textChunk != null && !textChunk.isEmpty()) {
                        fullOutput.append(textChunk);
                        if (chunkConsumer != null) {
                            chunkConsumer.accept(textChunk);
                        }
                    }
                })
                .doOnError(e -> log.error("[DifyClient] 流式调用错误: {}", e.getMessage()))
                .then(Mono.fromSupplier(fullOutput::toString));
    }

    /**
     * 调用引导讨论工作流（流式模式）
     */
    public Mono<String> runDiscussWorkflowStreaming(
            Map<String, Object> inputs,
            String user,
            Consumer<String> chunkConsumer) {
        return runWorkflowStreaming(inputs, user, config.getDiscussApiKey(), chunkConsumer);
    }

    /**
     * 调用工作流（流式模式，返回Flux）
     * 
     * @param inputs 输入参数Map
     * @param user 用户标识
     * @param apiKey 工作流专用API Key
     * @return 流式文本片段的Flux
     */
    public Flux<String> runWorkflowStreamingFlux(Map<String, Object> inputs, String user, String apiKey) {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("inputs", inputs);
        requestBody.put("response_mode", "streaming");
        requestBody.put("user", user);

        return webClient.post()
                .uri("/workflows/run")
                .header("Authorization", "Bearer " + apiKey)
                .accept(MediaType.TEXT_EVENT_STREAM)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToFlux(String.class)
                .timeout(Duration.ofMillis(config.getReadTimeout()))
                .mapNotNull(this::parseSSEEvent)
                .filter(chunk -> !chunk.isEmpty());
    }

    /**
     * 解析SSE事件，提取文本内容
     * 
     * Dify SSE事件格式：
     * data: {"event":"text_chunk","data":{"text":"..."}}
     * data: {"event":"workflow_finished","data":{"outputs":{"result":"..."}}}
     */
    private String parseSSEEvent(String sseEvent) {
        if (sseEvent == null || sseEvent.isEmpty()) {
            return null;
        }

        // 移除 "data: " 前缀
        String jsonData = sseEvent;
        if (sseEvent.startsWith("data: ")) {
            jsonData = sseEvent.substring(6);
        } else if (sseEvent.startsWith("data:")) {
            jsonData = sseEvent.substring(5);
        }

        jsonData = jsonData.trim();
        if (jsonData.isEmpty() || jsonData.equals("[DONE]")) {
            return null;
        }

        try {
            JsonNode root = objectMapper.readTree(jsonData);
            String eventType = root.path("event").asText();

            if ("text_chunk".equals(eventType)) {
                // 文本片段事件
                return root.path("data").path("text").asText("");
            } else if ("workflow_finished".equals(eventType)) {
                // 工作流完成事件，可能包含最终输出
                JsonNode outputs = root.path("data").path("outputs");
                if (outputs.has("result")) {
                    return outputs.path("result").asText("");
                }
            }
            // 其他事件类型暂不处理
            return null;
        } catch (JsonProcessingException e) {
            log.warn("[DifyClient] SSE事件解析失败: {}", jsonData);
            return null;
        }
    }

    /**
     * 从阻塞模式响应中提取输出
     */
    private String extractOutputFromResponse(String response) {
        if (response == null || response.isEmpty()) {
            return "";
        }
        try {
            JsonNode root = objectMapper.readTree(response);
            JsonNode outputs = root.path("data").path("outputs");
            
            // 尝试多个可能的输出字段名
            if (outputs.has("result")) {
                return outputs.path("result").asText("");
            } else if (outputs.has("framework_json")) {
                return outputs.path("framework_json").asText("");
            } else if (outputs.has("report_result")) {
                return outputs.path("report_result").asText("");
            }
            
            // 返回整个outputs的JSON字符串
            return outputs.toString();
        } catch (JsonProcessingException e) {
            log.warn("[DifyClient] 响应解析失败: {}", response);
            return response;
        }
    }

    /**
     * 获取配置
     */
    public DifyConfig getConfig() {
        return config;
    }
}
