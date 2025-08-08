# 🎬 BoxCinema — Online Cinema Ticketing Platform (Personal Project)

**CineVision** is a microservices-based, full-stack web application I built with **Java (Spring Boot & Spring Cloud)** and **React**.  
It demonstrates my ability to design, develop, and deploy scalable, distributed systems with modern backend and frontend frameworks.

---

## 🎯 Project Overview

CineVision is an **online cinema ticket booking system** designed to make it easy for users to browse movies, view details, choose seats, and securely purchase tickets.

### Key Features
- Browse **currently showing** and **upcoming** movies.
- View rich movie details: plot, cast, release date, and more.
- City & theater selection, dynamic seat map, and ticket type options (adult/student).
- Secure payment flow with email confirmation of ticket details.
- Authenticated users can post comments on movies.
- **Role-based access control** — only admins can add movies, actors, or directors.
- JWT-based authentication for API security.

---

## 🛠️ Tech Stack

### Backend
- **Java 17**, Spring Boot 2.7, Spring Cloud (Netflix Eureka, Gateway, Config)
- Spring Data JPA, Spring Security, Lombok, WebClient
- Apache Kafka (async messaging)
- JWT (auth & authorization)
- Java Mail Sender + FreeMarker (templated emails)
- Zipkin + Sleuth (distributed tracing)
- Resilience4j (circuit breaker)
- PostgreSQL, MongoDB, Redis
- Docker & Docker Compose (containerized local dev)

### Frontend
- **React** (JavaScript)
- Redux (state management)
- Bootstrap + custom CSS
- Axios (HTTP client)

---

## 🧩 Microservices Architecture

**Services I built:**
1. **API Gateway** — request routing, security enforcement (Spring Cloud Gateway).
2. **Eureka Server** — service discovery (Netflix Eureka) secured with Spring Security.
3. **Movie Service** — manages movie data, theaters, and caching with Redis; PostgreSQL DB.
4. **User Service** — user accounts, password encryption, JWT issuance; MongoDB DB.
5. **Email Service** — listens to Kafka events, sends transactional emails via Java Mail Sender.

**Service Communication**
- **Synchronous**: WebFlux between Movie and User services.
- **Asynchronous**: Kafka between Movie and Email services.

**Observability**
- Distributed logging & tracing with Zipkin + Sleuth.
- Circuit breaking & fault tolerance with Resilience4j.

---

## 🖼️ Architecture Diagram

![Architecture Diagram](architectural_design.jpeg)

---

## 🚀 Running the Project Locally

**Prerequisites**
- Java 17
- Node.js (LTS)
- Docker & Docker Compose

### 1️⃣ Start Infrastructure
```bash
docker compose up -d
```
This starts PostgreSQL, MongoDB, Kafka, Redis, and Zipkin containers.

### 2️⃣ Run Backend Services
In order:
1. **Eureka Server** — run `EurekaServerApplication`
2. **API Gateway** — run `ApiGatewayApplication`
3. **Movie Service** — run `MovieServiceApplication`
4. **User Service** — run `UserServiceApplication`
5. **Email Service** — run `EmailServiceApplication`  
   *(Update `application.yml` with your email SMTP settings)*

### 3️⃣ Run Frontend
```bash
cd frontend
npm install
npm start
```
The React app runs at [http://localhost:3000](http://localhost:3000).

---

## 📬 Example Flow
1. User visits the homepage and selects a movie.
2. Picks city & theater → selects seats → chooses ticket type.
3. Completes payment → receives ticket email confirmation.
4. If logged in, can leave a review for the movie.

---

## 🖥️ UI Preview
![Homepage](homa_page.jpg)  
[More Screenshots](https://github.com/VonHumbolt/CineVisionMicroserviceProject/tree/main/frontend)

---

## 📌 Why I Built This
- To demonstrate end-to-end microservice design & implementation.
- To apply **Spring Cloud patterns** (Gateway, Eureka, Config, resilience).
- To practice **asynchronous messaging** with Kafka.
- To integrate multiple databases in one system (PostgreSQL, MongoDB, Redis).
- To deploy and manage services with Docker Compose.

---

## 📫 Contact
**Samuel Ogunbodede**  
📧 samiwogdev.com  
🔗 [LinkedIn](https://www.linkedin.com/in/samuel-ogunbodede-332040211/)  
💻 [GitHub](https://github.com/samiwogdev)

---
