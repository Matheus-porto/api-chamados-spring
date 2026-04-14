package com.matheus.chamados.usuario.service;

import com.matheus.chamados.config.JwtService;
import com.matheus.chamados.usuario.entity.Usuario;
import com.matheus.chamados.usuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final JwtService jwtService;
    @Autowired
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repository, JwtService jwtService, PasswordEncoder
            encoder) {
        this.repository = repository;
        this.jwtService = jwtService;
        this.encoder = encoder;
    }

    public Usuario salvar(Usuario usuario) {usuario.setSenha(encoder.encode(usuario.getSenha()));

        return repository.save(usuario);
    }

    public Usuario buscarPorID(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    public Usuario atualizar(Long id, Usuario novoUsuario) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        usuario.setNome(novoUsuario.getNome());
        usuario.setEmail(novoUsuario.getEmail());
        usuario.setSenha(encoder.encode(novoUsuario.getSenha()));

        return repository.save(usuario);
    }

    public void deletar(Long id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        repository.delete(usuario);
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }


    // Login
    public String login(String email, String senha) {
        var usuario = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        //  BCryptPasswordEncoder
        if (!encoder.matches(senha, usuario.getSenha())) {
            throw new RuntimeException("Senha inválida");
        }

        return jwtService.gerarToken(usuario.getEmail());
    }

}
