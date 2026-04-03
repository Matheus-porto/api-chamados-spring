package com.matheus.chamados.dto;
import com.matheus.chamados.model.Status;

public class ChamadoResponseDTO {

        private Long id;
        private String titulo;
        private String descricao;
        private Status status;

        public ChamadoResponseDTO(Long id, String titulo, String descricao, Status status) {
            this.id = id;
            this.titulo = titulo;
            this.descricao = descricao;
            this.status = status;
        }

        public Long getId() {
            return id;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getDescricao() {
            return descricao;
        }

        public Status getStatus() {
            return status;
        }
    }

