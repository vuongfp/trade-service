package com.fpt.tradeservice.dto;

import com.fpt.tradeservice.model.Side;
import com.fpt.tradeservice.model.TradeStatus;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Du lieu gui qua Kafka khi trade thay doi trang thai.
 * Tach rieng khoi Trade entity vi:
 * - Khong gui toan bo entity ra ngoai (bao mat, gon nhe)
 * - Consumer khac khong can biet cau truc DB cua minh
 * - Thay doi entity khong anh huong message format (backward compatibility)
 */
public record TradeEvent(
        String id,
        String symbol,
        Side side,
        long quantity,
        BigDecimal price,
        String counterparty,
        TradeStatus status,
        Instant occurredAt
) {
}