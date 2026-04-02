# 🚀 Actuator and Centralized Configuration - Spring Boot Microservices Project

> 🚀 A production-ready microservices setup demonstrating centralized configuration and monitoring using Spring Boot.

---

## 📖 Introduction

This project demonstrates the implementation of **Spring Boot Actuator** and **Centralized Configuration** using **Spring Cloud Config Server** in a microservices architecture.

In a distributed system, managing configurations and monitoring services becomes challenging. This project solves that by:

* Centralizing all configurations in a Config Server
* Monitoring application health using Spring Boot Actuator
* Managing multiple microservices efficiently

---

## 🧠 Concepts Used

### 🔹 Centralized Configuration

Instead of storing configuration in each microservice, we store all configurations in a central repository (GitHub). The Config Server provides these configurations to all services.

### 🔹 Spring Boot Actuator

Actuator provides production-ready features like:

* Health check (`/actuator/health`)
* Metrics (`/actuator/metrics`)
* Environment info (`/actuator/env`)
* Application monitoring

This helps developers monitor and manage applications easily.

---

## 💡 Example Flow

1. Config Server fetches configuration from GitHub repository
2. Microservices (User Service, Order Service) connect to Config Server
3. They load configuration dynamically at runtime
4. Actuator endpoints are exposed for monitoring

Example:

* user-service gets config from: `user-service.properties`
* order-service gets config from: `order-service.properties`

---

## 🌍 Real-Life Analogy

Think of a company with multiple branches:

* Each branch = Microservice
* Head Office = Config Server
* Notice Board = GitHub Config Repository

Instead of each branch managing its own rules, all rules are controlled by the head office and distributed to everyone.

Actuator is like a monitoring system that tells:

* Is the branch running?
* Any issues?
* Performance stats?

---

## 📂 Project Structure

```
Actuator-and-Central-Config/
│
├── config-server/
│   └── (Spring Cloud Config Server)
│
├── user-service/
│   └── (Microservice with Actuator)
│
├── order-service/
│   └── (Microservice with Actuator)
│
├── config-repo/ (GitHub repo)
│   ├── application.properties
│   ├── user-service.properties
│   ├── order-service.properties
│
└── README.md
```

---

## ⚙️ How to Run the Project

### Step 1: Start Config Server

Run config-server on port `8888`

### Step 2: Verify Config Server

Open in browser:
http://localhost:8888/user-service/default

### Step 3: Run Microservices

* Start user-service
* Start order-service

### Step 4: Access Actuator Endpoints

* http://localhost:8081/actuator/health
* http://localhost:8082/actuator/health

---

## 🚀 Advantages

* Centralized configuration management
* Easy to update configurations without restarting services
* Improved monitoring using Actuator
* Better scalability in microservices architecture
* Reduced duplication of configuration files

---

## 🛠️ Applications

* Large-scale microservices systems
* Cloud-native applications
* Enterprise-level applications
* DevOps monitoring systems
* Distributed systems requiring centralized control

---

## 🧰 Technologies Used

* Java
* Spring Boot
* Spring Cloud Config Server
* Spring Boot Actuator
* Maven
* GitHub

---

## 🧑‍💻 Author

**Vishal Gavali - **
Computer Engineering Student

---
