package com.matheus.chamados.prontuario.controller;

import com.matheus.chamados.paciente.repository.PacienteRepository;
import com.matheus.chamados.prontuario.dto.ImportarRequest;
import com.matheus.chamados.prontuario.dto.ImportarResponse;
import com.matheus.chamados.prontuario.repository.SessaoRepository;
import com.matheus.chamados.prontuario.entity.Prontuario;
import com.matheus.chamados.prontuario.entity.Sessao;
import com.matheus.chamados.prontuario.repository.ProntuarioRepository;
import com.matheus.chamados.prontuario.service.AnalisetextService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/prontuarios")
public class ProntuarioController {

    @Autowired
    private ProntuarioRepository prontuarioRepository;

    @Autowired
    private SessaoRepository sessaoRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private AnalisetextService analisetextService;

    @PostMapping("/importar")
    public ImportarResponse importar(@RequestBody ImportarRequest request) {

        Long pacienteId = request.getPacienteId();
        String texto = request.getTexto();

        var paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        int ano = LocalDate.now().getYear();

        Prontuario prontuario = prontuarioRepository
                .findByPacienteIdAndAno(pacienteId, ano)
                .orElseGet(() -> {
                    Prontuario p = new Prontuario();
                    p.setAno(ano);
                    p.setPaciente(paciente);
                    return prontuarioRepository.save(p);
                });

        Sessao sessao = new Sessao();
        sessao.setData(LocalDate.now());
        sessao.setConteudo(texto);
        sessao.setProntuario(prontuario);

        sessaoRepository.save(sessao);

        //  EXTRAÇÃO DE PALAVRAS-CHAVE
        List<String> palavrasEncontradas = analisetextService.extrairPalavras(texto);

        //  categorias
        List<String> categorias = analisetextService.definirCategorias(texto);

        // retorno
        return new ImportarResponse(
                prontuario.getId(),
                sessao.getId(),
                palavrasEncontradas,
                categorias
        );
    }
}
