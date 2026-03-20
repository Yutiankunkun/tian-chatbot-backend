# Tian Chatbot — Backend

Spring Boot service that exposes an SSE streaming chat API using LangChain4j and Alibaba Cloud DashScope (Qwen). Conversation context is keyed by `chatId` and stored **in memory** (no database in this project).

## Stack

| Item | Technology |
|------|------------|
| Framework | Spring Boot 4.0.x |
| Runtime | Java 21 |
| AI | LangChain4j + DashScope |
| Streaming | Project Reactor (`Flux`) |

## Layout

```
tian-chatbot-backend/
├── src/main/java/com/tian/tianchatbot/
│   ├── TianChatbotApplication.java
│   ├── app/ChatbotApp.java
│   ├── controller/
│   │   ├── ChatController.java    # SSE chat
│   │   └── HealthController.java
│   └── demo/                      # commented samples
├── src/main/resources/
│   ├── application.yml                 # All environments (local + Docker / EC2)
│   └── application-local.example.yml # Optional: template for `application-local.yml` (gitignored)
└── pom.xml
```

## Configuration and secrets

All runtime settings for this practice project live in **`application.yml`**. The DashScope API key is read from the environment variable **`DASHSCOPE_API_KEY`** (`${DASHSCOPE_API_KEY}` in YAML). **Do not commit real keys.**

### Local run

```bash
export DASHSCOPE_API_KEY=your-key
# PowerShell: $env:DASHSCOPE_API_KEY="your-key"

mvn spring-boot:run
```

### Optional `application-local.yml`

Only if you need extra overrides (e.g. another port). Copy `application-local.example.yml` to `application-local.yml` (gitignored) and set `SPRING_PROFILES_ACTIVE=local`. For a simple setup you can ignore this.

## Run

```bash
mvn spring-boot:run
```

Default URL: `http://localhost:8080`

```bash
curl http://localhost:8080/health
# ok
```

## API

| Method | Path | Description |
|--------|------|-------------|
| GET | `/health` | Liveness |
| GET | `/ai/chatbot/lantian` | SSE stream; query: `message`, `chatId` |

## Build and test

```bash
mvn clean package
mvn test
```

## Docker

See the repository root `docker-compose.yml` and this module’s `Dockerfile`. The container only needs **`DASHSCOPE_API_KEY`** (and optionally `DASHSCOPE_MODEL_NAME`, `SERVER_PORT`) at runtime.

## Dependencies (high level)

- `langchain4j-community-dashscope-spring-boot-starter` — DashScope
- `spring-boot-starter-web` — MVC
- `reactor-core` — SSE / reactive streams

To add a database later, add JDBC/JPA dependencies and `spring.datasource.*` in `application.yml` (preferably still driven by environment variables).
