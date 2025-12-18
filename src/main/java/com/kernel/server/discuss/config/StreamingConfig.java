package com.kernel.server.discuss.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 流式输出配置
 * 
 * @author kernel
 */
@Configuration
@ConfigurationProperties(prefix = "outline.streaming")
public class StreamingConfig {

    /** 各级节点延迟配置 */
    private DelayConfig delay = new DelayConfig();

    /** 随机波动配置 */
    private RandomConfig random = new RandomConfig();

    public static class DelayConfig {
        private int level1 = 1000;
        private int level2 = 650;
        private int level3 = 400;
        private int level4 = 250;
        private int level5 = 200;
        // TODO: getter/setter
    }

    public static class RandomConfig {
        private boolean enabled = true;
        private double variation = 0.3;
        // TODO: getter/setter
    }

    // TODO: getter/setter
}
