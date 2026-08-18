package com.example.user_service.repository;

import com.example.user_service.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    
    // Busca um usuário pelo e-mail (muito usado para login)
    Optional<User> findByEmail(String email);

    // Verifica se um e-mail já existe no banco (útil para validação ao salvar)
    boolean existsByEmail(String email);
}