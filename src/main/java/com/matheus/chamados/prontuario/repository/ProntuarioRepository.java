package com.matheus.chamados.prontuario.repository;

import com.matheus.chamados.prontuario.entity.Prontuario;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProntuarioRepository extends JpaRepository<Prontuario, Long> {

    Optional<Prontuario>findByPacienteIdAndAno(Long pacienteId,Integer ano);
}
