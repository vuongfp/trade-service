# trade-service (Day 1)

REST API mau cho Trade Capture / Enrichment trong moi truong Capital Markets.
Muc tieu Day 1: hieu cau truc Spring Boot va chay duoc 1 service that.
Luu tru o BO NHO (chua co DB) -> Day 2 se thay bang SQL + JPA.

## Yeu cau cai dat
- JDK 17 tro len (kiem tra: `java -version`)
- 1 trong 2 cach chay duoi day

## Chay (chon 1 cach)

### Cach A - IntelliJ IDEA (KHUYEN NGHI, de nhat)
1. File > Open > chon thu muc `trade-service` (cho IntelliJ thay file pom.xml).
2. IntelliJ tu tai cac thu vien (Maven import) - cho vai phut lan dau.
3. Mo `TradeServiceApplication.java` > bam nut Run (tam giac xanh) ben canh `main`.

### Cach B - Maven dong lenh
Cai Maven (macOS: `brew install maven`), roi tu thu muc goc:
```bash
mvn spring-boot:run
```

API len o: http://localhost:8080

## Thu nhanh bang curl

```bash
# 1) Tao trade (Trade Capture) -> tra ve 201 + JSON co "id"
curl -s -X POST http://localhost:8080/api/trades \
  -H "Content-Type: application/json" \
  -d '{"symbol":"AAPL","side":"BUY","quantity":100,"price":192.55}'

# 2) Lay tat ca
curl -s http://localhost:8080/api/trades

# 3) Lay theo id (thay <ID>)
curl -s http://localhost:8080/api/trades/<ID>

# 4) Enrich (NEW -> ENRICHED)
curl -s -X POST http://localhost:8080/api/trades/<ID>/enrich

# 5) Test validation that bai -> tra 400 + danh sach loi
curl -s -X POST http://localhost:8080/api/trades \
  -H "Content-Type: application/json" \
  -d '{"symbol":"","side":"BUY","quantity":-5,"price":0}'

# 6) Lay id khong ton tai -> tra 404
curl -s http://localhost:8080/api/trades/khong-co-id-nay
```

## Cau truc (doc theo thu tu de hieu luong)
- model/        : Trade, Side, TradeStatus  (du lieu)
- dto/          : TradeRequest               (input + validation)
- repository/   : TradeRepository            (luu tru, Day 1 = in-memory)
- service/      : TradeService               (business logic)
- controller/   : TradeController            (HTTP <-> Java)
- exception/    : xu ly loi tap trung (404, 400)

## Luong 1 request POST /api/trades
Client -> Controller (@Valid) -> Service (tao Trade) -> Repository (luu) -> tra JSON 201
