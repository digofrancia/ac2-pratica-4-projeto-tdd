package com.example.tdd_projeto.infrastructure.service;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OpenAiRecommendationServiceImpl {

    private final OpenAiChatModel model;

    public OpenAiRecommendationServiceImpl(@Value("${openai.api.key}") String apiKey) {

        this.model = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gpt-4o-mini")
                .build();
    }

    public String gerarRecomendacao(String texto) {
        return model.generate("Gere uma recomendação baseada no texto: " + texto);
    }
}
