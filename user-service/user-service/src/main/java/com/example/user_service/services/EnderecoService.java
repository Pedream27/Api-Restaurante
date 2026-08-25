package com.example.user_service.services;

import com.example.user_service.domain.Endereco;
import com.example.user_service.exception.RecursoNaoEncontradoException;
import com.example.user_service.repository.EnderecoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EnderecoService {

    private final EnderecoRepository enderecoRepository;

    @Transactional
    public Endereco salvar(Endereco endereco) {
        // Aqui você pode adicionar regras de negócio adicionais, como validar 
        // se o usuário associado (endereco.getUsuario()) existe no banco de dados.
        return enderecoRepository.save(endereco);
    }

    @Transactional(readOnly = true)
    public Endereco buscarPorId(UUID id) {
        return enderecoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Endereço não encontrado com o ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<Endereco> listarPorUsuario(UUID usuarioId) {
        return enderecoRepository.findByUserId(usuarioId);
    }

    @Transactional
    public Endereco atualizar(UUID id, Endereco enderecoAtualizado) {
        Endereco enderecoExistente = buscarPorId(id);

        // Atualizando os dados
        enderecoExistente.setRua(enderecoAtualizado.getRua());
        enderecoExistente.setNumero(enderecoAtualizado.getNumero());
        enderecoExistente.setBairro(enderecoAtualizado.getBairro());
        enderecoExistente.setCidade(enderecoAtualizado.getCidade());
        enderecoExistente.setCep(enderecoAtualizado.getCep());
        // Não costumamos atualizar o 'usuario' do endereço, mas se for o caso, você pode mapear aqui.

        return enderecoRepository.save(enderecoExistente);
    }

    @Transactional
    public void deletar(UUID id) {
        Endereco endereco = buscarPorId(id);
        enderecoRepository.delete(endereco);
    }
}
