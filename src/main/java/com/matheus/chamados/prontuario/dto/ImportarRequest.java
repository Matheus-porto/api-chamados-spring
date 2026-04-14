package com.matheus.chamados.prontuario.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ImportarRequest {

    private Long pacienteId;
    private String texto;
}
