package com.matheus.chamados.acervo.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AcervoService {

    private final Map<String, List<String>> artigosPorCategoria = Map.of(
            "ansiedade", List.of(
                    "Beck (1985) - Ansiedade está ligada a distorções cognitivas.",
                    "Clark & Beck (2010) - Pensamentos automáticos negativos.",
                    "DSM-5 (2013) - Medo excessivo."
            ),
            "depressao", List.of(
                    "Beck (1967) - Tríade cognitiva.",
                    "Seligman (1975) - Desamparo aprendido.",
                    "DSM-5 (2013) - Humor deprimido."
            ),
            "familia", List.of(
                    "Bowen (1978) - Dinâmica familiar.",
                    "Minuchin (1974) - Estrutura familiar.",
                    "Satir (1983) - Comunicação."
            ),
            "relacionamento", List.of(
                    "Gottman (1999) - Comunicação.",
                    "Bowlby (1969) - Apego.",
                    "Johnson (2004) - Emoções."
            ),
            "burnout", List.of(
                    "Maslach (1981) - Exaustão emocional.",
                    "Freudenberger (1974) - Estresse crônico.",
                    "WHO (2019) - Burnout ocupacional."
            )
    );

    public List<String> buscarArtigosPorCategorias(List<String> categorias) {

        if (categorias == null || categorias.isEmpty()) {
            return List.of();
        }

        return categorias.stream()
                .filter(artigosPorCategoria::containsKey)
                .flatMap(cat -> artigosPorCategoria.get(cat).stream())
                .toList();
    }
}
