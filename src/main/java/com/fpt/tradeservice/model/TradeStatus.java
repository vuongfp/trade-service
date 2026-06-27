package com.fpt.tradeservice.model;

/**
 * Trang thai trong trade lifecycle (don gian hoa cho Day 1).
 * NEW -> ENRICHED -> CONFIRMED -> SETTLED, hoac CANCELLED.
 */
public enum TradeStatus {
    NEW,
    ENRICHED,
    CONFIRMED,
    SETTLED,
    CANCELLED
}
