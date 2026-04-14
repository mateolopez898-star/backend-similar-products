# Similar Products API

Spring Boot app that exposes a REST API to get similar products for a given product.

## Requirements

- Java 21
- Docker

## API

### GET /product/{productId}/similar

Returns a list of similar products for a given product.

**Response 200:**
```json
[
  {
    "id": "2",
    "name": "Dress",
    "price": 19.99,
    "availability": true
  }
]
```
**Response 404:** Product not found

## Architecture

The application calls two existing APIs:
- `GET /product/{productId}/similarids` — returns similar product IDs
- `GET /product/{productId}` — returns product detail

## Tech Stack

- Java 21
- Spring Boot 3.5
- RestTemplate + CompletableFuture
- Virtual Threads (Java 21)
- Docker