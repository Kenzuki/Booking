# Booking

A small REST service modeling hotel bookings — used as the running exercise project
for a structured backend prep plan. Each tagged commit (`step-01`, `step-02`, ...)
corresponds to a focused topic.

> **Status:** active learning project, not production code. The domain is
> intentionally small (one aggregate, ~5 endpoints) so it can be re-shaped to
> demonstrate different techniques as the plan progresses.

## Stack (current)

- Java 25, Spring Boot 4.x
- In-memory repository (JPA arrives later)
- JUnit 5 + AssertJ
- Maven

## Running

```bash
./mvnw spring-boot:run
```

API on `http://localhost:8080`.

## API

| Method | Path                              | Purpose                |
|--------|-----------------------------------|------------------------|
| POST   | `/api/bookings`                   | Create pending booking |
| GET    | `/api/bookings/{id}`              | Get booking            |
| GET    | `/api/bookings`                   | List bookings          |
| POST   | `/api/bookings/{id}/confirmation` | Confirm with payment   |
| POST   | `/api/bookings/{id}/cancellation` | Cancel                 |
