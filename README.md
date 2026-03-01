# MovieBooker Platform (Microservices) — Full Scenario Coverage

This repo implements **all requested read + write scenarios** plus **payment + notification + user services**.

## Services
- **user-service (8080)**: user contact profile (email/phone)
- **partner-service (8081)**: partner onboarding, theatres, screens, seats
- **catalog-service (8082)**: movies + shows CRUD + per-show seat inventory allocation + browse queries
- **booking-service (8083)**: seat holds (Redis), booking confirm/cancel/bulk-cancel, offers/pricing
- **payment-service (8084)**: payment charge endpoint (idempotent)
- **notification-service (8085)**: stores notifications (email/sms/push) as demo sink

## Scenarios implemented

### Read
1) **Browse theatres currently running a show** (movie selected) in a city on a chosen date (with timings)  
- `GET catalog-service /api/b2c/theatres-running?city&date&movieTitle`

2) **Offers**
- **50% discount on the third ticket** (eligible cities/theatres configured)
- **Afternoon show gets 20% discount** (configurable window)
Offers are applied automatically during booking confirmation.

### Write
1) **Book tickets** (select theatre/show timing/seatIds)  
- `POST booking-service /api/b2c/holds` then `POST /api/b2c/bookings:confirm`

2) **Theatres create/update/delete shows**  
- `POST/PUT/DELETE catalog-service /api/b2b/shows`

3) **Bulk booking and cancellation**
- Bulk booking: pass many seats in a single hold/confirm
- Bulk cancellation: `POST booking-service /api/b2c/bookings:bulk-cancel`

4) **Theatres allocate/update seat inventory for the show**
- `POST catalog-service /api/b2b/shows/{showId}/inventory` with blockedSeatIds

## Run locally
```bash
docker compose up --build
```

Swagger
- http://localhost:8080/swagger-ui.html (User)
- http://localhost:8081/swagger-ui.html (Partner)
- http://localhost:8082/swagger-ui.html (Catalog)
- http://localhost:8083/swagger-ui.html (Booking)
- http://localhost:8084/swagger-ui.html (Payment)
- http://localhost:8085/swagger-ui.html (Notification)

## Demo tokens
- Partner APIs: `Authorization: Bearer demo-partner-token`
- User APIs: `Authorization: Bearer demo-user-token`
- Internal service-to-service calls: `Authorization: Bearer demo-internal-token`

## Minimal demo flow
1) Browse theatres running a movie:
```bash
curl -H "Authorization: Bearer demo-user-token" "http://localhost:8082/api/b2c/theatres-running?city=Bangalore&date=2026-02-28&movieTitle=Inception"
```

2) List shows for a date (pick showId/screenId):
```bash
curl -H "Authorization: Bearer demo-user-token" "http://localhost:8082/api/b2c/shows?date=2026-02-28"
```

3) Hold seats:
```bash
curl -X POST -H "Authorization: Bearer demo-user-token" -H "Content-Type: application/json" http://localhost:8083/api/b2c/holds -d '{ "showId":"<SHOW_ID>", "screenId":"<SCREEN_ID>", "seatIds":["<SEAT1>","<SEAT2>","<SEAT3>"] }'
```

4) Confirm booking (offers auto-applied):
```bash
curl -X POST -H "Authorization: Bearer demo-user-token" -H "Content-Type: application/json" http://localhost:8083/api/b2c/bookings:confirm -d '{ "holdId":"<HOLD_ID>", "paymentMethod":"UPI" }'
```

5) Bulk cancel:
```bash
curl -X POST -H "Authorization: Bearer demo-user-token" -H "Content-Type: application/json" http://localhost:8083/api/b2c/bookings:bulk-cancel -d '{ "bookingIds":["<ID1>","<ID2>"] }'
```

## Diagrams
See `docs/diagrams.md` (Mermaid).

## Resilience (Circuit Breaker + Fallback)
- Resilience4j circuit breakers are applied on inter-service calls.
- booking-service uses circuit breakers for partner/catalog/payment/user/notification calls (see `ServiceClients`).
- catalog-service uses circuit breaker for partner calls.

## Gateway / Discovery / Config
- **Eureka**: http://localhost:8761
- **Config Server**: http://localhost:8888 (native repo mounted from `config-repo/`)
- **API Gateway**: http://localhost:8088 (routes to services via discovery)
