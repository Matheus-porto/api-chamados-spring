package com.matheus.chamados.config;

import com.matheus.chamados.usuario.repository.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String path = request.getRequestURI();

         // LIBERAR ROTAS PÚBLICAS
        if (
                path.startsWith("/auth/login") ||
                        path.startsWith("/usuarios") ||
                        path.startsWith("/swagger") ||
                        path.startsWith("h2-console") ||
                        path.startsWith("/v3/api-docs")
        ) {
            filterChain.doFilter(request, response);
            return;
        }

        // Liberar swagger
        if (path.contains("/swagger") || path.contains("/v3/api-docs")) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");
        String token = null; //  DECLARADO AQUI!

        //  EXTRAI TOKEN
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            System.out.println("🔍 TOKEN: " + token.substring(0, 20) + "...");
        }

        //  SEM TOKEN → SPRING SECURITY BLOQUEIA
        if (token == null) {
            System.out.println("❌ SEM TOKEN");
            filterChain.doFilter(request, response);
            return;
        }

        //  TOKEN INVÁLIDO → SPRING SECURITY BLOQUEIA
        if (!jwtService.tokenValido(token)) {
            System.out.println("❌ TOKEN INVÁLIDO");
            filterChain.doFilter(request, response);
            return;
        }

        String email = jwtService.extrairEmail(token);
        System.out.println("🔍 EMAIL: " + email);

        var usuario = usuarioRepository.findByEmail(email).orElse(null);

        //  CRÍTICO: SÓ AUTENTICA SE USUÁRIO EXISTE
        if (usuario == null) {
            System.out.println(" USUÁRIO NÃO ENCONTRADO: " + email);
            filterChain.doFilter(request, response);
            return; //  PARA AQUI!
        }

        System.out.println(" USUÁRIO: " + usuario.getEmail() + " - ROLE: " + usuario.getRole());
        System.out.println(" AUTHORITIES: " + usuario.getAuthorities()); //  VERIFICAR!

        var auth = new UsernamePasswordAuthenticationToken(
                usuario,
                null,
                usuario.getAuthorities()
        );

        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(auth);
        System.out.println(" SECURITY CONTEXT POPULADO");

        filterChain.doFilter(request, response);
    }
}