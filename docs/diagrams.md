# Architecture Diagrams (Mermaid)

## High-level
```mermaid
flowchart LR
  U[End Customer] --> BFF[API Gateway / BFF]
  P[Theatre Partner] --> BFF

  BFF --> US[User Service]
  BFF --> PAR[Partner Service]
  BFF --> CAT[Catalog Service]
  BFF --> BKG[Booking Service]

  BKG --> PAY[Payment Service]
  BKG --> NOTI[Notification Service]

  PAR --> PARDB[(Partner DB)]
  CAT --> CATDB[(Catalog DB)]
  BKG --> BKGDB[(Booking DB)]
  PAY --> PAYDB[(Payment DB)]
  NOTI --> NOTIDB[(Notification DB)]
  US --> USDB[(User DB)]
  BKG --> REDIS[(Redis Seat Holds TTL)]
```

## Read: theatres running selected movie
```mermaid
sequenceDiagram
  autonumber
  participant UI as Customer
  participant CAT as Catalog
  participant CDB as Catalog DB
  participant PAR as Partner

  UI->>CAT: GET /b2c/theatres-running
  CAT->>CDB: Query shows by movie+date
  CDB-->>CAT: shows(screenId,startTime)
  CAT->>PAR: lookup screens -> theatres
  PAR-->>CAT: theatre/screen details
  CAT-->>UI: grouped theatres + timings
```

## Write: hold + confirm (offers + payment + notification)
```mermaid
sequenceDiagram
  autonumber
  participant UI as Customer
  participant BKG as Booking
  participant CAT as Catalog
  participant PAR as Partner
  participant REDIS as Redis
  participant PAY as Payment
  participant BDB as Booking DB
  participant US as User
  participant NOTI as Notification

  UI->>BKG: POST /holds
  BKG->>CAT: show details
  BKG->>PAR: seats for screen
  BKG->>CAT: per-seat allocation check
  BKG->>REDIS: store hold (TTL)
  BKG-->>UI: holdId

  UI->>BKG: POST /bookings:confirm
  BKG->>REDIS: load hold
  BKG->>PAR: theatre meta (city/theatre)
  BKG->>BKG: apply offers
  BKG->>PAY: /charge (idempotent)
  PAY-->>BKG: paymentRef
  BKG->>BDB: write booking + locks
  BKG->>US: get email/phone
  BKG->>NOTI: notify
  BKG-->>UI: booking summary
```

## Theatre inventory allocation
```mermaid
sequenceDiagram
  autonumber
  participant Partner as Theatre Partner
  participant CAT as Catalog
  participant CDB as Catalog DB
  Partner->>CAT: POST /b2b/shows/{id}/inventory
  CAT->>CDB: set show_seats BLOCKED/AVAILABLE
  CAT-->>Partner: OK
```

## Bulk cancellation
```mermaid
sequenceDiagram
  autonumber
  participant UI as Customer
  participant BKG as Booking
  participant BDB as Booking DB
  participant NOTI as Notification
  UI->>BKG: POST /bookings:bulk-cancel
  loop each bookingId
    BKG->>BDB: mark CANCELLED
    BKG->>BDB: delete seat locks
    BKG->>NOTI: notify cancellation
  end
  BKG-->>UI: results
```


### Async Notifications (Kafka)
- booking-service publishes `BookingConfirmedEvent` to Kafka topic `booking.confirmed`.
- notification-service consumes and persists/sends notification.
