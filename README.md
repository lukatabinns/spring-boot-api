# 🧠 Microservices Demo — Spring Boot + Spring Cloud Gateway + JWT Auth

This project demonstrates a microservices architecture built with **Spring Boot**, **Spring Cloud Gateway**, **Spring Security (JWT)**, and **Docker Compose**.  
It includes multiple services communicating securely via JWT tokens issued by the Auth Service.

---

## 🚀 Architecture Overview

┌──────────────────────────┐
│ API Gateway │ ← Handles routing + JWT validation
│ (Spring Cloud Gateway) │
└────────────┬─────────────┘
│
┌──────────┼──────────┐
│ │ │
┌──────┐ ┌────────┐ ┌────────┐
│ Auth │ │ Product│ │ Order │
│Svc │ │Svc │ │Svc │
└──────┘ └────────┘ └────────┘

### Services
| Service | Port | Description |
|----------|------|-------------|
| **gateway** | 8080 | Routes external requests and validates JWTs |
| **auth-service** | 8081 | Issues and verifies JWT access tokens |
| **product-service** | 8082 | Manages product data |
| **order-service** | 8083 | Manages customer orders |

---

## ⚙️ Tech Stack

- **Spring Boot 3.x**
- **Spring Cloud Gateway**
- **Spring Security (OAuth2 Resource Server)**
- **JWT Authentication**
- **Docker Compose** for container orchestration
- **Maven** for build and dependency management

---

## 🧱 Project Structure

├── gateway/
│ ├── src/
│ ├── pom.xml
│ └── Dockerfile
│
├── auth-service/
│ ├── src/
│ ├── pom.xml
│ └── Dockerfile
│
├── product-service/
│ ├── src/
│ ├── pom.xml
│ └── Dockerfile
│
├── order-service/
│ ├── src/
│ ├── pom.xml
│ └── Dockerfile
│
└── docker-compose.yml
---

## 🏗️ Build Instructions

### 🧩 Option 1: Run Everything with Docker Compose (Recommended)

1. **Build all microservices:**
   ```bash
   mvn clean package -DskipTests

# Terminal 1
cd auth-service
mvn spring-boot:run

# Terminal 2
cd product-service
mvn spring-boot:run

# Terminal 3
cd order-service
mvn spring-boot:run

# Terminal 4
cd gateway
mvn spring-boot:run

Authorization: Bearer <token>

mvn -v

This project is provided as a demo for educational purposes.
Feel free to adapt or extend it for your own microservice systems.