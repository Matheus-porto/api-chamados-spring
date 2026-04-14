package com.matheus.chamados.paciente.repository;


import com.matheus.chamados.paciente.entity.Paciente;
import com.matheus.chamados.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

import java.util.List;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {


    List<Paciente>
            findByObservacoesContainingIgnoreCase(String texto);

    List<Paciente>
    findByPsicologo(Usuario psicologo);

    @Query("SELECT p FROM Paciente p JOIN p.categorias c WHERE c = :categoria")
    List<Paciente>  buscarPorCategoria(@Param("categoria")
                       String categoria);
}