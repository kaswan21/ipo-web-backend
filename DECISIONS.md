# Architectural Decisions

## Decision 001

Database: PostgreSQL

Reason:
Industry standard relational database with excellent Spring Boot support.

---

## Decision 002

Build Tool: Maven

Reason:
Widely adopted in enterprise Java applications.

---

## Decision 003

Authentication Strategy

Business APIs first.
Security will be introduced later using Spring Security and JWT.

Reason:
Allows focus on domain modeling and API design before security complexity.
