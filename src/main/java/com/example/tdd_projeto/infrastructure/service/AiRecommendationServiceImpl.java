package com.example.tdd_projeto.infrastructure.service;

import com.example.tdd_projeto.domain.valueobject.AiRecommendationService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;


@Service
public class AiRecommendationServiceImpl implements AiRecommendationService {

	private final Random random = new Random();

    @Override
    public List<String> recomendarCursos(String objetivo) {

        System.out.println("[Service] Iniciando recomendação. Objetivo recebido: " + objetivo);

        if (objetivo == null) {
            System.out.println("[Service] Objetivo nulo — retornando mensagem de erro.");
            return List.of("Objetivo inválido. Informe 'frontend' ou 'backend'.");
        }

        String obj = objetivo.toLowerCase().trim();
        System.out.println("[Service] Objetivo processado (normalizado): " + obj);

        List<List<String>> frontendCursos = List.of(
            List.of("React Básico", "CSS Moderno", "JavaScript Intermediário"),
            List.of("Tailwind CSS", "HTML5 Completo", "Design Responsivo"),
            List.of("React Hooks", "TypeScript Iniciante", "UI/UX Principles")
        );

        List<List<String>> backendCursos = List.of(
            List.of("Spring Boot 3", "API REST com Java", "Banco de Dados Relacional"),
            List.of("Node.js para Iniciantes", "Express.js", "Autenticação JWT"),
            List.of("Arquitetura Limpa", "Microservices com Spring", "Kafka Essentials")
        );

        switch (obj) {
            case "frontend":
            	System.out.println("[Service] Objetivo é FRONTEND — escolhendo lista aleatória.");
                List<String> frontSelected = frontendCursos.get(random.nextInt(frontendCursos.size()));
                System.out.println("[Service] Recomendação selecionada: " + frontSelected);
                return frontSelected;

            case "backend":
            	System.out.println("[Service] Objetivo é BACKEND — escolhendo lista aleatória.");
                List<String> backSelected = backendCursos.get(random.nextInt(backendCursos.size()));
                System.out.println("[Service] Recomendação selecionada: " + backSelected);
                return backSelected;

            default:
            	 System.out.println("[Service] Objetivo desconhecido — retornando erro.");
                 return List.of("Nenhuma recomendação encontrada. Use 'frontend' ou 'backend'.");      
         }
    }
}
