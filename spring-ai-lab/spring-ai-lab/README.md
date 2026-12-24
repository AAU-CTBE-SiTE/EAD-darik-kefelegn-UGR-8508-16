# Spring AI Lab (Ollama)

- **ChatModel**: Core low-level Spring AI interface for sending a `Prompt` and receiving a `ChatResponse` across providers.
- **OllamaChatModel**: Ollama's `ChatModel` implementation that maps requests to `/api/chat`.
- **ChatClient**: Fluent high-level API built on `ChatModel` for system/user prompts, advisors, and responses.
- **Spring Boot auto-configuration**: Detects `spring-ai-starter-model-ollama` and `spring.ai.ollama.*` properties to register `OllamaChatModel` and `ChatClient.Builder`.