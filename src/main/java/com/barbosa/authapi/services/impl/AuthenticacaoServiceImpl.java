package com.barbosa.authapi.services.impl;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.barbosa.authapi.dtos.AuthDTO;
import com.barbosa.authapi.models.Usuario;
import com.barbosa.authapi.repositories.UsuarioRepository;
import com.barbosa.authapi.services.AuthenticacaoService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class AuthenticacaoServiceImpl implements AuthenticacaoService {

    private final UsuarioRepository usuarioRepository;

    public AuthenticacaoServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return usuarioRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
    }

    @Override
    public String obterToken(AuthDTO dto){
        Usuario usuario = usuarioRepository.findByEmail(dto.email()).orElseThrow(
                () -> new RuntimeException("Usuario não encontrado")
        );
        return geraTokenJwt(usuario);
    }

    public  String geraTokenJwt(Usuario usuario){
        System.out.println("Gerando token....");
        try{
            Algorithm algorithm = Algorithm.HMAC256("SECRET_API");
            return JWT.create()
                    .withIssuer("auth-api")
                    .withSubject(usuario.getEmail())
                    .withExpiresAt(gerarDataExpiracao())
                    .sign(algorithm);
        } catch (JWTCreationException e) {
            throw new RuntimeException("Erro ao tentar gerar token", e);
        }
    }

    @Override
    public String validaToken(String token){
        System.out.println("Tem header, validando token....");
        try {
            Algorithm algorithm = Algorithm.HMAC256("SECRET_API");
            return JWT.require(algorithm)
                    .withIssuer("auth-api")
                    .build()
                    .verify(token)
                    .getSubject();
        }catch (JWTVerificationException e){
            return "";
        }
    }

    private Instant gerarDataExpiracao() {
        return LocalDateTime.now().plusHours(8).toInstant(ZoneOffset.of("-03:00"));
    }
}
