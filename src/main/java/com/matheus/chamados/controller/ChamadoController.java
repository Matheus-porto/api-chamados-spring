package com.matheus.chamados.controller;

import com.matheus.chamados.dto.ChamadoDTO;
import com.matheus.chamados.model.Chamado;
import com.matheus.chamados.model.Status;
import com.matheus.chamados.service.ChamadoService;
import org.springframework.web.bind.annotation.*;
import com.matheus.chamados.dto.ChamadoResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoService chamadoService;

    public ChamadoController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @GetMapping
    public List<ChamadoResponseDTO> listarChamados(@RequestParam(required = false) Status status) {
        if (status != null) {
            return
                    chamadoService.buscarPorStatus(status);
        } else {
            return
                    chamadoService.listarChamados();
        }
    }

    @PostMapping
    public Chamado criarChamado(@RequestBody ChamadoDTO dto) {
        Chamado chamado = new Chamado();

        chamado.setTitulo(dto.getTitulo());
        chamado.setDescricao(dto.getDescricao());
        chamado.setStatus(dto.getStatus());

        return chamadoService.salvar(chamado);
    }

    @PutMapping("/{id}")
    public Chamado atualizarChamado(@PathVariable Long id,
                                    @RequestBody ChamadoDTO dto) {
        return chamadoService.atualizar(id, dto);
    }
}
