# URL Shortener Service

A high-performance URL shortening REST API built with Spring Boot, featuring collision-resistant hash generation and real-time analytics.

## Tech Stack
- **Spring Boot 3.5.9** - Framework
- **Spring Data JPA** - Database ORM
- **H2 Database** - In-memory storage
- **Lombok** - Code generation
- **Maven** - Build tool

## Features
- RESTful API with 3 endpoints
- Base62 encoding algorithm (3.5 trillion unique codes)
- Automatic collision detection
- Click tracking and analytics
- Proper HTTP status codes (201, 302, 404)
- Global exception handling

## API Endpoints

### 1. Shorten URL
```http
POST /api/shorten
Content-Type: application/json

{
  "url": "https://www.example.com"
}
```

**Response:**
```json
{
  "originalUrl": "https://www.example.com",
  "shortCode": "aB3xK9z",
  "shortUrl": "http://localhost:8080/aB3xK9z"
}
```

### 2. Redirect to Original URL
```http
GET /{shortCode}
```
Returns 302 redirect to original URL

### 3. Get Analytics
```http
GET /api/stats/{shortCode}
```

**Response:**
```json
{
  "originalUrl": "https://www.example.com",
  "shortCode": "aB3xK9z",
  "clickCount": 42,
  "createdAt": "2025-12-18T10:30:00"
}
```

## Running Locally

1. Clone the repository
2. Run: `mvn spring-boot:run`
3. API available at: `http://localhost:8080`
4. H2 Console: `http://localhost:8080/h2-console`

## Architecture
- **Controller Layer**: REST endpoints
- **Service Layer**: Business logic and hash generation
- **Repository Layer**: Database operations
- **Entity Layer**: Data models

## Future Enhancements
- Custom short code aliases
- Expiration dates for URLs
- User authentication
- Rate limiting
- PostgreSQL for production