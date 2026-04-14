package com.matheus.chamados.usuario.enums;

public enum Grupos {

    VIP("VIP"),
    FUNDADORES("Fundador"),
    USUARIO("Usuário");

    private final String descricao;

    Grupos(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
