package com.fpt.tradeservice.kafka;

import com.fpt.tradeservice.dto.TradeEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * GUI trade event vao Kafka topic.
 *
 * KafkaTemplate: Spring cung cap san, tuong tu RestTemplate nhung cho Kafka.
 * Anh chi can goi send(topic, key, value) — Spring lo ket noi, serialize, gui.
 *
 * Key = trade id: dam bao moi trade cua cung mot id luon roi vao cung partition
 * -> giu dung thu tu xu ly (NEW truoc ENRICHED truoc CONFIRMED).
 * Day la diem phong van hay hoi: "lam sao dam bao ordering trong Kafka?"
 */
@Component
public class TradeEventProducer {

    private static final Logger log = LoggerFactory.getLogger(TradeEventProducer.class);
    private static final String TOPIC = "trade-events";

    private final KafkaTemplate<String, TradeEvent> kafkaTemplate;

    public TradeEventProducer(KafkaTemplate<String, TradeEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(TradeEvent event) {
        kafkaTemplate.send(TOPIC, event.id(), event)
                .whenComplete((result, error) -> {
                    if (error != null) {
                        log.error("Gui event THAT BAI cho trade {}: {}",
                                event.id(), error.getMessage());
                    } else {
                        log.info("Gui event THANH CONG: trade={}, status={}, partition={}",
                                event.id(), event.status(),
                                result.getRecordMetadata().partition());
                    }
                });
    }
}