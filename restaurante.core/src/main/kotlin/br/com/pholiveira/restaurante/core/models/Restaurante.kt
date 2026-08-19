package br.com.pholiveira.restaurante.core.models

import jakarta.persistence.*
import jakarta.validation.constraints.NotBlank

@Entity
data class Restaurante(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    
    @field:NotBlank(message = "O nome do restaurante é obrigatório")
    val nome: String,
    
    @field:NotBlank(message = "O CNPJ é obrigatório")
    @Column(unique = true)
    val cnpj: String,
    
    @field:NotBlank(message = "A categoria é obrigatória")
    val categoria: String,
    
    var statusFuncionamento: Boolean = true,
    
    @OneToMany(mappedBy = "restaurante", cascade = [CascadeType.ALL], orphanRemoval = true)
    val cardapio: MutableList<ItemCardapio> = mutableListOf()
)

