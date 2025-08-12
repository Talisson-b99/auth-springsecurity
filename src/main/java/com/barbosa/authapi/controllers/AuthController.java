package com.barbosa.authapi.controllers;

import com.barbosa.authapi.dtos.AuthDTO;
import com.barbosa.authapi.services.AuthenticacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final AuthenticacaoService authenticacaoService;

    public AuthController(AuthenticationManager authenticationManager, AuthenticacaoService authenticacaoService) {
        this.authenticationManager = authenticationManager;
        this.authenticacaoService = authenticacaoService;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public String auth(@RequestBody AuthDTO dto) {
        System.out.println("**metodo auth");
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(dto.email(), dto.senha());
        Authentication authenticate = authenticationManager.authenticate(usernamePasswordAuthenticationToken);
        return authenticacaoService.obterToken(dto);

    }
}
