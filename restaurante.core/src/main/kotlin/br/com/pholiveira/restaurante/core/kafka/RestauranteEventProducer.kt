package br.com.pholiveira.restaurante.core.kafka

import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Service

@Service
class RestauranteEventProducer(
    private val kafkaTemplate: KafkaTemplate<String, Any>
) {

    private val log = LoggerFactory.getLogger(javaClass)
    private val topico = "restaurante-criado-topico"

    fun enviarEventoRestauranteCriado(evento: RestauranteCriadoEvent) {
        kafkaTemplate.send(topico, evento.id.toString(), evento)
        log.info("Evento restaurante criado enviado ao tópico {}: id={}, nome={}", topico, evento.id, evento.nome)
    }
}
