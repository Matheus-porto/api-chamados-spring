package com.matheus.chamados.paciente.dto;

import lombok.Getter;
import lombok.Setter;
import com.matheus.chamados.acervo.service.AcervoService;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class PacienteResponseDTO {

    private Long id;
    private String nome;
    private List<String> categorias;
    private List<String> artigos;

    // construtor completo
    public PacienteResponseDTO(Long id, String nome, List<String> categorias, List<String> artigos) {
        this.id = id;
        this.nome = nome;
        this.categorias = categorias;
        this.artigos = artigos;
    }

    // construtor simples
    public PacienteResponseDTO(Long id, String nome, List<String> categorias) {
        this.id = id;
        this.nome = nome;
        this.categorias = categorias;
    }
}

