package com.fpt.tradeservice.model;

import java.math.BigDecimal;
import java.time.Instant;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
/**
 * Domain entity: mot giao dich (trade).
 *
 * LUU Y QUAN TRONG cho dan tai chinh: gia/tien KHONG bao gio dung double/float
 * vi sai so dau phay dong. Luon dung BigDecimal. Day la cau hoi phong van hay gap.
 *
 * Day la class thuong (khong phai record) vi 'status' co the thay doi theo lifecycle.
 */
@Entity                       /* gắn vo DB*/
@Table(name = "trades")
public class Trade {
    @Id
    private String id;
    private String symbol;
    // vd: AAPL, VOD.L
    @Enumerated(EnumType.STRING)
    private Side side;            // BUY / SELL

    private long quantity;
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private TradeStatus status;

    private Instant createdAt;
    private String counterparty;

    public Trade() {
    }

    public Trade(String id, String symbol, Side side, long quantity,
                 BigDecimal price, TradeStatus status, Instant createdAt, String counterparty) {
        this.id = id;
        this.symbol = symbol;
        this.side = side;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
        this.createdAt = createdAt;
        this.counterparty = counterparty;
    }

    // Getters & setters: Java khong co @property nhu Python, phai viet ro.
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }

    public Side getSide() { return side; }
    public void setSide(Side side) { this.side = side; }

    public long getQuantity() { return quantity; }
    public void setQuantity(long quantity) { this.quantity = quantity; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public TradeStatus getStatus() { return status; }
    public void setStatus(TradeStatus status) { this.status = status; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public String getCounterparty() {
        return counterparty;
    }
    public void setCounterparty(String counterparty){ this.counterparty = counterparty; }
}
