# Coding Standards

## Java

- Use Java 21
- Follow standard naming conventions
- Prefer constructor injection
- Avoid field injection

## Spring Boot

- Follow Controller-Service-Repository architecture
- Use DTOs for request and response payloads
- Never expose entities directly through APIs
- Use Spring Validation

## Database

- PostgreSQL
- Use BIGSERIAL for primary keys
- Use proper foreign key constraints

## Error Handling

- Use Global Exception Handling
- Return consistent API responses

## Code Quality

- Follow SOLID principles
- Keep methods small and focused
- Avoid duplicate code

## API Design

- Base URL: /api/v1
- Use REST conventions
- Proper HTTP status codes

## Testing

- JUnit 5
- Mockito
