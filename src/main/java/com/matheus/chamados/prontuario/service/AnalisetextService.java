package com.matheus.chamados.prontuario.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnalisetextService {

    private final Map<String, List<String>> mapaTermos = Map.of(
            "burnout", List.of("burnout", "cansaço", "exaustão", "trabalho", "estresse"),
            "ansiedade", List.of("ansiedade", "ansioso", "preocupação", "medo"),
            "depressao", List.of("tristeza", "depressão", "desânimo", "sem energia"),
            "familia", List.of("família", "familiar", "conflito familiar", "pais", "mãe", "pai"),
            "relacionamento", List.of("relacionamento", "namoro", "casamento", "término")
    );

    public List<String> extrairPalavras(String texto) {

        String textoNormalizado = texto.toLowerCase();

        return mapaTermos.entrySet().stream()
                .filter(entry ->
                        entry.getValue().stream()
                                .anyMatch(textoNormalizado::contains)
                )
                .map(Map.Entry::getKey)
                .toList();
    }


    public List<String> definirCategorias(String texto) {

        if (texto == null) return List.of();

        String textoNormalizado = normalizarTexto(texto);

        return mapaTermos.entrySet().stream()
                .filter(entry ->
                        entry.getValue().stream()
                                .anyMatch(palavra ->
                                        textoNormalizado.contains(normalizarTexto(palavra))
                                )
                )
                .map(Map.Entry::getKey)
                .toList();
    }


    private String normalizarTexto(String texto) {
        return texto.toLowerCase()
                .replace("á", "a")
                .replace("ã", "a")
                .replace("â", "a")
                .replace("é", "e")
                .replace("í", "i")
                .replace("ó", "o")
                .replace("ú", "u")
                .replace("ç", "c");
    }
}

