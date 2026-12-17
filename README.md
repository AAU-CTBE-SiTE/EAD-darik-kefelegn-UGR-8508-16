# Lab 11: OrderTrackerApi & ServiceMonitorServer

A dual-microservice Spring Boot (`3.4.3`) application combining a MongoDB-backed REST API (`OrderTrackerApi`) with a Spring Boot Admin monitoring dashboard (`ServiceMonitorServer`).

## Architecture & Services

| Service | Port | Role | Key Stack |
| :--- | :--- | :--- | :--- |
| **ServiceMonitorServer** | `8888` | Spring Boot Admin Server dashboard & health monitor | Spring Boot `3.4.3`, Spring Boot Admin Server `3.4.3`, Actuator, Spring Security |
| **OrderTrackerApi** | `8081` | Order management CRUD REST API & Admin Client | Spring Boot `3.4.3`, Spring Data MongoDB (`orderdb`), Actuator, Spring Boot Admin Client `3.4.3` |

## Prerequisites

- **Java:** JDK 17+ (compatible with Maven)
- **Maven:** Maven 3.8+ (or IDE Maven wrapper)
- **MongoDB:** Running locally on `localhost:27017` with database `orderdb`

## How to Run

Start **`ServiceMonitorServer`** first so the admin server is listening when **`OrderTrackerApi`** registers on startup.

### 1. Start `ServiceMonitorServer` (Port `8888`)
1. Open `ServiceMonitorServer` in your IDE or terminal.
2. Run `ServiceMonitorServerApplication`.
3. Open `http://localhost:8888` in your browser (credentials: `root` / `root` if prompted).

### 2. Start `OrderTrackerApi` (Port `8081`)
1. Ensure MongoDB is running on `mongodb://localhost:27017/orderdb`.
2. Open `OrderTrackerApi` in your IDE or terminal.
3. Run `OrderTrackerApiApplication`.
4. Confirm `OrderTrackerApi` appears as **UP** in the Spring Boot Admin dashboard at `http://localhost:8888/applications`.

## Verification Endpoints

### Order CRUD (`http://localhost:8081`)
- **Create order (`POST`):** `/api/orders`
- **Get all orders (`GET`):** `/api/orders/allorders`
- **Get orders by customer (`GET`):** `/api/orders/customer/{customerId}`
- **Update order (`PUT`):** `/api/orders/{id}`
- **Delete order (`DELETE`):** `/api/orders/{id}`

### Actuator & Monitoring (`http://localhost:8081`)
- `/actuator`
- `/actuator/health`
- `/actuator/info`
- `/actuator/beans`
- `/actuator/metrics/jvm.memory.used`
