package br.com.pholiveira.restaurante.core.kafka

data class RestauranteCriadoEvent(
    val id: Long,
    val nome: String,
    val cnpj: String
)
