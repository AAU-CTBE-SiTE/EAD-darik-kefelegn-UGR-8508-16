package com.example.spring_ai_lab;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class ChatController {

    private final AiChatService aiChatService;
    private final String modelName;

    public ChatController(
            AiChatService aiChatService,
            @Value("${spring.ai.ollama.chat.options.model:llama3.2:1b}") String modelName) {
        this.aiChatService = aiChatService;
        this.modelName = modelName;
    }

    public record ChatRequest(String prompt) {}

    @PostMapping("/chat")
    public ResponseEntity chat(@RequestBody ChatRequest request) {
        String prompt = (request == null || request.prompt() == null || request.prompt().isBlank())
                ? "Say hello in one short sentence."
                : request.prompt().trim();

        String reply = aiChatService.ask(prompt);
        return ResponseEntity.ok(Map.of(
                "model", modelName,
                "reply", reply
        ));
    }
}