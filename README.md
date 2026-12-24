# Spring AI Lab — Ollama Integration

Branch: `spring-ai`  
Stack: Java 21, Spring Boot, Spring AI (Ollama starter), Maven, Ollama (`llama3.2:1b`)

## Project Structure

- `spring-ai-lab/spring-ai-lab/pom.xml` — Maven configuration with Spring Web and Spring AI Ollama starter
- `spring-ai-lab/spring-ai-lab/src/main/resources/application.properties` — Ollama base URL, model (`llama3.2:1b`), and temperature
- `spring-ai-lab/spring-ai-lab/src/main/java/com/example/spring_ai_lab/SpringAiLabApplication.java` — Spring Boot entry point
- `spring-ai-lab/spring-ai-lab/src/main/java/com/example/spring_ai_lab/AiChatService.java` — Constructor-injected `ChatClient` service
- `spring-ai-lab/spring-ai-lab/src/main/java/com/example/spring_ai_lab/ChatController.java` — REST endpoint (`POST /api/ai/chat`)

## 1. Independent Ollama Verification

```powershell
ollama --version
ollama list
curl.exe http://localhost:11434
ollama run llama3.2:1b "Reply in one sentence: what is dependency injection?"

$body = @{
  model = "llama3.2:1b"
  messages = @(@{ role = "user"; content = "Say hello in 3 words" })
  stream = $false
} | ConvertTo-Json -Depth 4

Invoke-RestMethod -Method Post -Uri "http://localhost:11434/api/chat" -ContentType "application/json" -Body $body
