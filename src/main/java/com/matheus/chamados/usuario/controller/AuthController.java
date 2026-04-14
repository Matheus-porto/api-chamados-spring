package com.matheus.chamados.usuario.controller;

import com.matheus.chamados.paciente.service.PacienteService;
import com.matheus.chamados.usuario.dto.LoginRequestDTO;
import com.matheus.chamados.usuario.entity.Usuario;
import com.matheus.chamados.usuario.service.UsuarioService;
import com.matheus.chamados.usuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService service;
    @Autowired
    private UsuarioRepository usuarioRepository;

    public AuthController(UsuarioService service) {
        this.service = service;
    }

    //@PostMapping("/login")
   // public ResponseEntity<Map<String, String>>login(@RequestBody LoginRequestDTO requestDTO) {
    //    String token = service.login(requestDTO.getEmail(), requestDTO.getSenha());
     //   Map<String, String> response = new HashMap<>();
     //   response.put("token", token);
     //   return ResponseEntity.ok(response);

    @PostMapping("/login")
    public Usuario login(@RequestBody LoginRequestDTO request) {

        Usuario usuario = usuarioRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!usuario.getSenha().equals(request.getSenha())) {
            throw new RuntimeException("Senha inválida");
        }

        PacienteService.setUsuarioLogado(usuario);

        return usuario; // retorna o usuário logado
    }
}
