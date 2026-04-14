package com.matheus.chamados.prontuario.dto;

import java.util.List;

public class ImportarResponse {

    private Long prontuarioId;
    private Long sessaoId;
    private List<String> palavrasChave;
    private List<String> referencias;

    public ImportarResponse(Long prontuarioId,
                            Long sessaoId,
                            List<String> palavrasChave,
                            List<String> referencias) {
        this.prontuarioId = prontuarioId;
        this.sessaoId = sessaoId;
        this.palavrasChave = palavrasChave;
        this.referencias = referencias;
    }

    public Long getProntuarioId() { return prontuarioId; }
    public Long getSessaoId() { return sessaoId; }
    public List<String> getPalavrasChave() { return palavrasChave; }
    public List<String> getReferencias() { return referencias; }
}
