package br.com.pholiveira.restaurante.core.controllers

import br.com.pholiveira.restaurante.core.models.ItemCardapio
import br.com.pholiveira.restaurante.core.models.Restaurante
import br.com.pholiveira.restaurante.core.services.RestauranteService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/restaurantes")
@Tag(name = "Restaurantes", description = "Gerenciamento de restaurantes e seus respectivos cardápios")
class RestauranteController(private val service: RestauranteService) {

    @Operation(summary = "Cadastrar novo restaurante", description = "Cria um novo registro de restaurante no sistema (RF01).")
    @ApiResponses(value = [
        ApiResponse(responseCode = "201", description = "Restaurante criado com sucesso"),
        ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos")
    ])
    @PostMapping
    fun criar(@RequestBody restaurante: Restaurante): ResponseEntity<Restaurante> {
        val novo = service.criarRestaurante(restaurante)
        return ResponseEntity.status(HttpStatus.CREATED).body(novo)
    }

    @Operation(summary = "Listar restaurantes abertos", description = "Retorna uma lista contendo todos os restaurantes que estão atualmente com o status aberto (RF03).")
    @ApiResponse(responseCode = "200", description = "Lista obtida com sucesso")
    @GetMapping("/abertos")
    fun listarAbertos(): List<Restaurante> {
        return service.listarRestaurantesAbertos()
    }

    @Operation(summary = "Buscar restaurante por ID", description = "Retorna os detalhes de um restaurante específico e seu cardápio completo com base no ID (RF04).")
    @ApiResponses(value = [
        ApiResponse(responseCode = "200", description = "Restaurante encontrado"),
        ApiResponse(responseCode = "404", description = "Restaurante não encontrado")
    ])
    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): ResponseEntity<Restaurante> {
        val restaurante = service.buscarPorId(id)
        return ResponseEntity.ok(restaurante)
    }

    @Operation(summary = "Adicionar prato ao cardápio", description = "Adiciona um novo item ao cardápio do restaurante informado (RF02).")
    @ApiResponses(value = [
        ApiResponse(responseCode = "201", description = "Item do cardápio criado com sucesso"),
        ApiResponse(responseCode = "404", description = "Restaurante não encontrado")
    ])
    @PostMapping("/{id}/cardapio")
    fun adicionarPrato(@PathVariable id: Long, @RequestBody item: ItemCardapio): ResponseEntity<ItemCardapio> {
        val novoItem = service.adicionarItemCardapio(id, item)
        return ResponseEntity.status(HttpStatus.CREATED).body(novoItem)
    }

    @Operation(summary = "Editar prato do cardápio", description = "Atualiza as informações de um item existente no cardápio (RF02).")
    @ApiResponses(value = [
        ApiResponse(responseCode = "200", description = "Item atualizado com sucesso"),
        ApiResponse(responseCode = "404", description = "Item do cardápio não encontrado")
    ])
    @PutMapping("/cardapio/{itemId}")
    fun editarPrato(@PathVariable itemId: Long, @RequestBody item: ItemCardapio): ResponseEntity<ItemCardapio> {
        val atualizado = service.editarItemCardapio(itemId, item)
        return ResponseEntity.ok(atualizado)
    }

    @Operation(summary = "Remover prato do cardápio", description = "Exclui um item do cardápio com base no ID do item (RF02).")
    @ApiResponses(value = [
        ApiResponse(responseCode = "204", description = "Item removido com sucesso"),
        ApiResponse(responseCode = "404", description = "Item do cardápio não encontrado")
    ])
    @DeleteMapping("/cardapio/{itemId}")
    fun removerPrato(@PathVariable itemId: Long): ResponseEntity<Void> {
        service.removerItemCardapio(itemId)
        return ResponseEntity.noContent().build()
    }
}