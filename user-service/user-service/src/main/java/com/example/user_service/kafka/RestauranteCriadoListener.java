package com.example.user_service.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class RestauranteCriadoListener {

    private static final Logger log = LoggerFactory.getLogger(RestauranteCriadoListener.class);

    @KafkaListener(topics = "restaurante-criado-topico")
    public void onRestauranteCriado(RestauranteCriadoEvent event) {
        log.info("Evento restaurante criado: id={}, nome={}, cnpj={}", event.id(), event.nome(), event.cnpj());
    }
}
