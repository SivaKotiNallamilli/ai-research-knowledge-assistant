package com.siva.aiassistant.dto;

import com.siva.aiassistant.entity.DocumentChunk;

public class SearchResult {

    private DocumentChunk chunk;

    private double similarity;

    public SearchResult(DocumentChunk chunk, double similarity) {
        this.chunk = chunk;
        this.similarity = similarity;
    }

    public DocumentChunk getChunk() {
        return chunk;
    }

    public double getSimilarity() {
        return similarity;
    }
}