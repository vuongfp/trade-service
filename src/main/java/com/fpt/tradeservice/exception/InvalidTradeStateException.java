package com.fpt.tradeservice.exception;

public class InvalidTradeStateException extends RuntimeException{
    public  InvalidTradeStateException(String currentStatus, String expectedStatus){
        super("Trade dang o trang thai " + currentStatus + ", phai la " + expectedStatus + " moi thuc hien duoc");

    }
}
