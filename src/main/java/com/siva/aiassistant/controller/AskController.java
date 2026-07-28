package com.siva.aiassistant.controller;

import com.siva.aiassistant.dto.AskRequest;
import com.siva.aiassistant.dto.AskResponse;
import com.siva.aiassistant.service.AskService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ask")
public class AskController {

    private final AskService askService;

    public AskController(AskService askService) {
        this.askService = askService;
    }

    @PostMapping
    public AskResponse ask(@RequestBody AskRequest request)
            throws Exception {

        return askService.ask(request.getQuestion());
    }
}