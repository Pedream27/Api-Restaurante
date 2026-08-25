package br.com.pholiveira.restaurante.core.exceptions

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.LocalDateTime

data class ErroResposta(
    val timestamp: LocalDateTime = LocalDateTime.now(),
    val status: Int,
    val error: String,
    val message: Any
)

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException::class)
    fun handleNotFound(ex: RecursoNaoEncontradoException): ResponseEntity<ErroResposta> {
        val erro = ErroResposta(
            status = HttpStatus.NOT_FOUND.value(),
            error = "Recurso não encontrado",
            message = ex.message ?: "Recurso não encontrado"
        )
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationExceptions(ex: MethodArgumentNotValidException): ResponseEntity<ErroResposta> {
        val erros = mutableMapOf<String, String>()
        ex.bindingResult.fieldErrors.forEach { error ->
            erros[error.field] = error.defaultMessage ?: "Campo inválido"
        }

        val erro = ErroResposta(
            status = HttpStatus.BAD_REQUEST.value(),
            error = "Erro de Validação",
            message = erros
        )
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro)
    }
}
