package com.barbosa.authapi.config;

import com.barbosa.authapi.services.AuthenticacaoService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtSecurityFilter extends OncePerRequestFilter {

    private final AuthenticacaoService authenticacaoService;

    public JwtSecurityFilter(AuthenticacaoService authenticacaoService) {
        this.authenticacaoService = authenticacaoService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // extrai o token JWT do cabeçalho Authorization
        String token = extractJwtFromRequest(request);

        // verificar se o token é valido
        if (token != null && authenticacaoService.validaToken(token) != null) {
            // se o token for valido, pegar o nome de usuairo do token
            String email = authenticacaoService.validaToken(token);

            // carregar o UserDetails e colocar a autenticação no contexto de segurança
            if(email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = authenticacaoService.loadUserByUsername(email);

                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                // colocar a autenticação no contexto
                System.out.println(authentication);
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        filterChain.doFilter(request, response);
    }

    private String extractJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if(bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);  // retira o prefixo "Bearer "
        }
        return null;
    }
}
