# SE4010 Microservices Lab

A complete microservices system built with Spring Boot, demonstrating API Gateway pattern, Docker containerization, and REST API design.

## System Architecture

```
Client (Postman / Browser)
         ↓ HTTP Requests
┌─────────────────────────────┐
│    API Gateway :8080        │
│  /items  /orders  /payments │
└──────┬──────────┬──────────┘
       ↓          ↓          ↓
   Item :8081  Order :8082  Payment :8083
```

## Services

| Service | Port | Description |
|---------|------|-------------|
| API Gateway | 8080 | Routes requests to microservices |
| Item Service | 8081 | Manages items/products |
| Order Service | 8082 | Handles orders |
| Payment Service | 8083 | Processes payments |

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Cloud Gateway** (API Gateway)
- **Docker & Docker Compose**
- **Maven**

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker & Docker Compose

## Building the Project

### Option 1: Using the build script (Windows)
```bash
build-all.bat
```

### Option 2: Build manually
```bash
# Build each service
cd item-service && mvnw clean package -DskipTests && cd ..
cd order-service && mvnw clean package -DskipTests && cd ..
cd payment-service && mvnw clean package -DskipTests && cd ..
cd api-gateway && mvnw clean package -DskipTests && cd ..
```

## Running with Docker Compose

```bash
# Build and start all services
docker-compose up --build

# Start in detached mode (background)
docker-compose up -d --build

# View running containers
docker ps

# View logs
docker-compose logs -f

# Stop all services
docker-compose down
```

## API Endpoints

All endpoints are accessed through the API Gateway on port **8080**.

### Item Service

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /items | Get all items |
| POST | /items | Create new item |
| GET | /items/{id} | Get item by ID |

### Order Service

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /orders | Get all orders |
| POST | /orders | Place new order |
| GET | /orders/{id} | Get order by ID |

### Payment Service

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /payments | Get all payments |
| POST | /payments/process | Process payment |
| GET | /payments/{id} | Get payment by ID |

## Testing with Postman

### Sample Requests

**POST /items**
```json
{
    "name": "Headphones"
}
```

**POST /orders**
```json
{
    "item": "Laptop",
    "quantity": 2,
    "customerId": "C001"
}
```

**POST /payments/process**
```json
{
    "orderId": 1,
    "amount": 1299.99,
    "method": "CARD"
}
```

## Project Structure

```
microservices-lab/
├── api-gateway/          # Spring Cloud Gateway
├── item-service/         # Item management service
├── order-service/        # Order management service
├── payment-service/      # Payment processing service
├── docker-compose.yml    # Docker Compose configuration
├── build-all.bat         # Build script for Windows
└── README.md
```

## Author

SLIIT - SE4010 Current Trends in Software Engineering
