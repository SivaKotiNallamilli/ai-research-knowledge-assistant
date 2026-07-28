package com.siva.aiassistant.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChunkService {

    // Split every 500 characters
    public List<String> splitIntoChunks(String text) {

        List<String> chunks = new ArrayList<>();

        int chunkSize = 500;

        for (int i = 0; i < text.length(); i += chunkSize) {

            chunks.add(
                    text.substring(
                            i,
                            Math.min(text.length(), i + chunkSize)));
        }

        return chunks;
    }

}