package com.matheus.chamados.service;

import org.springframework.stereotype.Service;
import com.matheus.chamados.model.Chamado;
import com.matheus.chamados.repository.ChamadoRepository;
import java.util.List;

@Service
public class ChamadoService{

    private final ChamadoRepository repository;

public
ChamadoService (ChamadoRepository repository) {
    this.repository = repository;
}


    public List<Chamado> listarChamados() {
        return repository.findAll();
}

public Chamado salvar(Chamado chamado) {
    return repository.save(chamado);

}

   public Chamado atualizar (Long id, Chamado chamadoAtualizado) {
        Chamado chamado = repository.findById(id).orElseThrow(() -> new
                RuntimeException("Chamado nao encontrado"));

        chamado.setTitulo(chamadoAtualizado.getTitulo());

        chamado.setDescricao(chamadoAtualizado.getDescricao());
        return repository.save(chamado);
    }

}




