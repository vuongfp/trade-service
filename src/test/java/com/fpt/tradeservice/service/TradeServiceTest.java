package com.fpt.tradeservice.service;

import com.fpt.tradeservice.dto.TradeRequest;
import com.fpt.tradeservice.exception.InvalidTradeStateException;
import com.fpt.tradeservice.exception.TradeNotFoundException;
import com.fpt.tradeservice.model.Side;
import com.fpt.tradeservice.model.Trade;
import com.fpt.tradeservice.model.TradeStatus;
import com.fpt.tradeservice.repository.TradeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TradeServiceTest {

    @Mock
    private TradeRepository repository;

    @InjectMocks
    private TradeService service;

    private Trade sampleTrade;

    @BeforeEach
    void setUp() {
        sampleTrade = new Trade(
                "trade-001", "AAPL", Side.BUY, 100,
                new BigDecimal("192.55"), TradeStatus.NEW, Instant.now(),
                "GOLDMAN"
        );
    }

    @Test
    @DisplayName("capture: tao trade moi voi status NEW")
    void capture_taoTradeVoiStatusNew() {
        when(repository.save(any(Trade.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        TradeRequest request = new TradeRequest("AAPL", Side.BUY, 100,
                new BigDecimal("192.55"), "GOLDMAN");
        Trade result = service.capture(request);

        assertNotNull(result.getId());
        assertEquals("AAPL", result.getSymbol());
        assertEquals(Side.BUY, result.getSide());
        assertEquals(TradeStatus.NEW, result.getStatus());
        assertEquals("GOLDMAN", result.getCounterparty());
        assertNotNull(result.getCreatedAt());
        verify(repository, times(1)).save(any(Trade.class));
    }

    @Test
    @DisplayName("enrich: NEW -> ENRICHED thanh cong")
    void enrich_tuNewSangEnriched() {
        when(repository.findById("trade-001")).thenReturn(Optional.of(sampleTrade));
        when(repository.save(any(Trade.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Trade result = service.enrich("trade-001");

        assertEquals(TradeStatus.ENRICHED, result.getStatus());
        verify(repository).save(sampleTrade);
    }

    @Test
    @DisplayName("enrich: ENRICHED -> loi (khong cho enrich lan 2)")
    void enrich_tuEnrichedNemLoi() {
        sampleTrade.setStatus(TradeStatus.ENRICHED);
        when(repository.findById("trade-001")).thenReturn(Optional.of(sampleTrade));

        assertThrows(InvalidTradeStateException.class,
                () -> service.enrich("trade-001"));
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("confirm: ENRICHED -> CONFIRMED thanh cong")
    void confirm_tuEnrichedSangConfirmed() {
        sampleTrade.setStatus(TradeStatus.ENRICHED);
        when(repository.findById("trade-001")).thenReturn(Optional.of(sampleTrade));
        when(repository.save(any(Trade.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Trade result = service.confirm("trade-001");

        assertEquals(TradeStatus.CONFIRMED, result.getStatus());
    }

    @Test
    @DisplayName("confirm: NEW -> loi (chua enrich)")
    void confirm_tuNewNemLoi() {
        when(repository.findById("trade-001")).thenReturn(Optional.of(sampleTrade));

        InvalidTradeStateException ex = assertThrows(
                InvalidTradeStateException.class,
                () -> service.confirm("trade-001"));
        assertTrue(ex.getMessage().contains("NEW"));
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("getById: id ton tai -> tra ve trade")
    void getById_timThay() {
        when(repository.findById("trade-001")).thenReturn(Optional.of(sampleTrade));

        Trade result = service.getById("trade-001");

        assertEquals("AAPL", result.getSymbol());
    }

    @Test
    @DisplayName("getById: id khong ton tai -> TradeNotFoundException")
    void getById_khongTimThay() {
        when(repository.findById("id-khong-co")).thenReturn(Optional.empty());

        assertThrows(TradeNotFoundException.class,
                () -> service.getById("id-khong-co"));
    }
}