package com.fpt.tradeservice.controller;

import com.fpt.tradeservice.dto.TradeRequest;
import com.fpt.tradeservice.fix.FixMessageParser;
import com.fpt.tradeservice.model.Trade;
import com.fpt.tradeservice.service.TradeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Nhan message FIX dang text, parse thanh Trade.
 *
 * Luong: OMS gui FIX string -> FixController -> FixMessageParser -> TradeService.capture()
 *
 * Tach rieng khoi TradeController vi:
 * - TradeController nhan JSON (tu client noi bo, frontend...)
 * - FixController nhan FIX string (tu OMS, he thong ben ngoai)
 * - Hai cong vao khac nhau, cung dung chung TradeService
 */
@RestController
@RequestMapping("/api/fix")
public class FixController {

    private final FixMessageParser parser;
    private final TradeService service;

    public FixController(TradeService service) {
        this.parser = new FixMessageParser();
        this.service = service;
    }

    @PostMapping("/trade")
    public ResponseEntity<Trade> receiveFixMessage(@RequestBody String fixMessage) {
        TradeRequest request = parser.toTradeRequest(fixMessage);
        Trade trade = service.capture(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(trade);
    }
}