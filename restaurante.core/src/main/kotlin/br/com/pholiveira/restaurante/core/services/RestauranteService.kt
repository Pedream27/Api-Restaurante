package br.com.pholiveira.restaurante.core.services

import br.com.pholiveira.restaurante.core.exceptions.RecursoNaoEncontradoException
import br.com.pholiveira.restaurante.core.kafka.RestauranteCriadoEvent
import br.com.pholiveira.restaurante.core.kafka.RestauranteEventProducer
import br.com.pholiveira.restaurante.core.models.ItemCardapio
import br.com.pholiveira.restaurante.core.models.Restaurante
import br.com.pholiveira.restaurante.core.repository.ItemCardapioRepository
import br.com.pholiveira.restaurante.core.repository.RestauranteRepository
import org.springframework.stereotype.Service

@Service
class RestauranteService(
    private val restauranteRepository: RestauranteRepository,
    private val itemCardapioRepository: ItemCardapioRepository,
    private val eventProducer: RestauranteEventProducer
) {

    fun criarRestaurante(restaurante: Restaurante): Restaurante {
        val novoRestaurante = restauranteRepository.save(restaurante)
        val id = novoRestaurante.id
            ?: throw IllegalStateException("Restaurante persistido sem id")

        eventProducer.enviarEventoRestauranteCriado(
            RestauranteCriadoEvent(
                id = id,
                nome = novoRestaurante.nome,
                cnpj = novoRestaurante.cnpj
            )
        )

        return novoRestaurante
    }

    fun listarRestaurantesAbertos(): List<Restaurante> {
        return restauranteRepository.findByStatusFuncionamentoTrue()
    }

    fun buscarPorId(id: Long): Restaurante {
        return restauranteRepository.findById(id)
            .orElseThrow { RecursoNaoEncontradoException("Restaurante não encontrado com o ID: $id") }
    }

    fun adicionarItemCardapio(restauranteId: Long, item: ItemCardapio): ItemCardapio {
        val restaurante = buscarPorId(restauranteId)
        val novoItem = item.copy(restaurante = restaurante)
        return itemCardapioRepository.save(novoItem)
    }

    fun editarItemCardapio(itemId: Long, atualizado: ItemCardapio): ItemCardapio {
        val itemExistente = itemCardapioRepository.findById(itemId)
            .orElseThrow { RecursoNaoEncontradoException("Item do cardápio não encontrado") }

        val itemModificado = itemExistente.copy(
            nomePrato = atualizado.nomePrato,
            descricao = atualizado.descricao,
            preco = atualizado.preco
        )
        return itemCardapioRepository.save(itemModificado)
    }

    fun removerItemCardapio(itemId: Long) {
        if (!itemCardapioRepository.existsById(itemId)) {
            throw RecursoNaoEncontradoException("Item não encontrado")
        }
        itemCardapioRepository.deleteById(itemId)
    }
}
