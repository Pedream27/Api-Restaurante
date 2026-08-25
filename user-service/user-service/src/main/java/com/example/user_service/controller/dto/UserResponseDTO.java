package com.example.user_service.controller.dto;

import com.example.user_service.domain.Endereco;
import com.example.user_service.domain.User;

import java.util.List;
import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String name,
        String email,
        String phone,
        List<EnderecoResponseDTO> enderecos
) {
    public record EnderecoResponseDTO(
            UUID id,
            String rua,
            String numero,
            String bairro,
            String cidade,
            String cep
    ) {
        static EnderecoResponseDTO from(Endereco endereco) {
            return new EnderecoResponseDTO(
                    endereco.getId(),
                    endereco.getRua(),
                    endereco.getNumero(),
                    endereco.getBairro(),
                    endereco.getCidade(),
                    endereco.getCep()
            );
        }
    }

    public static UserResponseDTO from(User user) {
        List<EnderecoResponseDTO> enderecos = user.getEndereco() == null
                ? List.of()
                : user.getEndereco().stream().map(EnderecoResponseDTO::from).toList();
        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getPhone(), enderecos);
    }
}
