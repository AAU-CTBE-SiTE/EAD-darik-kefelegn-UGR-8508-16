# Spring Boot Microservices: Customer Service & Order Service

Two independent Spring Boot 3.4.3 microservices (`customer_service` and `order_service`) communicating over REST with separate persistence stores (`MySQL` + `Spring Data JPA` and `MongoDB`)[cite: 1, 3].

## Architecture Overview

* **Service:** `customer_service`
  * **Port:** `8080`
  * **Database:** MySQL (`customer_db`) with Spring Data JPA / Hibernate
  * **Main Class:** `com.site.customer_service.CustomerServiceApplication`
  * **Inter-Service Communication:** Calls `order_service` via `RestClient` (`RestClientConfig`)
* **Service:** `order_service`
  * **Port:** `9090`
  * **Database:** MongoDB (`orders` collection) with Spring Data MongoDB
  * **Main Class:** `com.site.order_service.OrderServiceApplication`[cite: 1, 3, 7, 9]

## Project Structure

```text
spring-ioc-new/
├── customer_service/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/site/customer_service/
│       │   ├── CustomerServiceApplication.java
│       │   ├── config/
│       │   ├── controller/
│       │   ├── entity/
│       │   ├── repo/
│       │   └── service/
│       └── resources/
│           └── application.properties
└── order_service/
    ├── pom.xml
    └── src/main/
        ├── java/com/site/order_service/
        │   ├── OrderServiceApplication.java
        │   ├── controller/
        │   ├── entity/
        │   ├── repo/
        │   └── service/
        └── resources/
            └── application.properties
```[cite: 1, 3, 7, 9]

## Prerequisites

* **Java:** JDK 21 (`ms-21.0.12.1`)
* **Build Tool:** Maven (via IntelliJ IDEA or Maven wrapper)
* **Databases:** MySQL Server (running locally) and MongoDB (running locally)
* **API Client:** Postman (Desktop Agent or Desktop App for local `localhost` requests)[cite: 2, 3, 7, 10]

## Configuration

### `customer_service/src/main/resources/application.properties`

```properties
spring.application.name=customer_service
server.port=8080
spring.datasource.url=jdbc:mysql://localhost:3306/customer_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```[cite: 3]

### `order_service/src/main/resources/application.properties`

```properties
spring.application.name=order_service
server.port=9090
spring.data.mongodb.uri=mongodb://localhost:27017/order_db
```[cite: 1, 7]

## Running the Services

1. Ensure MySQL and MongoDB are running locally[cite: 1].
2. In IntelliJ IDEA, ensure **Enable annotation processing** is checked under **Settings > Build, Execution, Deployment > Compiler > Annotation Processors** and reload Maven projects if needed[cite: 1, 3].
3. Start **`order_service`** first by running `OrderServiceApplication.java` (listens on port `9090`)[cite: 1, 7].
4. Start **`customer_service`** second by running `CustomerServiceApplication.java` (listens on port `8080`)[cite: 3, 9].

## Testing with Postman

Make sure Postman uses the **Desktop Agent** (or Postman Desktop) so requests to `localhost` are not blocked[cite: 7, 10].

* **Create an order (`order_service`):**
  * `POST http://localhost:9090/api/orders`
  * Body (`raw` / `JSON`):
    ```json
    {
      "customerId": 1,
      "product": "Laptop",
      "amount": 1200.0
    }
    ```
* **Create a customer (`customer_service`):**
  * `POST http://localhost:8080/api/customers`
  * Body (`raw` / `JSON`):
    ```json
    {
      "name": "Alex",
      "email": "alex@example.com"
    }
    ```
* **Verify cross-service communication (`customer_service` -> `order_service`):**
  * `GET http://localhost:8080/api/customers/1/orders` (or your configured customer orders endpoint)[cite: 7, 8, 10]

## Git Workflow

```bash
git checkout -b lab-9
git add customer_service order_service README.md
git commit -m "microservice final"
git push -u origin lab-9
