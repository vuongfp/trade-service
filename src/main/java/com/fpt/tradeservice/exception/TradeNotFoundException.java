package com.fpt.tradeservice.exception;

/**
 * Exception nghiep vu rieng: khong tim thay trade theo id.
 * RuntimeException = "unchecked", khong bat buoc try-catch o moi cho.
 */
public class TradeNotFoundException extends RuntimeException {
    public TradeNotFoundException(String id) {
        super("Khong tim thay trade voi id = " + id);
    }
}
