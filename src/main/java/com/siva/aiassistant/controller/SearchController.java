package com.siva.aiassistant.controller;

import com.siva.aiassistant.dto.SearchResult;
import com.siva.aiassistant.service.SearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @PostMapping
    public List<SearchResult> search(
            @RequestBody SearchRequest request) throws Exception {

        return searchService.search(request.getQuestion());
    }

    public static class SearchRequest {

        private String question;

        public String getQuestion() {
            return question;
        }

        public void setQuestion(String question) {
            this.question = question;
        }
    }
}