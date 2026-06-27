package com.fpt.tradeservice.model;

/**
 * Huong giao dich. enum = tap gia tri co dinh, an toan kieu (type-safe).
 * Python ban dung str "BUY"/"SELL" de loi chinh ta khong bat duoc;
 * Java enum bat loi ngay luc compile.
 */
public enum Side {
    BUY,
    SELL
}
