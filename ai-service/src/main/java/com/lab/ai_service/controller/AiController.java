package com.lab.ai_service.controller;


import com.lab.ai_service.dto.AnswerResponse;
import com.lab.ai_service.dto.QuestionRequest;
import com.lab.ai_service.service.AiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/ask")
    public AnswerResponse askQuestion(
            @RequestBody QuestionRequest request) {

        String answer = aiService.askQuestion(
                request.question()
        );

        return new AnswerResponse(answer);
    }
}
