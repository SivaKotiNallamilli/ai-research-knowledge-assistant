package com.siva.aiassistant.controller;

import com.siva.aiassistant.entity.DocumentChunk;
import com.siva.aiassistant.service.DocumentChunkService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chunks")
public class DocumentChunkController {

    private final DocumentChunkService service;

    public DocumentChunkController(DocumentChunkService service) {
        this.service = service;
    }

    @GetMapping("/document/{documentId}")
    public List<DocumentChunk> getChunks(
            @PathVariable Long documentId) {

        return service.getChunks(documentId);
    }
}