package com.matheus.chamados.dto;

import com.matheus.chamados.model.Status;

public class ChamadoDTO {

    private String titulo;
    private String descricao;
    private Status status;

    // setters (entrada)
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    // getters (saida)
    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public Status getStatus() {
        return status;
    }
}
