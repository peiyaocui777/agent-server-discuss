package com.kernel.server.discuss.config;

import com.kernel.server.discuss.handler.DiscussWebSocketHandler;
import com.kernel.server.discuss.handler.OutlineWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

/**
 * WebSocket配置
 * 
 * @author kernel
 */
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final DiscussWebSocketHandler discussWebSocketHandler;
    private final OutlineWebSocketHandler outlineWebSocketHandler;

    public WebSocketConfig(DiscussWebSocketHandler discussWebSocketHandler,
            OutlineWebSocketHandler outlineWebSocketHandler) {
        this.discussWebSocketHandler = discussWebSocketHandler;
        this.outlineWebSocketHandler = outlineWebSocketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(discussWebSocketHandler, "/ws/discuss").setAllowedOrigins("*");
        registry.addHandler(outlineWebSocketHandler, "/ws/outline").setAllowedOrigins("*");
    }
}
