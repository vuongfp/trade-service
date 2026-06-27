//package com.fpt.tradeservice.repository;
//
//import com.fpt.tradeservice.model.Trade;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//import java.util.concurrent.ConcurrentHashMap;

/**
 * Tang luu tru. Day 1 dung BO NHO (ConcurrentHashMap) cho don gian, chay ngay
 * khong can DB. Day 2 se thay bang Spring Data JPA + SQL that.
 *
 * @Repository: danh dau day la 1 "bean" de Spring quan ly va inject vao Service.
 * ConcurrentHashMap: thread-safe, hop voi web server xu ly nhieu request song song.
 */
//@Repository
//public class TradeRepository {
//
//    private final ConcurrentHashMap<String, Trade> store = new ConcurrentHashMap<>();
//
//    public Trade save(Trade trade) {
//        store.put(trade.getId(), trade);
//        return trade;
//    }
//
//    public Optional<Trade> findById(String id) {
//        // Optional: tranh NullPointerException, ep nguoi goi xu ly truong hop "khong co".
//        return Optional.ofNullable(store.get(id));
//    }
//
//    public List<Trade> findAll() {
//        return new ArrayList<>(store.values());
//    }
//
//    public boolean deleteById(String id) {
//        return store.remove(id) != null;
//    }
//}
/* Chueyern sang SQL DB */
package com.fpt.tradeservice.repository;

import com.fpt.tradeservice.model.Trade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeRepository extends JpaRepository<Trade, String> {

}
