package com.example.user_service.controller;


import com.example.user_service.controller.dto.UserResponseDTO;
import com.example.user_service.domain.User;
import com.example.user_service.services.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDTO> criar(@RequestBody @Valid User user) {
        User usuarioSalvo = userService.salvar(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponseDTO.from(usuarioSalvo));
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> listarTodos() {
        List<UserResponseDTO> usuarios = userService.listarTodos().stream()
                .map(UserResponseDTO::from)
                .toList();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(UserResponseDTO.from(userService.buscarPorId(id)));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponseDTO> buscarPorEmail(@PathVariable String email) {
        return ResponseEntity.ok(UserResponseDTO.from(userService.buscarPorEmail(email)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> atualizar(@PathVariable UUID id, @RequestBody @Valid User userAtualizado) {
        return ResponseEntity.ok(UserResponseDTO.from(userService.atualizar(id, userAtualizado)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        userService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
