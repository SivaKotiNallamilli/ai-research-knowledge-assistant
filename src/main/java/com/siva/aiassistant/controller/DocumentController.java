package com.siva.aiassistant.controller;

import com.siva.aiassistant.entity.Document;
import com.siva.aiassistant.service.DocumentService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Document> upload(
            @RequestParam("file") MultipartFile file
    ) throws Exception {

        return ResponseEntity.ok(service.upload(file));
    }
}