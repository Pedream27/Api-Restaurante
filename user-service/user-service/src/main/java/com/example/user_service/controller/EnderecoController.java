package com.example.user_service.controller;

import com.example.user_service.domain.Endereco;
import com.example.user_service.services.EnderecoService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/enderecos")
@RequiredArgsConstructor
public class EnderecoController {

    private final EnderecoService enderecoService;

    @PostMapping
    public ResponseEntity<Endereco> criar(@RequestBody @Valid Endereco endereco) {
        // O JSON deve conter o ID do usuário vinculado. 
        // Ex: { "rua": "Rua X", "usuario": { "id": "123e4567-e89b-12d3-a456-426614174000" } }
        Endereco enderecoSalvo = enderecoService.salvar(endereco);
        return ResponseEntity.status(HttpStatus.CREATED).body(enderecoSalvo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Endereco> buscarPorId(@PathVariable UUID id) {
        Endereco endereco = enderecoService.buscarPorId(id);
        return ResponseEntity.ok(endereco);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Endereco>> listarPorUsuario(@PathVariable UUID usuarioId) {
        List<Endereco> enderecos = enderecoService.listarPorUsuario(usuarioId);
        return ResponseEntity.ok(enderecos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Endereco> atualizar(@PathVariable UUID id, @RequestBody @Valid Endereco enderecoAtualizado) {
        Endereco endereco = enderecoService.atualizar(id, enderecoAtualizado);
        return ResponseEntity.ok(endereco);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        enderecoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
