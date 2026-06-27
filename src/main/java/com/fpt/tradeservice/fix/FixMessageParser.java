package com.fpt.tradeservice.fix;

import com.fpt.tradeservice.dto.TradeRequest;
import com.fpt.tradeservice.model.Side;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Parse message FIX (chuoi tag=value) thanh TradeRequest.
 *
 * FIX message mau:
 * "8=FIX.4.4|35=D|55=AAPL|54=1|38=100|44=192.55|49=GOLDMAN"
 *
 * Moi phan cach boi '|' (trong thuc te la ky tu SOH, ASCII 0x01).
 * Moi phan la cap tag=value. Tag la so co dinh tren toan the gioi:
 *   35 = MsgType (D = NewOrderSingle)
 *   55 = Symbol
 *   54 = Side (1=Buy, 2=Sell)
 *   38 = OrderQty
 *   44 = Price
 *   49 = SenderCompID (dung lam counterparty)
 *
 * Day la parser DON GIAN de hieu nguyen ly.
 * Production dung thu vien QuickFIX/J (xu ly session, checksum, heartbeat...).
 */
public class FixMessageParser {

    public static final String TAG_MSG_TYPE = "35";
    public static final String TAG_SYMBOL = "55";
    public static final String TAG_SIDE = "54";
    public static final String TAG_QUANTITY = "38";
    public static final String TAG_PRICE = "44";
    public static final String TAG_SENDER = "49";

    /**
     * Buoc 1: tach chuoi FIX thanh Map<tag, value>.
     * "8=FIX.4.4|55=AAPL|54=1" -> {"8":"FIX.4.4", "55":"AAPL", "54":"1"}
     */
    public Map<String, String> parseToMap(String fixMessage) {
        Map<String, String> fields = new HashMap<>();
        String[] pairs = fixMessage.split("\\|");

        for (String pair : pairs) {
            String[] parts = pair.split("=", 2);
            if (parts.length == 2) {
                fields.put(parts[0].trim(), parts[1].trim());
            }
        }
        return fields;
    }

    /**
     * Buoc 2: tu Map<tag, value> tao TradeRequest.
     * Chi xu ly NewOrderSingle (35=D). Message khac thi bao loi.
     */
    public TradeRequest toTradeRequest(String fixMessage) {
        Map<String, String> fields = parseToMap(fixMessage);

        // Kiem tra loai message
        String msgType = fields.get(TAG_MSG_TYPE);
        if (!"D".equals(msgType)) {
            throw new IllegalArgumentException(
                    "Chi ho tro NewOrderSingle (35=D), nhan duoc 35=" + msgType);
        }

        // Kiem tra du truong bat buoc
        requireField(fields, TAG_SYMBOL, "Symbol (55)");
        requireField(fields, TAG_SIDE, "Side (54)");
        requireField(fields, TAG_QUANTITY, "OrderQty (38)");
        requireField(fields, TAG_PRICE, "Price (44)");

        // Chuyen doi
        String symbol = fields.get(TAG_SYMBOL);
        Side side = parseSide(fields.get(TAG_SIDE));
        long quantity = Long.parseLong(fields.get(TAG_QUANTITY));
        BigDecimal price = new BigDecimal(fields.get(TAG_PRICE));
        String counterparty = fields.getOrDefault(TAG_SENDER, null);

        return new TradeRequest(symbol, side, quantity, price, counterparty);
    }

    private Side parseSide(String value) {
        return switch (value) {
            case "1" -> Side.BUY;
            case "2" -> Side.SELL;
            default -> throw new IllegalArgumentException(
                    "Side khong hop le: " + value + " (chi chap nhan 1=Buy, 2=Sell)");
        };
    }

    private void requireField(Map<String, String> fields, String tag, String name) {
        if (!fields.containsKey(tag)) {
            throw new IllegalArgumentException("Thieu truong bat buoc: " + name);
        }
    }
}