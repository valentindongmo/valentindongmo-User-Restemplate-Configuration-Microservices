package com.order.Product_Service.kafka;


import com.order.Product_Service.event.ProductEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

@Service
public class ProductProducer {

    private static final Logger log = Logger.getLogger(ProductProducer.class.getName());
    private static final String TOPIC = "product-events";

    private final KafkaTemplate<String, ProductEvent> kafkaTemplate;

    // ✅ Injection par constructeur
    public ProductProducer(KafkaTemplate<String, ProductEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(ProductEvent event) {
        CompletableFuture<SendResult<String, ProductEvent>> future =
                kafkaTemplate.send(TOPIC, String.valueOf(event.getProductId()), event);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("✅ [KAFKA] Événement '" + event.getEventType() +
                        "' envoyé | Produit ID: " + event.getProductId() +
                        " | Partition: " + result.getRecordMetadata().partition() +
                        " | Offset: " + result.getRecordMetadata().offset());
            } else {
                log.severe("❌ [KAFKA] Échec envoi '" + event.getEventType() +
                        "' | Produit ID: " + event.getProductId() +
                        " | Erreur: " + ex.getMessage());
            }
        });
    }
}