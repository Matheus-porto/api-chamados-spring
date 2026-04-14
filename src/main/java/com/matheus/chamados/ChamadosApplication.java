package com.matheus.chamados;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChamadosApplication {

    public static void main(String[] args) {

        System.out.println("SENHA: " + System.getenv("DB_PASSWORD"));

        SpringApplication.run(ChamadosApplication.class, args);
    }
}