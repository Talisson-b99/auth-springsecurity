package com.barbosa.authapi.dtos;

public record UsuarioDTO(
        String nome,
        String email,
        String senha
) {
}
