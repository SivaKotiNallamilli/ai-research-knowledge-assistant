package com.siva.aiassistant.repository;

import com.siva.aiassistant.entity.DocumentChunk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentChunkRepository
                extends JpaRepository<DocumentChunk, Long> {
        List<DocumentChunk> findByDocumentId(Long documentId);
}