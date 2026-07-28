package com.siva.aiassistant.repository;

import com.siva.aiassistant.entity.DocumentEmbedding;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentEmbeddingRepository
        extends JpaRepository<DocumentEmbedding, Long> {
}