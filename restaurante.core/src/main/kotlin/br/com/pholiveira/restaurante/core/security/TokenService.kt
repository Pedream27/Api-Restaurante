package br.com.pholiveira.restaurante.core.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.auth0.jwt.exceptions.JWTVerificationException
import jakarta.annotation.PostConstruct
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class TokenService(
    @Value("\${api.security.token.secret}") private val secret: String
) {

    @PostConstruct
    fun validarSecret() {
        require(secret.isNotBlank()) {
            "JWT_SECRET / api.security.token.secret deve ser definido no ambiente."
        }
    }

    fun validarToken(token: String): String {
        return try {
            val algorithm = Algorithm.HMAC256(secret)
            JWT.require(algorithm)
                .withIssuer(ISSUER)
                .build()
                .verify(token)
                .subject
        } catch (_: JWTVerificationException) {
            ""
        }
    }

    companion object {
        const val ISSUER = "user_service"
    }
}
