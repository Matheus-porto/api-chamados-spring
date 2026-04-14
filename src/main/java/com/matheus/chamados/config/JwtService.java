package com.matheus.chamados.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {


    private static final Key SECRET_KEY = Keys.hmacShaKeyFor(
            "minha-chave-super-secreta-minimo-32-caracteres-123456 ".getBytes()
    );


    // GERAR TOKEN
    public String gerarToken(String email) {

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60* 24))// 24h
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    // EXTRAIR EMAIL
    public String extrairEmail(String token) {
        return extrairClaims(token).getSubject();
    }


    // VALIDAR TOKEN
    public boolean tokenValido(String token) {
        try {
            extrairClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Claims extrairClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();

    }

    public void debugToken(String token) {
        try {
            Claims claims = extrairClaims(token);
            System.out.println("📅 Issued: " + new Date(claims.getIssuedAt().getTime()));
            System.out.println("📅 Expires: " + new Date(claims.getExpiration().getTime()));
            System.out.println("👤 Subject: " + claims.getSubject());
            System.out.println("✅ Token válido: " + tokenValido(token));
        } catch (Exception e) {
            System.out.println("❌ Erro token: " + e.getMessage());
        }
    }
}