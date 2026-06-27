package com.fpt.tradeservice.kafka;

import com.fpt.tradeservice.dto.TradeEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * NHAN trade event tu Kafka.
 *
 * Trong he thong that, day se la mot SERVICE RIENG (Back-office, Risk...).
 * O day ta dat chung trong trade-service de demo luong Producer -> Kafka -> Consumer.
 *
 * @KafkaListener: Spring tu dong:
 *   1. Ket noi Kafka
 *   2. Dang ky lang nghe topic "trade-events"
 *   3. Khi co message moi -> deserialize JSON thanh TradeEvent -> goi method nay
 * Anh khong viet mot dong code ket noi hay deserialize nao.
 */
@Component
public class TradeEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(TradeEventConsumer.class);

    @KafkaListener(topics = "trade-events", groupId = "trade-service-group")
    public void onTradeEvent(TradeEvent event) {
        log.info("NHAN EVENT: trade={}, symbol={}, side={}, quantity={}, price={}, status={}",
                event.id(),
                event.symbol(),
                event.side(),
                event.quantity(),
                event.price(),
                event.status());
    }
}