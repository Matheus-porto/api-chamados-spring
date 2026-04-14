package com.matheus.chamados.prontuario.entity;

import lombok.Getter;
import lombok.Setter;
import com.matheus.chamados.paciente.entity.Paciente;
import jakarta.persistence.*;

import java.util.List;

@Getter
@Setter
@Entity
public class Prontuario {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer ano;

    @ManyToOne
    private Paciente paciente;

    @OneToMany(mappedBy =  "prontuario" ,
    cascade = CascadeType.ALL)
    private List <Sessao> sessoes;

}
