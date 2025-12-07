package com.example.tdd_projeto.application.service;

import com.example.tdd_projeto.domain.valueobject.AiRecommendationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecomendarCursosUseCase {

    private final AiRecommendationService aiService;

    public RecomendarCursosUseCase(AiRecommendationService aiService) {
        this.aiService = aiService;
    }

    public List<String> execute(String objetivo) {
        return aiService.recomendarCursos(objetivo);
    }
}
