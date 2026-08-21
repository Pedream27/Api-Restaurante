package br.com.pholiveira.restaurante.core.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain

@Configuration
@EnableWebSecurity
class SecurityConfig {

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        return http
            .csrf { it.disable() } // Desativa CSRF pois nossa API é REST stateless
            .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) } // Sem sessão (JWT)
            .authorizeHttpRequests { auth ->
                auth
                    // Libera o H2 Console e o Swagger
                    .requestMatchers("/h2-console/**").permitAll()
                    .requestMatchers("/**").permitAll()
                    .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                    
                    // Rotas públicas do negócio (Ex: ver restaurantes abertos ou detalhes)
                    .requestMatchers(HttpMethod.GET, "/restaurantes/abertos", "/restaurantes/{id}").permitAll()
                    
                    // Demais requisições (POST, PUT, DELETE) exigirão autenticação
                    .anyRequest().authenticated()
            }
            .headers { it.frameOptions { frame -> frame.disable() } } // Necessário para o H2 renderizar no navegador
            .build()
    }
}