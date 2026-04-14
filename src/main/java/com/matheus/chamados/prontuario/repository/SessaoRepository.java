package com.matheus.chamados.prontuario.repository;

import com.matheus.chamados.prontuario.entity.Sessao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessaoRepository extends JpaRepository<Sessao, Long> {
}
