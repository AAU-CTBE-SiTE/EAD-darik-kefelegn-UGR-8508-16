# EAD Microservices Lab (`lab-10`)

A multi-module Maven microservices project built with Java, Spring Boot, and Spring Cloud, featuring a Git-backed Config Server (`config-repo`), Eureka service discovery, a reactive API Gateway, MySQL persistence with CSV data seeding (`orders_dataset.csv`), and AI-powered question answering over order data using Spring AI and Ollama (`llama3.2`).

## Architecture Overview

```text
Client (Browser / Postman / PowerShell)
        │
        ▼
API Gateway (:8080)  ──►  Config Server (:8888)  ◄──  Git Config Repo (config-repo)
        │
        ├──► Eureka Service Registry (:8761)
        │
        ├──► ORDER-SERVICE (:8081)  ──►  MySQL (ead_ai_lab / customer_orders)
        │
        └──► AI-SERVICE (:8082)     ──►  Ollama (llama3.2)
```
## Modules

Managed from the root multi-module `pom.xml`:

| Module | Default Port | Role |
| --- | --- | --- |
| `config-server` | `8888` | Serves externalized YAML configuration from `config-repo`. |
| `eureka-server` | `8761` | Service registry where microservices register and discover one another. |
| `order-service` | `8081` | Manages customer orders backed by MySQL (`customer_orders`) and seeded from `orders_dataset.csv`. |
| `ai-service` | `8082` | Answers natural-language questions about order data using Spring AI and Ollama (`llama3.2`). |
| `api-gateway` | `8080` | Single entry point routing `/orders/**` to `lb://ORDER-SERVICE` and `/ai/**` to `lb://AI-SERVICE`. |

## Tech Stack

* **Language & Build:** Java (17 / 21), Maven (multi-module root `pom.xml`)
* **Frameworks:** Spring Boot, Spring Cloud (Config Server, Eureka, Gateway, LoadBalancer), Spring AI
* **Database & Seed Data:** MySQL (`ead_ai_lab`), Spring Data JPA, `orders_dataset.csv`
* **Local LLM:** Ollama (`llama3.2` / `llama3.2:1b`)

## Prerequisites

1. **Java (17 or 21) & Maven:** Installed and configured in IntelliJ IDEA.
2. **MySQL Server:** Running with the target database created (`ead_ai_lab`).
3. **Ollama & Model:** Running with a Llama 3.2 model pulled:
   ```bash
   ollama pull llama3.2
   ollama list
   ```
4. **Config Repository (`config-repo`):** Initialized as a Git repository (e.g., `C:\ead-lab\config-repo`) with committed YAML files (`application.yml`, `order-service.yml`, `ai-service.yml`, `api-gateway.yml`). Keep credentials and secrets in externalized configuration rather than committing secrets into source code.

### Gateway Route Configuration (`api-gateway.yml`)

In `api-gateway.yml`, define routes under `spring.cloud.gateway.routes`:

```yaml
server:
  port: 8080

spring:
  cloud:
    gateway:
      routes:
        - id: order-service
          uri: lb://ORDER-SERVICE
          predicates:
            - Path=/orders/**
        - id: ai-service
          uri: lb://AI-SERVICE
          predicates:
            - Path=/ai/**

eureka:
  instance:
    prefer-ip-address: false
    hostname: localhost
```

Whenever `api-gateway.yml` is updated, commit the change inside `config-repo` and restart `ConfigServerApplication` / `ApiGatewayApplication` so the new configuration is picked up.

## Running the Services

Start each application in order, waiting roughly 10–15 seconds between startups:

1. **`ConfigServerApplication`** (`:8888`)
2. **`EurekaServerApplication`** (`:8761`)
3. **`OrderServiceApplication`** (`:8081`) — creates/updates `customer_orders` and loads `orders_dataset.csv`
4. **`AiServiceApplication`** (`:8082`)
5. **`ApiGatewayApplication`** (`:8080`)

Open `http://localhost:8761` in a browser to verify that `API-GATEWAY`, `ORDER-SERVICE`, and `AI-SERVICE` are registered and `UP`.

## Testing Through the API Gateway (`:8080`)

Send requests through the API Gateway on port `8080` rather than calling service ports `8081` or `8082` directly:

* **All orders:**
  ```http
  GET http://localhost:8080/orders
  ```
* **Orders for customer `101`:**
  ```http
  GET http://localhost:8080/orders/customer/101
  ```
* **Ask AI via `GET`:**
  ```http
  GET http://localhost:8080/ai/ask?question=How many orders does customer 101 order?
  ```
* **Ask AI via `POST`:**
  ```http
  POST http://localhost:8080/ai/ask
  Content-Type: application/json

  {
    "question": "Who orders what?"
  }
  ```

