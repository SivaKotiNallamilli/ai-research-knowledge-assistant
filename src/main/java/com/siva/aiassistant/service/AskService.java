package com.siva.aiassistant.service;

import com.siva.aiassistant.dto.AskResponse;
import com.siva.aiassistant.dto.SearchResult;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AskService {

    private final SearchService searchService;
    private final GeminiChatService geminiChatService;

    public AskService(SearchService searchService,
            GeminiChatService geminiChatService) {

        this.searchService = searchService;
        this.geminiChatService = geminiChatService;
    }

    public AskResponse ask(String question) throws Exception {

        List<SearchResult> results = searchService.search(question);

        StringBuilder context = new StringBuilder();

        for (SearchResult result : results) {

            context.append(result.getChunk().getContent())
                    .append("\n\n");
        }

        String prompt = """
                You are an AI Research Assistant.

                Answer ONLY using the context below.

                If the answer is not available in the context, reply:

                "I couldn't find that information in the uploaded documents."

                -------------------------
                Context:

                %s

                -------------------------

                Question:

                %s
                """
                .formatted(context, question);

        String answer = geminiChatService.generateAnswer(prompt);

        return new AskResponse(answer);
    }
}