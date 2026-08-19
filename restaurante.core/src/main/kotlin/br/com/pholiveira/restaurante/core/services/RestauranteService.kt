package br.com.pholiveira.restaurante.core.services

import br.com.pholiveira.restaurante.core.models.ItemCardapio
import br.com.pholiveira.restaurante.core.models.Restaurante
import br.com.pholiveira.restaurante.core.repository.ItemCardapioRepository
import br.com.pholiveira.restaurante.core.repository.RestauranteRepository
import org.springframework.stereotype.Service

@Service
class RestauranteService(
    private val restauranteRepository: RestauranteRepository,
    private val itemCardapioRepository: ItemCardapioRepository
) {

    fun criarRestaurante(restaurante: Restaurante): Restaurante {
        return restauranteRepository.save(restaurante)
    }

    fun listarRestaurantesAbertos(): List<Restaurante> {
        return restauranteRepository.findByStatusFuncionamentoTrue()
    }

    fun buscarPorId(id: Long): Restaurante {
        return restauranteRepository.findById(id)
            .orElseThrow { RuntimeException("Restaurante não encontrado com o ID: $id") }
    }

    fun adicionarItemCardapio(restauranteId: Long, item: ItemCardapio): ItemCardapio {
        val restaurante = buscarPorId(restauranteId)
        val novoItem = item.copy(restaurante = restaurante)
        return itemCardapioRepository.save(novoItem)
    }

    fun editarItemCardapio(itemId: Long, atualizado: ItemCardapio): ItemCardapio {
        val itemExistente = itemCardapioRepository.findById(itemId)
            .orElseThrow { RuntimeException("Item do cardápio não encontrado") }
        
        val itemModificado = itemExistente.copy(
            nomePrato = atualizado.nomePrato,
            descricao = atualizado.descricao,
            preco = atualizado.preco
        )
        return itemCardapioRepository.save(itemModificado)
    }

    fun removerItemCardapio(itemId: Long) {
        if (!itemCardapioRepository.existsById(itemId)) {
            throw RuntimeException("Item não encontrado")
        }
        itemCardapioRepository.deleteById(itemId)
    }
}