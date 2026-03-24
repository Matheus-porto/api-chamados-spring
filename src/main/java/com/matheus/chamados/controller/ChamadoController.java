package com.matheus.chamados.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.matheus.chamados.service.ChamadoService;
import com.matheus.chamados.model.Chamado;
import org.springframework.web.bind.annotation.PostMapping;
import  org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/chamados")
public class ChamadoController{

    private final ChamadoService chamadoService;

    public ChamadoController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @GetMapping
    public List<Chamado> listarChamados() {
        return
        chamadoService.listarChamados();

    }

    @PostMapping
    public Chamado criarChamado (@RequestBody Chamado chamado) {
        return chamadoService.salvar(chamado);}

        @PutMapping("/{id}")
        public Chamado atualizarChamado(@PathVariable Long id,
                @RequestBody Chamado chamadoAtualizado) {
            return chamadoService.atualizar(id,chamadoAtualizado);
        }
}

