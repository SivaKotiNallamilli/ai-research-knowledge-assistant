package com.siva.aiassistant.service;

import com.siva.aiassistant.entity.DocumentChunk;
import com.siva.aiassistant.repository.DocumentChunkRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentChunkService {

    private final DocumentChunkRepository repository;

    public DocumentChunkService(DocumentChunkRepository repository) {
        this.repository = repository;
    }

    public List<DocumentChunk> getChunks(Long documentId) {
        return repository.findByDocumentId(documentId);
    }
}