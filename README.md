# 启发式讨论智能体服务 (agent-server-discuss)

## 简介

本服务是浙大智能体微服务平台的讨论智能体模块，基于Kernel框架开发，集成Dify工作流实现启发式教学讨论。

## 功能

- 五级大纲生成 - 调用Dify工作流生成递进式学习大纲
- 启发式讨论 - WebSocket实时对话，AI引导学习
- 会话管理 - 学习进度跟踪与对话历史
- 报告生成 - 讨论总结与评估报告

## 技术栈

- Spring Boot 3.x
- Spring Cloud (Nacos)
- WebSocket
- MyBatis
- Dify API

## 目录结构

```
src/main/java/com/kernel/server/discuss/
├── controller/     # 接口层
├── service/        # 服务层
├── mapper/         # 数据访问层
├── domain/         # 实体/DTO/VO
├── client/         # 外部API客户端(Dify)
├── handler/        # WebSocket处理器
├── config/         # 配置类
└── utils/          # 工具类
```

## 配置

### Nacos配置

在Nacos添加 `agent-server-discuss-dev.yml`:

```yaml
# Dify API配置
dify:
  api:
    url: https://api.dify.ai/v1
    key: your-api-key
    outline-workflow-id: your-workflow-id
    guide-workflow-id: your-guide-workflow-id

# 流式输出速度配置
outline:
  streaming:
    level1-delay: 1000
    level2-delay: 650
    level3-delay: 400
    level4-delay: 250
    level5-delay: 200
```

## 启动

```bash
mvn spring-boot:run
```

## 端口

默认端口: `8085`

## 相关文档

- [启发式讨论设计文档](../../Doc/discuss.md)
