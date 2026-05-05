# SmartOpsAgent

<p align="center">
  <strong>企业级智能运维与对话助手</strong><br>
  多语言实现 · RAG 知识库 · AIOps 智能诊断 · MCP 工具协议
</p>

<p align="center">
  <a href="#backend-java"><img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk" alt="Java 17"></a>
  <a href="#backend-go"><img src="https://img.shields.io/badge/Go-1.24-blue?logo=go" alt="Go 1.24"></a>
  <a href="#backend-python"><img src="https://img.shields.io/badge/Python-3.11+-green?logo=python" alt="Python 3.11+"></a>
  <img src="https://img.shields.io/badge/License-MIT-blue.svg" alt="License: MIT">
</p>

---

## 目录

- [项目简介](#项目简介)
- [核心特性](#核心特性)
- [项目结构](#项目结构)
- [快速开始](#快速开始)
  - [Java 版](#java-版)
  - [Go 版](#go-版)
  - [Python 版](#python-版)
- [统一技术依赖](#统一技术依赖)
- [API 接口对照](#api-接口对照)
- [环境变量说明](#环境变量说明)
- [前端界面](#前端界面)
- [开发建议](#开发建议)
- [常见问题](#常见问题)
- [许可证](#许可证)

---

## 项目简介

SmartOpsAgent 是一套面向企业级场景的智能运维（AIOps）与对话助手解决方案，提供 Java、Go、Python 三种主流技术栈的完整生产实现。系统核心能力覆盖：

- **RAG 知识库问答**：基于 Milvus 向量数据库的检索增强生成，支持文档上传、自动索引、多轮对话
- **AIOps 智能故障诊断**：Plan-Execute-Replan 架构，自动分析告警、查询日志、生成诊断报告
- **多 Agent 协作**：工具调用（日志查询、监控数据、时间工具、文档检索）与 MCP 协议集成
- **流式对话输出**：SSE 实时流式响应，媲美 ChatGPT 的交互体验

无论是需要与现有 Spring 微服务生态集成，还是追求 Go 的高性能部署，或是利用 Python 快速迭代算法，SmartOpsAgent 都提供了对应的生产级参考实现。

---

## 核心特性

| 特性 | Java | Go | Python |
|------|:--:|:--:|:--:|
| RAG 智能问答 | ✅ | ✅ | ✅ |
| AIOps 故障诊断 | ✅ | ✅ | ✅ |
| 流式 SSE 输出 | ✅ | ✅ | ✅ |
| 文件上传 & 知识库管理 | ✅ | ✅ | ✅ |
| MCP 工具协议 | - | ✅ | ✅ |
| 前端对话界面 | ✅ | ✅ | ✅ |
| Docker 一键部署 | ✅ | ✅ | ✅ |

---

## 项目结构

```
SmartOpsAgent/
├── README.md                          # 本文件
├── LICENSE                            # MIT 许可证
├── docs/                              # 共享文档与知识库
│   ├── knowledge-base/                # 统一运维知识库（Markdown）
│   │   ├── cpu_high_usage.md
│   │   ├── disk_high_usage.md
│   │   ├── memory_high_usage.md
│   │   ├── service_unavailable.md
│   │   └── slow_response.md
│   ├── architecture.md                # 架构设计说明（待补充）
│   └── api-spec.md                    # 统一 API 规范（待补充）
│
├── frontend/                          # 统一前端界面（静态 HTML/JS/CSS）
│   ├── index.html
│   ├── app.js
│   └── styles.css
│
├── backend-java/                      # Java 生产版本（Spring Boot + Spring AI）
│   ├── src/main/java/com/smartops/agent/...
│   ├── pom.xml
│   ├── Makefile
│   ├── vector-database.yml
│   └── README.md
│
├── backend-go/                        # Go 生产版本（GoFrame + Eino）
│   ├── internal/... api/... utility/...
│   ├── frontend/                      # Go 版自带前端
│   ├── go.mod
│   ├── manifest/
│   └── README.md
│
├── backend-python/                    # Python 生产版本（FastAPI + LangChain）
│   ├── app/                           # FastAPI 应用核心
│   ├── mcp_servers/                   # MCP 日志/监控服务
│   ├── frontend/                      # Python 版自带前端
│   ├── pyproject.toml
│   ├── Makefile
│   ├── vector-database.yml
│   └── README.md
│
├── sdk-springboot/                    # Spring Boot 最小示例
│   └── src/main/java/com/example/...
│
└── sdk-python/                        # Python 最小示例
    └── main.py
```

---

## 快速开始

### 前置条件

1. **阿里云 DashScope API Key**
   - 注册地址：https://dashscope.aliyun.com/
   - 获取 API Key 后配置到对应版本的环境变量或配置文件中

2. **Docker & Docker Compose**
   - 用于启动 Milvus 向量数据库
   - 安装地址：https://docs.docker.com/get-docker/

3. **对应语言运行时**
   - Java：JDK 17 + Maven 3.9+
   - Go：Go 1.24+
   - Python：Python 3.11+（推荐 uv）

---

### Java 版

**技术栈**：Java 17 · Spring Boot 3.2 · Spring AI · DashScope · Milvus

```bash
cd backend-java

# 1. 配置环境变量
export DASHSCOPE_API_KEY=your-api-key

# 2. 一键初始化（启动 Milvus + 编译 + 启动服务 + 上传知识库）
make init

# 3. 访问服务
# Web 界面：http://localhost:9900
# API 文档：http://localhost:9900/swagger-ui.html
```

**手动启动**：
```bash
# 启动 Milvus
docker compose -f vector-database.yml up -d

# 编译并启动
mvn clean install
mvn spring-boot:run

# 上传知识库文档
make upload
```

**关键配置**（`src/main/resources/application.yml`）：
```yaml
server:
  port: 9900

spring:
  ai:
    dashscope:
      api-key: ${DASHSCOPE_API_KEY}

milvus:
  host: localhost
  port: 19530
```

---

### Go 版

**技术栈**：Go 1.24 · GoFrame v2.7 · CloudWeGo Eino · Milvus SDK Go

```bash
cd backend-go

# 1. 安装依赖
go mod tidy

# 2. 配置 API Key
# 编辑 manifest/config/config.yaml 填入你的 key

# 3. 启动服务
go run main.go

# 4. 访问服务
# 后端 API：http://localhost:6872
# 前端界面：打开 frontend/index.html 或使用 python3 -m http.server 8080
```

**关键配置**（`manifest/config/config.yaml`）：
```yaml
ds_think_chat_model:
  api_key: "your-api-key"
  base_url: "https://dashscope.aliyuncs.com/compatible-mode/v1"
  model: "qwen-max"

doubao_embedding_model:
  api_key: "your-api-key"
  base_url: "https://dashscope.aliyuncs.com/compatible-mode/v1"
  model: "text-embedding-v4"
```

---

### Python 版

**技术栈**：Python 3.11+ · FastAPI · LangChain · LangGraph · MCP · Milvus

```bash
cd backend-python

# 1. 安装 uv（推荐）
pip install uv

# 2. 创建虚拟环境并安装依赖
uv venv
.venv\Scripts\activate      # Windows
# source .venv/bin/activate  # Linux/macOS
uv pip install -e .

# 3. 配置环境变量
copy .env.example .env
# 编辑 .env 填入 DASHSCOPE_API_KEY

# 4. 一键初始化
make init

# 5. 访问服务
# Web 界面：http://localhost:9900
# API 文档：http://localhost:9900/docs
```

**Windows 一键启动**：
```powershell
.\start-windows.bat   # 启动所有服务
.\stop-windows.bat    # 停止所有服务
```

---

## 统一技术依赖

| 组件 | 用途 | 版本建议 |
|------|------|----------|
| **DashScope** | 阿里云大模型 API（通义千问） | 最新 |
| **Milvus** | 向量数据库（RAG 检索） | 2.4+ |
| **Docker** | 基础设施部署 | 24.0+ |
| **MCP** | 模型上下文协议（工具调用） | Python/Go 支持 |

---

## API 接口对照

### 核心接口

| 功能 | 方法 | Java 版 | Go 版 | Python 版 |
|------|------|---------|-------|-----------|
| 普通对话 | POST | `/api/chat` | `/api/chat` | `/api/chat` |
| 流式对话 | POST | `/api/chat_stream` | `/api/chat` | `/api/chat_stream` |
| AIOps 诊断 | POST | `/api/ai_ops` | - | `/api/aiops` |
| 文件上传 | POST | `/api/upload` | `/api/upload` | `/api/upload` |
| 健康检查 | GET | `/milvus/health` | - | `/api/health` |
| 默认端口 | - | `9900` | `6872` | `9900` |

### 使用示例

**普通对话**：
```bash
curl -X POST http://localhost:9900/api/chat \
  -H "Content-Type: application/json" \
  -d '{"Id":"session-123","Question":"什么是向量数据库？"}'
```

**流式对话**：
```bash
curl -X POST http://localhost:9900/api/chat_stream \
  -H "Content-Type: application/json" \
  -d '{"Id":"session-123","Question":"什么是向量数据库？"}' \
  --no-buffer
```

**AIOps 诊断**：
```bash
curl -X POST http://localhost:9900/api/aiops \
  -H "Content-Type: application/json" \
  -d '{"session_id":"session-123"}' \
  --no-buffer
```

**文件上传**：
```bash
curl -X POST http://localhost:9900/api/upload \
  -F "file=@docs/knowledge-base/cpu_high_usage.md"
```

---

## 环境变量说明

### Java 版

| 变量名 | 必填 | 说明 |
|--------|:--:|------|
| `DASHSCOPE_API_KEY` | ✅ | 阿里云 DashScope API Key |

### Go 版

配置方式：`manifest/config/config.yaml` 文件

| 配置项 | 必填 | 说明 |
|--------|:--:|------|
| `ds_think_chat_model.api_key` | ✅ | 大模型 API Key |
| `doubao_embedding_model.api_key` | ✅ | Embedding 模型 API Key |

### Python 版

配置方式：`.env` 文件

| 变量名 | 必填 | 默认值 | 说明 |
|--------|:--:|:--:|------|
| `DASHSCOPE_API_KEY` | ✅ | - | 阿里云 DashScope API Key |
| `DASHSCOPE_API_BASE` | - | `https://dashscope.aliyuncs.com/compatible-mode/v1` | API 基础地址 |
| `DASHSCOPE_MODEL` | - | `qwen-max` | 模型名称 |
| `MILVUS_HOST` | - | `localhost` | Milvus 主机 |
| `MILVUS_PORT` | - | `19530` | Milvus 端口 |
| `RAG_TOP_K` | - | `3` | 检索 top-k |
| `CHUNK_MAX_SIZE` | - | `800` | 文档分片大小 |
| `CHUNK_OVERLAP` | - | `100` | 分片重叠大小 |

---

## 前端界面

项目提供统一的前端对话界面，支持：

- **普通对话模式**：传统请求-响应
- **流式对话模式**：实时 SSE 流式输出
- **文件上传**：支持 PDF、TXT、MD、CSV、DOC、DOCX 格式，最大 50MB
- **拖拽上传**：直接拖拽文件到上传区域

**启动前端**：
```bash
cd frontend
python3 -m http.server 8080
# 打开 http://localhost:8080
```

各后端版本目录下也保留了独立的前端，可直接打开 `index.html` 使用。

---

## 开发建议

| 场景 | 推荐版本 | 理由 |
|------|----------|------|
| 现有 Spring 微服务生态 | **Java 版** | 无缝集成，企业级稳定 |
| 高性能、轻量部署 | **Go 版** | 资源占用低，Eino 框架灵活 |
| 快速原型、算法迭代 | **Python 版** | LangChain 生态丰富，开发效率高 |
| 学习最简 LLM 调用 | **SDK 示例** | 代码最少，核心逻辑清晰 |

---

## 常见问题

### Q: 三版本的数据可以互通吗？
A: 各版本使用独立的 Milvus collection 名称，默认不互通。如需互通，可统一 collection 名称和向量维度。

### Q: 可以同时运行多个后端吗？
A: 可以，但需修改端口避免冲突（Java/Python 默认 9900，Go 默认 6872）。

### Q: 如何添加自定义工具？
A: 各版本均在 `agent/tool/` 或 `app/tools/` 目录下实现，参考现有工具即可扩展。

### Q: 前端调用的是哪个后端？
A: 前端默认调用 `localhost:9900`。如需切换后端，修改前端 `app.js` 中的 `BASE_URL`。

---

## 许可证

MIT License

---

> **提示**：各后端子目录内包含更详细的独立 README 与启动指南，进入对应目录查看即可。
