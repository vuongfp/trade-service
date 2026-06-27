package com.fpt.tradeservice.controller;

import com.fpt.tradeservice.dto.TradeRequest;
import com.fpt.tradeservice.model.Trade;
import com.fpt.tradeservice.service.TradeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Tang WEB: map HTTP <-> Java. Tuong duong views.py + urls.py cua Django gop lai.
 *
 * @RestController = controller tra JSON (Spring tu chuyen object -> JSON).
 * @RequestMapping = tien to URL cho moi endpoint trong class nay.
 */
@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeService service;

    public TradeController(TradeService service) {
        this.service = service;   // dependency injection qua constructor
    }

    // GET /api/trades  -> lay tat ca
    @GetMapping
    public List<Trade> getAll() {
        return service.getAll();
    }

    // GET /api/trades/{id}  -> lay 1 trade
    @GetMapping("/{id}")
    public Trade getById(@PathVariable String id) {
        return service.getById(id);   // neu khong co -> 404 (xu ly o GlobalExceptionHandler)
    }

    // POST /api/trades  -> tao trade (Trade Capture)
    // @Valid kich hoat validation tren TradeRequest; @RequestBody = doc JSON body
    @PostMapping
    public ResponseEntity<Trade> capture(@Valid @RequestBody TradeRequest request) {
        Trade created = service.capture(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);  // 201
    }

    // POST /api/trades/{id}/enrich  -> Trade Enrichment
    @PostMapping("/{id}/enrich")
    public Trade enrich(@PathVariable String id) {
        return service.enrich(id);
    }

    @PostMapping("/{id}/confirm")
    public Trade confirm(@PathVariable String id) {
        return service.confirm(id);
    }

    // DELETE /api/trades/{id}  -> huy trade
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable String id) {
        service.cancel(id);
        return ResponseEntity.noContent().build();  // 204
    }
}
