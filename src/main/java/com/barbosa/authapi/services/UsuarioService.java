package com.barbosa.authapi.services;

import com.barbosa.authapi.models.Usuario;
import org.apache.coyote.BadRequestException;

import java.util.Optional;

public interface UsuarioService {
    Usuario salvar(Usuario usuario);
    Optional<Usuario> buscarPorEmail(String email);
}
