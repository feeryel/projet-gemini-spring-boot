package org.ms.projet_gemini.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class GeminiService {

    @Value("${gemini_api_key}")
    private String apiKey;

    private final String URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-robotics-er-1.5-preview:generateContent?key=";

    public String askGemini(String question) {

        RestTemplate restTemplate = new RestTemplate();

        // ===== Body =====
        Map<String, Object> text = Map.of("text", question);
        Map<String, Object> part = Map.of("parts", List.of(text));
        Map<String, Object> body = Map.of("contents", List.of(part));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(
                    URL + apiKey,
                    request,
                    Map.class
            );

            // ✅ Extraire juste la réponse textuelle
            Map<String, Object> responseBody = response.getBody();

            List<Map<String, Object>> candidates =
                    (List<Map<String, Object>>) responseBody.get("candidates");

            Map<String, Object> content =
                    (Map<String, Object>) candidates.get(0).get("content");

            List<Map<String, Object>> parts =
                    (List<Map<String, Object>>) content.get("parts");

            return parts.get(0).get("text").toString();

        } catch (Exception e) {
            return "❌ Erreur Gemini : " + e.getMessage();
        }
    }
}
