package com.matheus.chamados.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.matheus.chamados.model.Chamado;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
}





