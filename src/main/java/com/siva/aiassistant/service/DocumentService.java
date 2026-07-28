package com.siva.aiassistant.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;

import com.siva.aiassistant.entity.Document;
import com.siva.aiassistant.entity.DocumentChunk;
import com.siva.aiassistant.entity.DocumentStatus;
import com.siva.aiassistant.repository.DocumentChunkRepository;
import com.siva.aiassistant.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.siva.aiassistant.entity.DocumentEmbedding;
import com.siva.aiassistant.repository.DocumentEmbeddingRepository;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
public class DocumentService {

    private final DocumentRepository repository;

    private final PdfService pdfService;

    private final DocumentChunkRepository chunkRepository;

    private final ChunkService chunkService;

    private final EmbeddingService embeddingService;

    private final DocumentEmbeddingRepository embeddingRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public DocumentService(
            DocumentRepository repository,
            DocumentChunkRepository chunkRepository,
            PdfService pdfService,
            ChunkService chunkService,
            EmbeddingService embeddingService,
            DocumentEmbeddingRepository embeddingRepository) {

        this.repository = repository;
        this.chunkRepository = chunkRepository;
        this.pdfService = pdfService;
        this.chunkService = chunkService;
        this.embeddingService = embeddingService;
        this.embeddingRepository = embeddingRepository;
    }

    public Document upload(MultipartFile file) throws IOException {

        String uploadDir = System.getProperty("user.dir") + File.separator + "uploads";

        File folder = new File(uploadDir);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String filePath = uploadDir
                + File.separator
                + file.getOriginalFilename();

        File savedFile = new File(filePath);

        file.transferTo(savedFile);

        String text = pdfService.extractText(filePath);

        List<String> chunks = chunkService.splitIntoChunks(text);

        System.out.println("Total Chunks : " + chunks.size());

        PDDocument pdfDocument = Loader.loadPDF(savedFile);

        int totalPages = pdfDocument.getNumberOfPages();

        pdfDocument.close();

        Document document = new Document();

        document.setFileName(file.getOriginalFilename());
        document.setOriginalFileName(file.getOriginalFilename());
        document.setFilePath(filePath);
        document.setFileSize(file.getSize());
        document.setUploadedAt(LocalDateTime.now());
        document.setTotalPages(totalPages);
        document.setTotalChunks(0);
        document.setStatus(DocumentStatus.UPLOADED);

        Document savedDocument = repository.save(document);

        int chunkNumber = 1;

        for (String chunkText : chunks) {

            DocumentChunk chunk = new DocumentChunk();

            chunk.setChunkNumber(chunkNumber++);
            chunk.setContent(chunkText);
            chunk.setDocument(savedDocument);

            DocumentChunk savedChunk = chunkRepository.save(chunk);

            // Generate embedding
            List<Double> vector = embeddingService.generateEmbedding(savedChunk.getContent());

            // Convert vector to JSON
            String embeddingJson = objectMapper.writeValueAsString(vector);

            // Save embedding
            DocumentEmbedding embedding = new DocumentEmbedding();

            embedding.setChunk(savedChunk);
            embedding.setEmbedding(embeddingJson);

            embeddingRepository.save(embedding);

            System.out.println(
                    "Embedding stored for Chunk "
                            + savedChunk.getChunkNumber());
        }

        savedDocument.setTotalChunks(chunks.size());

        repository.save(savedDocument);

        return savedDocument;
    }
}