package com.example.ead.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/ai")
public class OrderQaController {

    private final ChatClient chatClient;
    private final OrderRecordRepository repository;

    public OrderQaController(ChatClient.Builder chatClientBuilder, OrderRecordRepository repository) {
        this.chatClient = chatClientBuilder.build();
        this.repository = repository;
    }

    @GetMapping("/ask")
    public Map<String, String> askGet(@RequestParam String question) {
        return Map.of("question", question, "answer", answerFromData(question));
    }

    @PostMapping("/ask")
    public Map<String, String> askPost(@RequestBody Map<String, String> body) {
        String question = body.getOrDefault("question", "");
        return Map.of("question", question, "answer", answerFromData(question));
    }

    private String answerFromData(String question) {
        String records = repository.findAll().stream()
                .map(r -> String.format(
                        "orderId=%s, customerId=%s, customerName=%s, productName=%s, quantity=%d",
                        r.getOrderId(), r.getCustomerId(), r.getCustomerName(), r.getProductName(), r.getQuantity()))
                .collect(Collectors.joining("\n"));

        String systemPrompt = """
                You answer questions strictly using the order records below.
                If information is not in the records, say you do not know.
                Keep answers clear and concise.

                ORDER RECORDS:
                %s
                """.formatted(records);

        return chatClient.prompt()
                .system(systemPrompt)
                .user(question)
                .call()
                .content();
    }
}