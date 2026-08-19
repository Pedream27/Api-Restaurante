package br.com.pholiveira.restaurante.core.models

import jakarta.persistence.*
import jakarta.validation.constraints.NotBlank

@Entity
data class ItemCardapio(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    
    @field:NotBlank(message = "O nome do prato é obrigatório")
    val nomePrato: String,
    
    @field:NotBlank(message = "A descrição do prato é obrigatória")
    val descricao: String,
    
    val preco: Double,
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurante_id")
    val restaurante: Restaurante? = null
)