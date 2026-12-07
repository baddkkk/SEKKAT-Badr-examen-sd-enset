# Banking App — Microservices POC

A proof-of-concept banking web application built with Spring Boot, Spring Cloud, Axon Framework, and React.

## Architecture

```
React (port 3000)
       ↓
API Gateway (port 8080)  ←→  Eureka (port 8761)
       ↓
┌──────────────────────────────────────┐
│  Beneficiary Service  (port 8081)    │
│  Virement Service     (port 8082)    │
│  Chatbot Service      (port 8083)    │
└──────────────────────────────────────┘
       ↓
  Axon Server (port 8124 / dashboard 8024)
       ↓
     H2 (in-memory, per service)
```

## Services

| Service             | Port  | Tech                        |
|---------------------|-------|-----------------------------|
| discovery-service   | 8761  | Spring Cloud Eureka Server  |
| api-gateway         | 8080  | Spring Cloud Gateway        |
| beneficiary-service | 8081  | Spring Boot, Axon, H2       |
| virement-service    | 8082  | Spring Boot, Axon, H2       |
| chatbot-service     | 8083  | Spring Boot, Spring AI      |
| frontend            | 3000  | React, Vite, Tailwind CSS   |

## Startup Order

### 1. Axon Server
Download from https://developer.axoniq.io/axon-server/overview

```bash
java -jar axonserver.jar
# Dashboard: http://localhost:8024
```

### 2. Discovery Service
```bash
cd discovery-service
mvn spring-boot:run
```

### 3. Backend Services (in any order after Eureka is up)
```bash
# Beneficiary Service (Gradle)
cd beneficiary-service
./gradlew bootRun

# Virement Service (Maven)
cd virement-service
mvn spring-boot:run

# Chatbot Service (Maven) — requires OPENAI_API_KEY
cd chatbot-service
set OPENAI_API_KEY=sk-...
mvn spring-boot:run
```

### 4. API Gateway
```bash
cd api-gateway
mvn spring-boot:run
```

### 5. Frontend
```bash
cd frontend
npm install
npm run dev
# Open http://localhost:3000
```

## H2 Consoles (dev)

| Service   | URL                              | JDBC URL                     |
|-----------|----------------------------------|------------------------------|
| Beneficiary | http://localhost:8081/h2-console | jdbc:h2:mem:beneficiaires_db |
| Virement  | http://localhost:8082/h2-console | jdbc:h2:mem:virements_db     |

## API Endpoints (via Gateway on port 8080)

### Beneficiaires
| Method | Path                          | Description          |
|--------|-------------------------------|----------------------|
| GET    | /api/beneficiaires            | List all             |
| GET    | /api/beneficiaires/{id}       | Get by id            |
| POST   | /api/beneficiaires            | Create               |
| PUT    | /api/beneficiaires/{id}       | Update               |
| DELETE | /api/beneficiaires/{id}       | Delete               |

### Virements
| Method | Path                              | Description          |
|--------|-----------------------------------|----------------------|
| GET    | /api/virements                    | List all             |
| GET    | /api/virements/{id}               | Get by id            |
| POST   | /api/virements                    | Create               |
| PATCH  | /api/virements/{id}/statut        | Update statut        |
| PATCH  | /api/virements/{id}/cancel        | Cancel               |

### Chatbot
| Method | Path      | Description    |
|--------|-----------|----------------|
| POST   | /api/chat | Send a message |
