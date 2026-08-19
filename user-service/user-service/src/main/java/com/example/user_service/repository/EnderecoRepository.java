package com.example.user_service.repository;


import com.example.user_service.domain.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, UUID> {
    
    // Método customizado do Spring Data JPA para buscar endereços por usuário
    List<Endereco> findByUserId(UUID usuarioId);
}
