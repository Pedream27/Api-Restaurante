package br.com.pholiveira.restaurante.core

import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.TestPropertySource

@SpringBootTest
@TestPropertySource(
    properties = [
        "api.security.token.secret=test-jwt-secret-local-only",
        "spring.autoconfigure.exclude=org.springframework.boot.kafka.autoconfigure.KafkaAutoConfiguration"
    ]
)
class ApplicationTests {

    @Test
    fun contextLoads() {
    }
}
