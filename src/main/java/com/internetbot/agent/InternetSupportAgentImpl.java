package com.internetbot.agent;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class InternetSupportAgentImpl implements InternetSupportAgent {

    private static final String API_URL = "https://ai-test.develonica.group/api/v1/chat/completions";
    private static final String MODEL = "Yandex.gpt://b1g4atrb2kcjig7j04h9/gpt-oss-20b/latest";

    private final RestTemplate restTemplate;
    private final String apiKey;
    private final ObjectMapper objectMapper;

    public InternetSupportAgentImpl(RestTemplate restTemplate,
                                    @Value("${ai.api.key}") String apiKey,
                                    ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
        this.objectMapper = objectMapper;
    }

    @Override
    @SuppressWarnings("unchecked")
    public String answer(String question) {
        if (question == null || question.isBlank()) {
            return "Пожалуйста, напишите ваш вопрос об интернет-соединении.";
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> requestBody = new LinkedHashMap<>();
        requestBody.put("model", MODEL);
        requestBody.put("messages", List.of(
                Map.of("role", "system", "content",
                        "Ты — эксперт по интернет-подключению. "
                        + "Отвечай на русском языке. "
                        + "Ты помогаешь пользователям с проблемами: Wi-Fi, медленный интернет, "
                        + "роутер, DNS, IP, кабель, ping, настройки подключения. "
                        + "Давай пошаговые инструкции. Будь конкретным и полезным."),
                Map.of("role", "user", "content", question)
        ));
        requestBody.put("temperature", 0.7);

        try {
            String jsonBody = objectMapper.writeValueAsString(requestBody);

            ResponseEntity<Map> response = restTemplate.postForEntity(
                    API_URL,
                    new HttpEntity<>(jsonBody, headers),
                    Map.class
            );

            if (response.getBody() != null) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
                if (choices != null && !choices.isEmpty()) {
                    Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                    if (message != null && message.get("content") != null) {
                        String content = (String) message.get("content");
                        return cleanResponse(content);
                    }
                }
            }

            return "Не удалось получить ответ от AI. Попробуйте ещё раз.";

        } catch (Exception e) {
            return "Ошибка при обращении к AI: " + e.getMessage();
        }
    }

    private String cleanResponse(String content) {
        if (content == null) return null;
        String cleaned = content.trim();
        if (cleaned.startsWith("**Ответ в лифте**")) {
            cleaned = cleaned.substring("**Ответ в лифте**".length()).trim();
        }
        if (cleaned.startsWith("Ответ в лифте")) {
            cleaned = cleaned.substring("Ответ в лифте".length()).trim();
        }
        return cleaned;
    }
}
