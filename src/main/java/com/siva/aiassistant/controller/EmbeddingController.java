package com.siva.aiassistant.controller;

import com.siva.aiassistant.dto.EmbeddingRequest;
import com.siva.aiassistant.service.EmbeddingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/embeddings")
public class EmbeddingController {

    private final EmbeddingService embeddingService;

    public EmbeddingController(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @PostMapping("/test")
    public ResponseEntity<List<Double>> testEmbedding(
            @RequestBody EmbeddingRequest request) {

        return ResponseEntity.ok(
                embeddingService.generateEmbedding(request.getText()));
    }
}