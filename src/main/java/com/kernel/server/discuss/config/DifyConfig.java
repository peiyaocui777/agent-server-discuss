package com.kernel.server.discuss.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Dify API配置
 * 
 * @author kernel
 */
@Configuration
@ConfigurationProperties(prefix = "dify.api")
public class DifyConfig {

    /** Dify API URL */
    private String url;

    /** Dify API Key */
    private String key;

    /** 大纲工作流ID */
    private String outlineWorkflowId;

    /** 引导工作流ID */
    private String guideWorkflowId;

    // TODO: 补充getter/setter
}
