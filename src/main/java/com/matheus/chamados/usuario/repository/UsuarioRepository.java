package com.matheus.chamados.usuario.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.matheus.chamados.usuario.entity.Usuario;
import java.util.Optional;

    public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

        Optional<Usuario> findByEmail(String email);

    }

