# Tian Chatbot Backend

Spring Boot backend for the Tian Chatbot application. Provides SSE (Server-Sent Events) streaming chat API powered by LangChain4j and Alibaba Cloud DashScope (Qwen).

## Overview

The backend exposes a streaming chat endpoint that guides students in organizing research plan ideas. It maintains conversation context per `chatId` and returns AI responses in real time via SSE.

## Tech Stack

| Component | Technology |
|-----------|------------|
| Framework | Spring Boot 4.0.3 |
| Language | Java 21 |
| AI Integration | LangChain4j, DashScope (Qwen) |
| Reactive | Project Reactor (Flux) |
| Utilities | Hutool, Lombok |

## Project Structure

```
tian-chatbot-backend/
├── src/main/java/com/tian/tianchatbot/
│   ├── TianChatbotApplication.java    # Entry point
│   ├── app/
│   │   └── ChatbotApp.java            # Chat logic, LangChain4j integration
│   ├── controller/
│   │   ├── ChatController.java        # SSE chat endpoint
│   │   └── HealthController.java     # Health check
│   └── demo/                          # Demo/test utilities
├── src/main/resources/
│   ├── application.yml                # Base config
│   └── application-local.yml         # Local overrides (API key, port)
└── pom.xml
```

## Quick Start

### Prerequisites

- JDK 21
- Maven 3.6+

### 1. Configure API Key

Copy or create `src/main/resources/application-local.yml` and set your DashScope API key:

```yaml
langchain4j:
  community:
    dashscope:
      streaming-chat-model:
        model-name: qwen-plus
        api-key: YOUR_DASHSCOPE_API_KEY
```

### 2. Run the Application

```bash
mvn spring-boot:run
```

The server starts at `http://localhost:8080`.

### 3. Verify

```bash
curl http://localhost:8080/health
# Expected: ok
```

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | `/health` | Health check |
| GET | `/ai/chatbot/lantian` | SSE streaming chat |

### Chat Endpoint

**Request:** `GET /ai/chatbot/lantian?message=<text>&chatId=<uuid>`

**Response:** `text/event-stream` — chunks of AI response text.

## Development

### Build

```bash
mvn clean package
```

### Run Tests

```bash
mvn test
```

### Configuration

- `application.yml`: Base config, activates `local` profile by default.
- `application-local.yml`: Local overrides (API key, `server.port`, etc.). Not committed to version control.

### Key Dependencies

- `langchain4j-community-dashscope-spring-boot-starter`: DashScope integration
- `spring-boot-starter-web`: Web MVC
- `reactor-core`: Reactive streams for SSE
