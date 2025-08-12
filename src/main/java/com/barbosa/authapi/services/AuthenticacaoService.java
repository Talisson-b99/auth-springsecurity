package com.barbosa.authapi.services;

import com.barbosa.authapi.dtos.AuthDTO;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthenticacaoService extends UserDetailsService {
     String obterToken(AuthDTO dto);
     String validaToken(String token);
}
