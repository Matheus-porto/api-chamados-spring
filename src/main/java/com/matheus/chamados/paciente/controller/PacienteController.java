package com.matheus.chamados.paciente.controller;

import com.matheus.chamados.paciente.service.PacienteService;
import com.matheus.chamados.paciente.dto.PacienteRequestDTO;
import com.matheus.chamados.paciente.dto.PacienteResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @PostMapping
    public
     ResponseEntity<PacienteResponseDTO> criar (@RequestBody PacienteRequestDTO dto){
        return ResponseEntity.status(201).body(service.criar(dto));
    }


    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
    @GetMapping
    public ResponseEntity<List<PacienteResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody PacienteRequestDTO dto
    ) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }


    //busca inteligente

    @GetMapping ("/busca-inteligente")

    public
    ResponseEntity<List<PacienteResponseDTO>>buscarInteligente(
            @RequestParam String termo
    ) {
        return
                ResponseEntity.ok(service.buscarInteligente(termo));
    }
 // sistema de filtro
  //  @GetMapping("/por-categoria/{categoria}")
  //  public List<PacienteResponseDTO> buscarPorCategoria(@PathVariable String categoria) {
  //      return service.buscarPorCategoria(categoria);
  //  }

    @GetMapping("/contagem-categorias")
    public ResponseEntity<Map<String, Long>> contarPorCategoria() {
        return ResponseEntity.ok(service.contarPorCategoria());
    }

    //DASHBOARD PRA GRAFICO
    @GetMapping("/contagem-categorias-grafico")
    public ResponseEntity<List<Map<String, Object>>> contagemParaGrafico() {
        return ResponseEntity.ok(service.contagemParaGrafico());
    }

}