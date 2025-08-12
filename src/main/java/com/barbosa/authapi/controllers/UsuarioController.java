package com.barbosa.authapi.controllers;

import com.barbosa.authapi.dtos.UsuarioDTO;
import com.barbosa.authapi.mappers.UsuarioMapper;
import com.barbosa.authapi.models.Usuario;
import com.barbosa.authapi.services.impl.AuthenticacaoServiceImpl;
import com.barbosa.authapi.services.UsuarioService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioMapper usuarioMapper;
    private final AuthenticacaoServiceImpl authenticacaoServiceImpl;


    public UsuarioController(UsuarioService usuarioService, UsuarioMapper usuarioMapper, AuthenticacaoServiceImpl authenticacaoServiceImpl) {
        this.usuarioService = usuarioService;
        this.usuarioMapper = usuarioMapper;
        this.authenticacaoServiceImpl = authenticacaoServiceImpl;

    }

    @PostMapping
    public UsuarioDTO salvar(@RequestBody UsuarioDTO usuarioDTO) {
        Usuario usuario = usuarioMapper.toEntity(usuarioDTO);
        Usuario usuarioSalvo = usuarioService.salvar(usuario);
        return usuarioMapper.toDto(usuarioSalvo);
    }

    @GetMapping
    public String getOk(){
        return "OK";
    }

    @PostMapping("/test")
    public void test(@RequestBody String email) {
        System.out.println(authenticacaoServiceImpl.loadUserByUsername(email));
    }

}
