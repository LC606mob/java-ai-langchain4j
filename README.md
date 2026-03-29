
---

# 🤖 硅谷小智 (Guigu Xiaozhi) - AI 智能助手

这是一个基于 **LangChain4j** 框架构建的全栈 AI 助手项目。它利用 **RAG (检索增强生成)** 技术，将私有知识库与大语言模型结合，提供精准的问答服务。本项目已完成从传统的云端向量库（Pinecone）到本地高性能向量库（Redis Stack）的迁移，并支持全容器化部署。

## 🌟 核心特性

* **双模型支持**：集成阿里云百炼 (DashScope) 通义千问系列与 OpenAI 模型。
* **RAG 检索增强**：支持 `.txt`, `.md`, `.pdf` 等多种格式的文档解析与向量化存储。
* **Pinecone 向量存储**：使用Pinecone作为向量数据库，实现极速相似度检索。
* **持久化记忆**：利用 MongoDB 存储聊天历史，确保对话上下文的连贯性。
* **前后端分离**：后端采用 Spring Boot 3.2.6，前端采用 Vue 3 + Vite 现代开发栈。
* **全栈容器化**：提供一键式 Docker Compose 部署方案。

---

## 🛠️ 技术栈

### 后端 (Backend)
* **核心框架**：JDK 17, Spring Boot 3.2.6
* **AI 框架**：LangChain4j 1.0.0-beta3
* **向量存储**：Pinecone
* **数据库**：MySQL (业务数据), MongoDB (聊天记忆)
* **ORM**：MyBatis-Plus

### 前端 (Frontend)
* **框架**：Vue 3
* **构建工具**：Vite
* **通信**：Axios (支持 Docker 内部代理)

---

## 🚀 快速开始

### 1. 环境准备
确保你的开发环境已安装：
* **Docker & Docker Compose**
* **Maven 3.8+**
* **IntelliJ IDEA** 

### 2. 环境变量配置
为了安全起见，API Key 请配置在环境变量中。

* **Windows**（环境变量里面配置）:
    ```bash
    setx DASH_SCOPE_API_KEY "你的百炼API密钥"
    ```
    ```bash
    setx PINECONE_API_KEY "你的PINECONE向量数据库API密钥"
    ```
### 3. 数据库部署（都整合到 docker-compose.yml了，一键启动即可）
* mysql:这里将宿主机端口设为 3307，密码设为 123456
* mongodb:用于存储 chat_memory_db 聊天记忆数据


### 4. 一键启动
在项目根目录下，执行以下命令启动所有中间件及前端工程：

```bash
docker-compose up -d
```

### 4. 后端配置
检查 `src/main/resources/application.yml`，确保模型与数据库连接配置正确：

```yaml
langchain4j:
  community:
    dashscope:
      chat-model:
        api-key: ${DASH_SCOPE_API_KEY}
        model-name: qwen-max
```

---

## 📂 项目结构

```text
java-ai-langchain4j
├── src/main/java          # Spring Boot 后端源码
│   ├── assistant         # AI 助手逻辑
│   ├── config            # Redis/向量库配置
│   └── XiaozhiApp.java   # 项目启动类
├── src/main/resources
│   ├── knowledge         # 私有知识库文档 (.md, .pdf)
│   ├── web.xiaozhi-ui    # 前端工程源码 (Vue 3 + Vite)
│   └── application.yml   # 核心配置文件
├── docker-compose.yml     # 容器编排文件
└── pom.xml                # Maven 依赖配置
```

---

## ⚠️ 开发注意事项


* **跨容器通信**：前端在 Docker 中运行，通过 `/api` 代理访问后端时，`target` 已设置为 `http://host.docker.internal:8080` 以兼容宿主机运行模式。
* **依赖版本**：务必保持 `langchain4j-*` 所有依赖版本为 `1.0.0-beta3`，以防 `Metadata` 类冲突。

---

## 👤 开发者
* **Name**: Chen Liang
* **Major**: 信息安全 (Information Security)

---

**你想让我再帮你补充一个“功能演示”或“接口说明”的章节吗？**