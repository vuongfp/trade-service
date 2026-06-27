package com.fpt.tradeservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/**
 * Diem khoi dong cua ung dung.
 * Tuong duong "if __name__ == '__main__'" + manage.py runserver ben Django,
 * nhung @SpringBootApplication tu dong: scan cac component, cau hinh web server,
 * dependency injection... ("auto-configuration").
 */
@SpringBootApplication
public class TradeServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TradeServiceApplication.class, args);
    }
}
