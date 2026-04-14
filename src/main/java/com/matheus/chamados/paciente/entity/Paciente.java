package com.matheus.chamados.paciente.entity;

import com.matheus.chamados.usuario.entity.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String telefone;
    private String observacoes;

    @ElementCollection
    @CollectionTable(name= "paciente_categoria", joinColumns = @JoinColumn(name= "paciente_id"))
    @Column(name="categoria")
    private List<String> categorias;


    @ManyToOne
    @JoinColumn(name = "psicologo_id")
    private Usuario psicologo;
}

