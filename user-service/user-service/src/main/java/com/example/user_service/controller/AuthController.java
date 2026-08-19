package com.example.user_service.controller;

import com.example.user_service.controller.dto.LoginDTO;
import com.example.user_service.domain.User;
import com.example.user_service.services.TokenService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO data) {
        // Pega o e-mail e senha do DTO e cria um token pro Spring validar
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.email(), data.password());
        
        // Vai no banco validar a senha criptografada (chama o AuthService internamente)
        var auth = this.authenticationManager.authenticate(usernamePassword);
        
        // Se a senha bateu, gera o JWT
        var token = tokenService.gerarToken((User) auth.getPrincipal());
        
        // Devolve o token na resposta JSON
        return ResponseEntity.ok(Map.of("token", token));
    }
}
