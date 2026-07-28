package com.siva.aiassistant.service;

import com.siva.aiassistant.dto.EmbedContent;
import com.siva.aiassistant.dto.EmbedPart;
import com.siva.aiassistant.dto.EmbedRequest;
import com.siva.aiassistant.dto.EmbedResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.MediaType;

import java.util.List;

@Service
public class EmbeddingService {

    private final WebClient webClient;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.base-url}")
    private String baseUrl;

    @Value("${gemini.model}")
    private String model;

    public EmbeddingService(WebClient webClient) {
        this.webClient = webClient;
    }

    public List<Double> generateEmbedding(String text) {

        EmbedRequest request = new EmbedRequest(
                new EmbedContent(
                        List.of(new EmbedPart(text))));

        EmbedResponse response = webClient.post()
                .uri(baseUrl + "/models/" + model + ":embedContent?key=" + apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .onStatus(
                        status -> status.isError(),
                        clientResponse -> clientResponse.bodyToMono(String.class)
                                .map(RuntimeException::new))
                .bodyToMono(EmbedResponse.class)
                .block();

        if (response == null || response.getEmbedding() == null) {
            throw new RuntimeException("Failed to generate embedding.");
        }

        return response.getEmbedding().getValues();
    }
}