package com.example.tdd_projeto.application.service;

import com.example.tdd_projeto.domain.valueobject.AiRecommendationService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RecomendarCursosUseCaseTest {

    @Test
    void deveRetornarRecomendacoesMockadas() {
        AiRecommendationService mockService = Mockito.mock(AiRecommendationService.class);

        Mockito.when(mockService.recomendarCursos("backend"))
                .thenReturn(List.of("Curso A", "Curso B"));

        RecomendarCursosUseCase useCase = new RecomendarCursosUseCase(mockService);

        var resultado = useCase.execute("backend");

        assertEquals(2, resultado.size());
        assertEquals("Curso A", resultado.get(0));
    }
}
