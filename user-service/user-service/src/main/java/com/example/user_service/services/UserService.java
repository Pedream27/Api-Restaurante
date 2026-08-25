package com.example.user_service.services;

import com.example.user_service.domain.User;
import com.example.user_service.exception.RecursoNaoEncontradoException;
import com.example.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    
    // 1. Injetamos o PasswordEncoder aqui
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public User salvar(User user) {
        // Verifica se o e-mail já está em uso
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Este e-mail já está em uso.");
        }

        // 2. Criptografando a senha com BCrypt ANTES de salvar
        String senhaCriptografada = passwordEncoder.encode(user.getPassword());
        user.setPassword(senhaCriptografada);

        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public User buscarPorId(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado com o ID: " + id));
    }

    @Transactional(readOnly = true)
    public User buscarPorEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado com o e-mail: " + email));
    }

    @Transactional(readOnly = true)
    public List<User> listarTodos() {
        return userRepository.findAll();
    }

    @Transactional
    public User atualizar(UUID id, User userAtualizado) {
        User userExistente = buscarPorId(id);

        if (!userExistente.getEmail().equals(userAtualizado.getEmail()) && 
            userRepository.existsByEmail(userAtualizado.getEmail())) {
            throw new IllegalArgumentException("O novo e-mail já está em uso por outra conta.");
        }

        userExistente.setName(userAtualizado.getName());
        userExistente.setEmail(userAtualizado.getEmail());
        userExistente.setPhone(userAtualizado.getPhone());
        
        return userRepository.save(userExistente);
    }

    @Transactional
    public void deletar(UUID id) {
        User user = buscarPorId(id);
        userRepository.delete(user);
    }
}