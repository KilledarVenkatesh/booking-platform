#  Booking Platform – Backend Service

## Overview

This project implements a **backend service for a movie ticket booking platform**.

The primary focus of the solution is on:
- **Correctness**
- **Transactional safety**
- **Clean domain modeling**
- **Extensibility**
- **Architectural clarity**

Rather than implementing every possible feature, the solution prioritizes **core booking functionality** and demonstrates how the system can be **extended safely and predictably** in a real-world production environment.

---

## What the Solution Demonstrates

- A complete **write scenario** (seat booking)
- A representative **read scenario** (browse shows)
- Strong handling of **transactions and concurrency**
- Clean **domain-driven design**
- Use of **design patterns** (Builder, Repository, Service)
- Clear separation of responsibilities
- Extensibility for future features

---

## Tech Stack

| Layer | Technology |
|------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.x |
| Persistence | Spring Data JPA |
| Database | H2 (local, in-memory) |
| API Documentation | OpenAPI / Swagger |
| Build Tool | Gradle |

---

## Functional Scope

### Implemented Write Scenario (Code)

**Book movie tickets by selecting seats for a show**

This represents the **core business-critical flow** of the platform.

**Key aspects implemented:**
- Seat availability validation
- Transactional booking flow
- Prevention of double booking
- Atomic seat state transitions
- Booking persistence with audit timestamp

**Seat State Flow**
```
AVAILABLE → LOCKED → BOOKED
```

---

### Implemented Read Scenario (Code)

**Browse theatres currently running a show in a city for a chosen date**

**Endpoint**
```
GET /api/shows?movieName={name}&city={city}&showDate={yyyy-MM-dd}
```

**Returns**
- Theatre name
- Show timing
- Movie name
- City context

---

### Intentionally Not Implemented (Design-Level Only)

- Discount rules
- Bulk booking and cancellation
- Theatre CRUD APIs
- Payment gateway integration
- Authentication and authorization

These areas are **addressed at design level** and can be added without impacting the core booking workflow.

---

## High-Level Architecture & Design

### Layered Architecture
# Controller Layer
  -Exposes REST APIs
  -Handles request validation and API contracts

# Service Layer
  -Contains core business logic
  -Defines transactional boundaries
  -Manages concurrency and state transitions

# Repository Layer
  -Abstracts persistence using Spring Data JPA
  -Enables easy replacement of database implementations

# Domain Model
  -Represents core business entities (Show, Seat, Booking)
  -Encapsulates business state and lifecycle
---

## Domain Model Overview

### Show
- movieName
- theatreName
- city
- showDate
- showTime

### Seat
- showId
- seatNumber
- status
- version

### Booking
- showId
- userId
- status
- totalAmount
- createdAt

---

## Design Patterns Used

# Builder Pattern
- Used for creating domain entities (Show, Seat, Booking) to avoid constructor-ordering bugs and improve readability.

# Repository Pattern
- Abstracts persistence logic using Spring Data JPA.

# Service Layer Pattern
- Encapsulates business logic and transactional behavior.

# Transaction Script
- Used for the booking workflow.

# Optimistic Locking
- Prevents concurrent booking conflicts on seat inventory.

---

## Transaction & Concurrency Handling
# Booking executes within a single database transaction
  - Seat availability is validated inside the transaction
  - Seat state transitions are atomic
  - Optimistic locking prevents lost updates

# This ensures:
  - No partial bookings
  - No double booking
  - Predictable behavior under concurrent access

---

## Non-Functional Requirements (Design-Level)

### Scalability
  - Booking executes within a single database transaction
  - Seat availability is validated inside the transaction
  - Seat state transitions are atomic
  - Optimistic locking prevents lost updates

# This ensures:
  - No partial bookings
  - No double booking
  - Predictable behavior under concurrent access

### Availability
 - Designed for multi–availability zone deployment
 - Stateless services allow fast recovery
 - Supports high availability targets (99.99%)

### Security
  - Input validation at API boundaries
  - ORM-based persistence prevents SQL injection
  - Authentication and authorization can be added using JWT
  - HTTPS and rate limiting assumed at infrastructure level

### Payment Integration
  - Booking and payment are decoupled
  - Payment handled asynchronously
  - Booking status updated after payment confirmation
  - Idempotency ensures safe retries

### Compliance
  - PCI-DSS (payments)
  - GDPR (user data)
  - Audit logging supported via timestamps
---

## Running & Testing Locally

### Start Application
```
gradlew bootRun --args='--spring.profiles.active=local'
```

### Swagger UI
```
http://localhost:8080/swagger-ui.html
```

### Sample API Calls

# Browse Shows

GET /api/shows?movieName=Inception&city=Bangalore&showDate=2026-03-03

# Book Seats

POST /api/bookings

Request body:

{
  "seatIds": [1, 2],
  "userId": "user-123"
}

---

## Extensibility

The system supports:
- Discounts and promotions
- Payment workflows
- Multi-city expansion
- Bulk booking
- Theatre management APIs

---

## Delivery & Stakeholder Considerations

- Core booking flow prioritized due to business criticality
- Trade-offs made consciously between scope and correctness
- APIs designed for integration with existing theatre systems
- Clean separation of responsibilities to support team scalability

---

## Summary

This project implements a backend service for a movie ticket booking platform with a strong focus on transactional safety and clean architectural design. It demonstrates a complete seat booking workflow with concurrency handling to prevent double booking. A representative read scenario allows browsing shows by movie, city, and date. The solution follows layered architecture and proven design patterns to ensure maintainability and extensibility. Non-functional requirements such as scalability, availability, and security are addressed at a design level.
