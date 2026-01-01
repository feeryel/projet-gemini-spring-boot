package org.ms.projet_gemini.controller;

import org.ms.projet_gemini.service.GeminiService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/gemini")
public class GeminiController {

    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/ask")
    public String ask(@RequestBody Map<String, String> body) {
        String question = body.get("question");
        if (question == null || question.isEmpty()) {
            return "⚠️ Question vide!";
        }
        return geminiService.askGemini(question);
    }
}