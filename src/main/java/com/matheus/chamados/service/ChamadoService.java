package com.matheus.chamados.service;

import com.matheus.chamados.dto.ChamadoResponseDTO;
import com.matheus.chamados.model.Status;
import org.springframework.stereotype.Service;
import com.matheus.chamados.model.Chamado;
import com.matheus.chamados.repository.ChamadoRepository;
import com.matheus.chamados.dto.ChamadoDTO;
import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository repository;

    public ChamadoService(ChamadoRepository repository) {
        this.repository = repository;
    }

    // 🔹 LISTAR TODOS
    public List<ChamadoResponseDTO> listarChamados() {
        return repository.findAll()
                .stream()
                .map(c -> new ChamadoResponseDTO(
                        c.getId(),
                        c.getTitulo(),
                        c.getDescricao(),
                        c.getStatus()
                ))
                .toList();
    }

    // 🔹 FILTRAR POR STATUS
    public List<ChamadoResponseDTO> buscarPorStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Status não pode ser nulo");
        }

        return repository.findByStatus(status)
                .stream()
                .map(c -> new ChamadoResponseDTO(
                        c.getId(),
                        c.getTitulo(),
                        c.getDescricao(),
                        c.getStatus()
                ))
                .toList();
    }

    // 🔹 SALVAR
    public Chamado salvar(Chamado chamado) {
        return repository.save(chamado);
    }

    // 🔹 ATUALIZAR
    public Chamado atualizar(Long id, ChamadoDTO dto) {
        Chamado chamado = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chamado nao encontrado"));

        chamado.setTitulo(dto.getTitulo());
        chamado.setDescricao(dto.getDescricao());
        chamado.setStatus(dto.getStatus());

        return repository.save(chamado);
    }
}





