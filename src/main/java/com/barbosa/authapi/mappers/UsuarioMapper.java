package com.barbosa.authapi.mappers;

import com.barbosa.authapi.dtos.UsuarioDTO;
import com.barbosa.authapi.models.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toEntity(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setSenha(dto.senha());

        return usuario;
    }

    public UsuarioDTO toDto(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO(usuario.getNome(), usuario.getEmail(), usuario.getSenha());
        return dto;
    }
}
