package com.fpt.tradeservice.service;

import com.fpt.tradeservice.dto.TradeRequest;
import com.fpt.tradeservice.exception.TradeNotFoundException;
import com.fpt.tradeservice.model.Trade;
import com.fpt.tradeservice.model.TradeStatus;
import com.fpt.tradeservice.repository.TradeRepository;
import org.springframework.stereotype.Service;
import com.fpt.tradeservice.exception.InvalidTradeStateException;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.transaction.annotation.Transactional;
import com.fpt.tradeservice.dto.TradeEvent;
import com.fpt.tradeservice.kafka.TradeEventProducer;

/**
 * Tang NGHIEP VU (business logic). Controller chi nhan/tra HTTP;
 * moi logic that nam o day. Tach lop ro rang = de test, de maintain
 * (dung "single responsibility" - dieu phong van architect rat thich nghe).
 *
 * Dependency Injection: TradeRepository duoc Spring TU DONG truyen vao qua constructor.
 * Khong tu "new TradeRepository()". Giong cach Django settings cung cap thanh phan,
 * nhung o day la container quan ly vong doi cua object.
 */
@Service
@Transactional(readOnly = true)
public class TradeService {

    private final TradeRepository repository;
    private final TradeEventProducer eventProducer;

    public TradeService(TradeRepository repository, TradeEventProducer eventProducer) {
        this.repository = repository;
        this.eventProducer = eventProducer;
    }

    /** TRADE CAPTURE: tao trade moi tu input cua client. */
    @Transactional
    public Trade capture(TradeRequest req) {
        Trade trade = new Trade(
                UUID.randomUUID().toString(),
                req.symbol().toUpperCase(),
                req.side(),
                req.quantity(),
                req.price(),
                TradeStatus.NEW,
                Instant.now(),
                req.counterparty()
        );
        Trade saved = repository.save(trade);
        eventProducer.publish(toEvent(saved));       // <-- THEM DONG NAY
        return saved;
    }

    public List<Trade> getAll() {
        return repository.findAll();
    }

    public Trade getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new TradeNotFoundException(id));
    }

    /**
     * TRADE ENRICHMENT (gian luoc): vi du chuyen trang thai NEW -> ENRICHED.
     * Day 3-4 se mo rong: bo sung counterparty, settlement date, reference data.
     */
    @Transactional
    public Trade enrich(String id) {
        Trade trade = getById(id);
        if (trade.getStatus() != TradeStatus.NEW) {
            throw new InvalidTradeStateException(
                    trade.getStatus().name(), TradeStatus.NEW.name());
        }
        trade.setStatus(TradeStatus.ENRICHED);
        Trade saved = repository.save(trade);
        eventProducer.publish(toEvent(saved));       // <-- THEM DONG NAY
        return saved;
    }
    @Transactional
    public Trade confirm(String id) {
        Trade trade = getById(id);

        if (trade.getStatus() != TradeStatus.ENRICHED) {
            throw new InvalidTradeStateException(
                    trade.getStatus().name(), TradeStatus.ENRICHED.name());
        }

        trade.setStatus(TradeStatus.CONFIRMED);
        Trade saved = repository.save(trade);
        eventProducer.publish(toEvent(saved));       // <-- THEM DONG NAY
        return saved;
    }
    @Transactional
    public void cancel(String id) {
        Trade trade = getById(id);   // nem 404 neu khong co
        trade.setStatus(TradeStatus.CANCELLED);
        eventProducer.publish(toEvent(trade));
        repository.deleteById(id);
    }

    private TradeEvent toEvent(Trade trade) {
        return new TradeEvent(
                trade.getId(),
                trade.getSymbol(),
                trade.getSide(),
                trade.getQuantity(),
                trade.getPrice(),
                trade.getCounterparty(),
                trade.getStatus(),
                Instant.now()
        );
    }
}
