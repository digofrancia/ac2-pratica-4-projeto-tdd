package com.example.tdd_projeto.infrastructure.web.controller;

import com.example.tdd_projeto.application.service.RecomendarCursosUseCase;
import org.springframework.web.bind.annotation.*;
import com.example.tdd_projeto.shared.dto.RequisicaoDTO;

import java.util.List;

import com.example.tdd_projeto.infrastructure.service.OpenAiRecommendationServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/ia/recomendacao")
public class RecomendacaoController {

    private final RecomendarCursosUseCase useCase;

    public RecomendacaoController(RecomendarCursosUseCase useCase) {
        this.useCase = useCase;
    }

    
    @GetMapping
    public List<String> recomendar(@RequestParam String objetivo) {
    	
        System.out.println("[Controller] Objetivo recebido na API: " + objetivo);

        List<String> resposta = useCase.execute(objetivo);
        
        System.out.println("[Controller] Resposta gerada pelo UseCase: " + resposta);
        
        return resposta;

    }
    
    @Autowired
    private OpenAiRecommendationServiceImpl openAiService;

    @PostMapping("/ia/recomendacao")
    public ResponseEntity<?> gerarRecomendacaoIA(@RequestBody RequisicaoDTO req) {
        String resposta = openAiService.gerarRecomendacao(req.texto());
        return ResponseEntity.ok(resposta);
    }
    
}
