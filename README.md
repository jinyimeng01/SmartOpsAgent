# SmartOpsAgent

> 企业级智能运维与对话助手 - 多语言实现合集

## 📖 项目简介

SmartOpsAgent 是一个面向企业级场景的智能运维（AIOps）与对话助手项目合集，包含 Java、Go、Python 三个主流技术栈的完整实现，以及对应的基础 Demo 示例。项目核心能力覆盖 **RAG 知识库问答**、**AIOps 智能故障诊断**、**多 Agent 协作** 等企业级需求。

---

## 📦 Release 版本说明

| Release | 技术栈 | 核心特性 |
|---------|--------|----------|
| [backend-java](backend-java) | Java / Spring Boot / Spring AI | RAG 问答 + AIOps 运维，基于 Spring AI 生态 |
| [backend-go](backend-go) | Go / GoFrame / Eino | Go 语言重构版，集成 Eino 框架与前端界面 |
| [backend-python](backend-python) | Python / FastAPI / LangChain | 功能最完整的 Python 版，支持 MCP 协议 |

---

## 🗂️ 项目结构

```
SmartOpsAgent/
├── README.md                          # 统一入口文档
├── LICENSE                            # MIT License
├── docker-compose.yml                 # 统一基础设施（Milvus）
├── docs/                              # 共享文档与知识库
│   ├── architecture.md                # 架构设计说明
│   ├── api-spec.md                    # 统一 API 规范
│   └── knowledge-base/                # 统一运维知识库
│       ├── cpu_high_usage.md
│       ├── disk_high_usage.md
│       ├── memory_high_usage.md
│       ├── service_unavailable.md
│       └── slow_response.md
│
├── frontend/                          # 统一前端（多语言后端共用）
│   ├── index.html
│   ├── app.js
│   └── styles.css
│
├── backend-java/                      # Java 生产版本
│   ├── src/main/java/com/smartops/agent/...
│   ├── pom.xml
│   ├── Makefile
│   └── README.md
│
├── backend-go/                        # Go 生产版本
│   ├── internal/...
│   ├── api/...
│   ├── frontend/...
│   ├── go.mod
│   └── README.md
│
├── backend-python/                    # Python 生产版本
│   ├── app/...
│   ├── mcp_servers/...
│   ├── frontend/...
│   ├── pyproject.toml
│   ├── Makefile
│   └── README.md
│
├── sdk-springboot/                    # Spring Boot 最小示例
│   └── ...
│
└── sdk-python/                        # Python 最小示例
    └── ...
```

---

## 🚀 各版本核心能力

### 1. Java 版 - SmartOpsAgent (Spring Boot)

**定位**: 企业级 Java 生态的智能问答与运维系统

**技术栈**:
- Java 17 + Spring Boot 3.2.0
- Spring AI + DashScope (通义千问)
- Milvus 2.6.10 向量数据库

**核心模块**:
- `RAG 智能问答` - 向量检索 + 多轮对话 + 流式输出
- `AIOps 智能运维` - Planner-Executor-Replanner 架构，自动告警分析与报告生成
- `工具集成` - 文档检索、告警查询、日志分析、时间工具
- `Web 界面` - 内置测试页面 + RESTful API

**快速启动**:
```bash
cd backend-java
export DASHSCOPE_API_KEY=your-api-key
make init      # 一键启动 Milvus + 服务 + 文档上传
```

---

### 2. Go 版 - SmartOpsAgent (GoFrame + Eino)

**定位**: 高性能 Go 语言实现，集成字节跳动 Eino 框架

**技术栈**:
- Go 1.24 + GoFrame v2.7.1
- CloudWeGo Eino (AI 应用开发框架)
- Milvus SDK Go v2.4.2
- 原生 JavaScript 前端

**核心模块**:
- 智能对话与流式输出 (SSE)
- 文件上传与知识库管理 (PDF/TXT/MD/DOC 等)
- MCP 工具协议集成
- 前端拖拽上传 + 实时对话界面

**快速启动**:
```bash
cd backend-go
go mod tidy
go run main.go    # 服务启动在 :6872
```

---

### 3. Python 版 - SmartOpsAgent (FastAPI + LangChain)

**定位**: 功能最完整的参考实现，适合快速迭代与扩展

**技术栈**:
- Python 3.10+ + FastAPI
- LangChain + LangGraph (Plan-Execute-Replan)
- MCP (Model Context Protocol)
- Milvus + Loguru 日志

**核心模块**:
- `智能对话` - 多轮对话 + 流式 SSE 输出
- `RAG 知识库` - 文档上传、自动向量索引、动态更新
- `AIOps 诊断` - Plan-Execute-Replan 自动故障诊断
- `MCP 集成` - CLS 日志查询服务 + Monitor 监控数据服务
- `Web UI` - 现代化前端，支持快速问答与流式对话

**快速启动**:
```bash
cd backend-python
pip install uv
uv venv && .venv\Scripts\activate
uv pip install -e .
make init        # 或 Windows: .\start-windows.bat
```

---

### 4. 基础 Demo

| Demo | 技术 | 说明 |
|------|------|------|
| `sdk-springboot` | Spring Boot 3.4.5 + spring-ai-alibaba | 最简 AI 对话接口示例 |
| `sdk-python` | FastAPI + LangChain OpenAI | 最简 LLM 对话接口示例 |

---

## 🛠️ 统一技术依赖

| 组件 | 用途 | 各版本支持 |
|------|------|------------|
| **DashScope** | 阿里云大模型 API (通义千问) | Java / Go / Python |
| **Milvus** | 向量数据库 (RAG 检索) | Java / Go / Python |
| **MCP** | 模型上下文协议 (工具调用) | Python / Go |
| **Docker** | Milvus 等基础设施部署 | 全版本 |

---

## 📡 典型接口对照

| 功能 | Java 版 | Go 版 | Python 版 |
|------|---------|-------|-----------|
| 普通对话 | `POST /api/chat` | `POST /api/chat` | `POST /api/chat` |
| 流式对话 | `POST /api/chat_stream` | `POST /api/chat` | `POST /api/chat_stream` |
| AIOps 诊断 | `POST /api/ai_ops` | - | `POST /api/aiops` |
| 文件上传 | `POST /api/upload` | `POST /api/upload` | `POST /api/upload` |
| 默认端口 | `9900` | `6872` | `9900` |

---

## 🔧 环境准备

1. **阿里云 DashScope API Key**
   - 获取地址: https://dashscope.aliyun.com/
   - 在对应版本的配置文件中填入 `DASHSCOPE_API_KEY`

2. **Docker & Docker Compose**
   - 用于启动 Milvus 向量数据库
   - 各版本目录下均提供 `vector-database.yml`

3. **对应语言运行时**
   - Java: JDK 17 + Maven
   - Go: Go 1.24+
   - Python: Python 3.10+ (推荐 uv)

---

## 📝 开发建议

- **Java 版**: 适合已有 Spring 生态的企业，与现有微服务体系集成友好
- **Go 版**: 适合对性能要求高、部署轻量的场景，Eino 框架提供灵活的 Agent 编排能力
- **Python 版**: 适合快速原型验证、算法迭代、LangChain 生态丰富的场景
- **Demo 项目**: 适合零基础理解最简 LLM 调用方式

---

## 📄 许可证

MIT License

---

> **注意**: 各后端子目录内包含独立的详细 README 与启动指南，请进入对应目录查看。
