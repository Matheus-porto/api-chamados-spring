package com.matheus.chamados.repository;

import com.matheus.chamados.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import com.matheus.chamados.model.Chamado;
import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
    List<Chamado> findByStatus(Status status);

}








