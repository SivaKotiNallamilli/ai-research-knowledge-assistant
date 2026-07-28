package com.siva.aiassistant.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class GeminiChatService {

    private final WebClient webClient;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.base-url}")
    private String baseUrl;

    @Value("${gemini.chat-model}")
    private String chatModel;

    public GeminiChatService(WebClient webClient) {
        this.webClient = webClient;
    }

    public String generateAnswer(String prompt) {

        Map<String, Object> request = Map.of(
                "contents",
                List.of(
                        Map.of(
                                "parts",
                                List.of(
                                        Map.of("text", prompt)))));

        String url = String.format(
                "%s/models/%s:generateContent?key=%s",
                baseUrl,
                chatModel,
                apiKey);

        System.out.println("Calling URL: " + url);

        Map<?, ?> response = webClient.post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        return extractAnswer(response);
    }

    @SuppressWarnings("unchecked")
    private String extractAnswer(Map<?, ?> response) {

        List<Map<String, Object>> candidates = (List<Map<String, Object>>) response.get("candidates");

        Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");

        List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");

        return (String) parts.get(0).get("text");
    }
}