#  DELHIVERY – Parcel Delivery Microservices System

## Project Overview

DELHIVERY is a production-oriented Parcel Delivery Management System built using a **Microservices Architecture**.

Unlike food delivery platforms, this system is designed specifically for:

-  Urgent document delivery
-  Small parcel logistics
-  Agent assignment & tracking
-  SLA-based retry & failure handling
-  AI-powered document verification

This project demonstrates real-world backend engineering concepts including:

- Service-to-service communication
- Event-driven architecture (Kafka)
- SLA monitoring using schedulers
- Retry & failure strategies
- Polyglot microservices (Java + Python)

---

##  Architecture Overview

The system is divided into independent microservices:

- 🔹 **UserService** (Spring Boot)
- 🔹 **OrderService** (Spring Boot)
- 🔹 **AgentService** (Spring Boot)
- 🔹 **EmailService** (Spring Boot)
- 🔹 **DocumentVerificationService** (Python + FastAPI)
- 🔹 **APIGateway**
- 🔹 **ServiceRegistry (Eureka)**

### Architecture Patterns Used:
- Service Registry Pattern (Eureka)
- API Gateway Pattern
- Event-Driven Communication (Kafka)
- Scheduled SLA Monitoring
- Retry & Failure Handling
- Polyglot Microservices Architecture

---

##  Order Processing Flow

1. User places order
2. Order Service creates order
3. Kafka event published
4. Agent Service listens & assigns agent
5. SLA Monitor checks periodically
6. If SLA breached:
   - Retry
   - Else mark as FAILED
7. Email notification triggered

---

##  SLA & Retry Mechanism

- Background scheduler using `@Scheduled`
- Checks for SLA breaches at fixed intervals
- After threshold → Order marked FAILED
- Clean separation between scheduling & business logic

---

##  Document Verification Service (AI Integration)

The system includes a dedicated Python microservice for document verification.

### Tech Used:
- **FastAPI**
- **PyTesseract**
- **OCR-based text extraction**

### Flow:
1. User uploads document
2. Document sent to Python service
3. PyTesseract extracts text
4. Extracted data validated
5. Response returned to main system

This demonstrates cross-language microservice communication between:
- Java (Spring Boot)
- Python (FastAPI)

---

##  Inter-Service Communication

- **Synchronous:** WebClient (Spring)
- **Asynchronous:** Apache Kafka
- Event-driven agent assignment
- Python service integration via REST

---

##  Security Status

 JWT currently implemented in monolithic version.

 Planned for microservices:
- JWT at API Gateway level
- Role-based authorization
- Circuit Breaker (Resilience4j)
- Centralized security management

---

##  Tech Stack

### Backend (Java Services)
- Java
- Spring Boot
- Spring Cloud
- Eureka
- Spring Cloud Gateway
- Kafka
- MySQL
- Spring Scheduler

### AI / Document Service
- Python
- FastAPI
- PyTesseract (OCR)
- REST integration

### Tools
- Maven
- Git & GitHub
- Postman

---

##  Project Structure

DELHIVERY APPLICATION/
│
├── Service-Registry-Server
├── Api-Gateway
├── OrderService
├── AgentService
├── UserService
├── EmailService
├── DocumentVErification (Python - FastAPI)
└── README.md

Note : This Map is created by ChatGPT

---

##  Engineering Highlights

✔ Microservices architecture  
✔ Kafka-based async processing  
✔ SLA-driven retry system  
✔ Failure handling strategy  
✔ Cross-language microservices  
✔ OCR-based document verification  
✔ Scalable and production-oriented design  

---

##  Future Roadmap

- JWT at Gateway level
- Circuit Breaker integration
- Dockerization
- CI/CD pipeline
- Redis caching
- Kubernetes deployment
- Payment integration
- AI-based advanced document validation

---

##  Author

**Sameer Sunilrao Bhoyar**  
Backend Engineer | Microservices | Kafka | OCR Integration | Aspiring ML Engineer

---

##  Project Purpose

This project demonstrates:

- Real-world backend system design
- Distributed microservices architecture
- Event-driven systems
- Failure & retry handling
- AI integration in logistics systems