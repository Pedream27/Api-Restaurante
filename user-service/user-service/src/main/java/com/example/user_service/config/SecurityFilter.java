package com.example.user_service.config;


import com.example.user_service.repository.UserRepository;
import com.example.user_service.services.TokenService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class SecurityFilter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        var token = this.recuperarToken(request);

        System.out.println(">>> PASSOU PELO SECURITY FILTER NA URL: " + request.getRequestURI());

        
    System.out.println("TOKEN RECEBIDO: " + token); // <-- Adicione isso

    if (token != null) {
        var email = tokenService.validarToken(token);
        System.out.println("EMAIL EXTRAÍDO DO TOKEN: " + email); // <-- E isso

        if(!email.isEmpty()) {
            UserDetails user = userRepository.findByEmail(email).orElse(null);
            System.out.println("USUÁRIO ACONTRADO NO BANCO: " + (user != null ? user.getUsername() : "NÃO ENCONTRADO")); // <-- E isso
            
            if(user != null) {
                var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
    }


        if (token != null) {
            var email = tokenService.validarToken(token);
            
            if(!email.isEmpty()) {
                UserDetails user = userRepository.findByEmail(email).orElse(null);
                
                if(user != null) {
                    var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }

    

        filterChain.doFilter(request, response);
    }

    private String recuperarToken(HttpServletRequest request) {
        var authHeader = request.getHeader("Authorization");
        if (authHeader == null) return null;
        return authHeader.replace("Bearer ", "").trim();
    }
}
