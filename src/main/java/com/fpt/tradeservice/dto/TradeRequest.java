package com.fpt.tradeservice.dto;

import com.fpt.tradeservice.model.Side;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

import jakarta.validation.constraints.Size;
/**
 * DTO (Data Transfer Object) cho input khi tao trade.
 * Dung 'record' (Java 16+): class bat bien (immutable) gon nhe, tu sinh
 * constructor/getter/equals. Giong @dataclass(frozen=True) ben Python.
 *
 * Cac annotation la VALIDATION: neu client gui sai, Spring tu tra 400 Bad Request
 * truoc khi vao controller. Khong can tu viet if-check.
 */
public record TradeRequest(

        @NotBlank(message = "symbol khong duoc rong")
        @Size(max = 12, message = "symbol toi da 12 ky tu")
        String symbol,

        @NotNull(message = "side phai la BUY hoac SELL")
        Side side,

        @Positive(message = "quantity phai > 0")
        long quantity,

        @NotNull(message = "price bat buoc")
        @Positive(message = "price phai > 0")
        BigDecimal price,
        String counterparty
) {
}
