package com.example.spring_ai_demo.controller;

import com.example.spring_ai_demo.dto.ChatRequest;
import com.example.spring_ai_demo.dto.ChatResponse;
import com.example.spring_ai_demo.service.AiChatService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final AiChatService aiChatService;

    public ChatController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String response = aiChatService.chat(request.prompt());

        return new ChatResponse(response);
    }
}