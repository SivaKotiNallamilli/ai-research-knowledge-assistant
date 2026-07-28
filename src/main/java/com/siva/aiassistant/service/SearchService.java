package com.siva.aiassistant.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.siva.aiassistant.dto.SearchResult;
import com.siva.aiassistant.entity.DocumentEmbedding;
import com.siva.aiassistant.repository.DocumentEmbeddingRepository;
import com.siva.aiassistant.util.CosineSimilarityUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class SearchService {

    private final EmbeddingService embeddingService;
    private final DocumentEmbeddingRepository embeddingRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public SearchService(
            EmbeddingService embeddingService,
            DocumentEmbeddingRepository embeddingRepository) {

        this.embeddingService = embeddingService;
        this.embeddingRepository = embeddingRepository;
    }

    public List<SearchResult> search(String question) throws Exception {

        // Generate embedding for the question
        List<Double> questionEmbedding = embeddingService.generateEmbedding(question);

        List<SearchResult> results = new ArrayList<>();

        // Read all stored embeddings
        List<DocumentEmbedding> storedEmbeddings = embeddingRepository.findAll();

        for (DocumentEmbedding documentEmbedding : storedEmbeddings) {

            // Convert JSON String back to List<Double>
            List<Double> chunkEmbedding = objectMapper.readValue(
                    documentEmbedding.getEmbedding(),
                    new TypeReference<List<Double>>() {
                    });

            // Calculate similarity
            double similarity = CosineSimilarityUtil.calculate(
                    questionEmbedding,
                    chunkEmbedding);

            results.add(
                    new SearchResult(
                            documentEmbedding.getChunk(),
                            similarity));
        }

        // Highest similarity first
        results.sort(
                Comparator.comparingDouble(SearchResult::getSimilarity)
                        .reversed());

        // Return Top 5
        return results.stream()
                .limit(5)
                .toList();
    }
}