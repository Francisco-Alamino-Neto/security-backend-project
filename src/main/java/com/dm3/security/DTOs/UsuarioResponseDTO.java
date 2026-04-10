package com.dm3.security.DTOs;

import lombok.Data;

@Data
public class UsuarioResponseDTO {

    private String nome;
    private String email;

    public UsuarioResponseDTO(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }
}
