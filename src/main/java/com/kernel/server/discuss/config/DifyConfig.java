package com.kernel.server.discuss.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Dify API配置
 * 每个工作流使用独立的API Key
 * 
 * @author kernel
 */
@Configuration
@ConfigurationProperties(prefix = "dify.api")
public class DifyConfig {

    /** Dify API URL（如：http://192.168.1.100/v1） */
    private String url;

    /** 大纲生成工作流 API Key */
    private String outlineApiKey;

    /** 引导讨论工作流 API Key */
    private String discussApiKey;

    /** 报告生成工作流 API Key */
    private String reportApiKey;

    /** 连接超时时间（毫秒） */
    private Long connectTimeout = 30000L;

    /** 读取超时时间（毫秒） */
    private Long readTimeout = 120000L;

    // Getters and Setters

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getOutlineApiKey() {
        return outlineApiKey;
    }

    public void setOutlineApiKey(String outlineApiKey) {
        this.outlineApiKey = outlineApiKey;
    }

    public String getDiscussApiKey() {
        return discussApiKey;
    }

    public void setDiscussApiKey(String discussApiKey) {
        this.discussApiKey = discussApiKey;
    }

    public String getReportApiKey() {
        return reportApiKey;
    }

    public void setReportApiKey(String reportApiKey) {
        this.reportApiKey = reportApiKey;
    }

    public Long getConnectTimeout() {
        return connectTimeout;
    }

    public void setConnectTimeout(Long connectTimeout) {
        this.connectTimeout = connectTimeout;
    }

    public Long getReadTimeout() {
        return readTimeout;
    }

    public void setReadTimeout(Long readTimeout) {
        this.readTimeout = readTimeout;
    }
}
