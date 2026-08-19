package br.com.pholiveira.restaurante.core.repository

import br.com.pholiveira.restaurante.core.models.ItemCardapio
import br.com.pholiveira.restaurante.core.models.Restaurante
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface RestauranteRepository : JpaRepository<Restaurante, Long> {
    fun findByStatusFuncionamentoTrue(): List<Restaurante>
}

@Repository
interface ItemCardapioRepository : JpaRepository<ItemCardapio, Long>