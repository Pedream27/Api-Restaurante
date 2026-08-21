package br.com.pholiveira.restaurante.core.kafka

import br.com.pholiveira.restaurante.core.models.Restaurante
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Service

@Service
class RestauranteEventProducer(private val kafkaTemplate: KafkaTemplate<String, Any>) {

    private val TOPICO = "restaurante-criado-topico"

    fun enviarEventoRestauranteCriado(restaurante: Restaurante) {
        kafkaTemplate.send(TOPICO, restaurante.id.toString(), restaurante)
        println("🚀 EVENTO ENVIADO AO KAFKA: Restaurante '${restaurante.nome}' enviado para o tópico $TOPICO")
    }
}