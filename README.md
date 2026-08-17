# FoodSafe – Food Safety & Supply Chain Management System

A backend REST API for restaurants, food manufacturers and food businesses to
manage products, suppliers, batches, inventory, expiry tracking, food-safety
inspections, temperature records and alerts — with a single dashboard summary
endpoint for at-a-glance operational health.

> **Scope of this version:** Backend only (Spring Boot + MySQL). No frontend,
> Docker, or AI/ML — those are noted under *Future Enhancements*.

---

## Problem Statement

Food businesses must keep perishable stock safe and traceable. In practice this
means answering questions like: *Which batches are about to expire? Which have
already expired? Are storage temperatures being logged? How did the last
hygiene inspection score? Which alerts are still unresolved?* Tracking this in
spreadsheets is error-prone and hard to audit, and a missed expiry or a broken
cold chain can cause spoilage, compliance failures, or a health risk.

## Project Objective

Provide a clean, well-structured backend that centralises food-safety and
supply-chain data and exposes it through a simple REST API, so any client
(web, mobile, or internal tool) can record and retrieve it reliably. The code
is intentionally kept beginner-friendly and layered so it is easy to read,
extend, and use as a learning/portfolio reference.

## Key Features

- **Product management** – full CRUD for catalogue items and minimum-stock levels.
- **Supplier management** – CRUD for suppliers and their certification status.
- **Batch tracking** – batches linked to a product and supplier, with
  manufacturing/expiry dates and storage temperature.
- **Expiry monitoring** – dedicated endpoint for batches expiring within 7 days,
  plus expired-batch counts.
- **Inventory management** – inventory records linked to product and batch.
- **Food-safety inspections** – hygiene/packaging/temperature sub-scores with an
  automatically calculated overall score.
- **Temperature logs** – temperature readings recorded against a batch.
- **Alerts** – typed and severity-graded alerts with a resolved/unresolved flag.
- **Dashboard summary** – one endpoint aggregating the key operational metrics.
- **Validation & error handling** – Jakarta Validation on inputs and a global
  exception handler returning consistent JSON error responses.

## Technology Stack

| Layer            | Technology                          |
|------------------|-------------------------------------|
| Language         | Java 17                             |
| Framework        | Spring Boot 3.2.x                   |
| Web              | Spring Web (REST)                   |
| Persistence      | Spring Data JPA (Hibernate)         |
| Database         | MySQL                               |
| Validation       | Jakarta Bean Validation             |
| Boilerplate      | Lombok                              |
| Build tool       | Maven                               |

## Project Architecture

A standard layered architecture:

```
Controller  ->  Service  ->  Repository  ->  Database
   (REST)      (business)     (Spring Data)     (MySQL)
```

- **controller/** – REST endpoints; request validation and HTTP status codes.
- **service/** – business logic (score calculation, expiry windows, wiring
  relationships from request DTOs).
- **repository/** – Spring Data JPA interfaces (incl. derived queries).
- **entity/** – JPA entities and enums (`Role`, `AlertType`, `AlertSeverity`).
- **dto/** – request/response objects where a raw entity is not appropriate
  (batch, inventory, temperature-log creation, and the dashboard summary).
- **exception/** – `ResourceNotFoundException`, a shared `ErrorResponse`, and a
  `@RestControllerAdvice` global handler.
- **config/** – CORS configuration for a future frontend.

**Design notes**
- `ManyToOne` relationships are used on the owning side (Batch → Product/Supplier,
  Inventory → Product/Batch, TemperatureLog → Batch) and kept unidirectional to
  avoid serialization cycles.
- Creation endpoints that need to link entities by id accept a **request DTO**
  (`BatchRequest`, `InventoryRequest`, `TemperatureLogRequest`); simple entities
  are validated directly.
- `overallScore`, `createdAt`, `resolved`, and the various timestamps are set by
  the service layer, not trusted from the client.

## Database Entities

| Entity                  | Key fields                                                                 | Relationships                         |
|-------------------------|---------------------------------------------------------------------------|---------------------------------------|
| `User`                  | name, email (unique), password, role                                      | –                                     |
| `Product`               | name, category, unit, minimumStock                                        | –                                     |
| `Supplier`              | name, contact, email, certificationStatus                                 | –                                     |
| `Batch`                 | batchNumber, quantity, manufacturingDate, expiryDate, storageTemperature  | ManyToOne Product, ManyToOne Supplier |
| `Inventory`             | quantity, lastUpdated                                                      | ManyToOne Product, ManyToOne Batch    |
| `FoodSafetyInspection`  | inspectionDate, inspectorName, hygiene/packaging/temperature/overallScore | –                                     |
| `TemperatureLog`        | recordedTemperature, recordedAt                                           | ManyToOne Batch                       |
| `Alert`                 | message, type, severity, createdAt, resolved                              | –                                     |

*Enums:* `Role` = ADMIN, MANAGER, STAFF · `AlertType` = EXPIRY, LOW_STOCK,
TEMPERATURE, INSPECTION, OTHER · `AlertSeverity` = LOW, MEDIUM, HIGH, CRITICAL.

> `User` has no endpoints in this version — it is included as the basis for
> authentication, which is listed under *Future Enhancements*.

## API Endpoints

Base URL: `http://localhost:8080`

### Products
| Method | Endpoint             | Description        |
|--------|----------------------|--------------------|
| GET    | `/api/products`      | List all products  |
| GET    | `/api/products/{id}` | Get product by id  |
| POST   | `/api/products`      | Create a product   |
| PUT    | `/api/products/{id}` | Update a product   |
| DELETE | `/api/products/{id}` | Delete a product   |

### Suppliers
| Method | Endpoint              | Description        |
|--------|-----------------------|--------------------|
| GET    | `/api/suppliers`      | List all suppliers |
| POST   | `/api/suppliers`      | Create a supplier  |
| PUT    | `/api/suppliers/{id}` | Update a supplier  |
| DELETE | `/api/suppliers/{id}` | Delete a supplier  |

### Batches
| Method | Endpoint                | Description                          |
|--------|-------------------------|--------------------------------------|
| GET    | `/api/batches`          | List all batches                     |
| GET    | `/api/batches/expiring` | Batches expiring within 7 days       |
| GET    | `/api/batches/{id}`     | Get batch by id                      |
| POST   | `/api/batches`          | Create a batch (`BatchRequest`)      |
| PUT    | `/api/batches/{id}`     | Update a batch (`BatchRequest`)      |
| DELETE | `/api/batches/{id}`     | Delete a batch                       |

### Inventory
| Method | Endpoint               | Description                            |
|--------|------------------------|----------------------------------------|
| GET    | `/api/inventory`       | List all inventory records             |
| POST   | `/api/inventory`       | Create a record (`InventoryRequest`)   |
| PUT    | `/api/inventory/{id}`  | Update a record (`InventoryRequest`)   |
| DELETE | `/api/inventory/{id}`  | Delete a record                        |

### Food Safety
| Method | Endpoint                  | Description                                   |
|--------|---------------------------|-----------------------------------------------|
| GET    | `/api/inspections`        | List all inspections                          |
| POST   | `/api/inspections`        | Create an inspection (overall score computed) |
| GET    | `/api/temperature-logs`   | List all temperature logs                     |
| POST   | `/api/temperature-logs`   | Create a log (`TemperatureLogRequest`)        |

### Alerts
| Method | Endpoint       | Description       |
|--------|----------------|-------------------|
| GET    | `/api/alerts`  | List all alerts   |
| POST   | `/api/alerts`  | Create an alert   |

### Dashboard
| Method | Endpoint                 | Description                        |
|--------|--------------------------|------------------------------------|
| GET    | `/api/dashboard/summary` | Aggregated operational metrics     |

The dashboard returns: total products, total suppliers, total inventory records,
batches expiring within 7 days, expired batches, unresolved alerts, and the
average food-safety score.

### Example requests

Create a product:
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Whole Milk","category":"Dairy","unit":"litre","minimumStock":20}'
```

Create a batch (references an existing product and supplier by id):
```bash
curl -X POST http://localhost:8080/api/batches \
  -H "Content-Type: application/json" \
  -d '{"batchNumber":"B-1001","quantity":100,"manufacturingDate":"2026-08-01","expiryDate":"2026-08-20","storageTemperature":4.0,"productId":1,"supplierId":1}'
```

## Setup Instructions

**Prerequisites**
- JDK 17+
- Maven 3.9+ (or an IDE such as IntelliJ IDEA that bundles Maven)
- MySQL 8.x running locally

**1. Configure the database credentials via environment variables**

No password is hard-coded. The app reads `DB_USERNAME` and `DB_PASSWORD`
(defaults: `root` / empty). Set them before running.

macOS / Linux:
```bash
export DB_USERNAME=root
export DB_PASSWORD=your_mysql_password
```

Windows (PowerShell):
```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

The datasource URL uses `createDatabaseIfNotExist=true`, so the `foodsafe_db`
schema is created automatically. Hibernate (`ddl-auto=update`) creates and
updates the tables on startup. `schema.sql` is included only as an optional
reference DDL and is not executed automatically for MySQL.

## How to Run the Application

Using Maven:
```bash
mvn spring-boot:run
```

Or build a runnable JAR and run it:
```bash
mvn clean package
java -jar target/foodsafe-management-system-0.0.1-SNAPSHOT.jar
```

Or open the project in IntelliJ IDEA and run `FoodSafeApplication`.

The API starts on `http://localhost:8080`.

## Future Enhancements

- Authentication & authorization (Spring Security + JWT) using the `User` entity.
- Automated tests (JUnit 5 + Spring Boot Test / Testcontainers).
- Auto-generating alerts (e.g. on low stock, near-expiry, or out-of-range temperature).
- Pagination, filtering and sorting on list endpoints.
- API documentation via springdoc-openapi (Swagger UI).
- A React/Angular frontend and Dockerised deployment.

---

### Notes before running
- This version ships **without automated tests**; `mvn test` will simply pass
  with nothing to run.
- Enum request values are case-sensitive and must match exactly (e.g.
  `"severity": "HIGH"`, `"type": "EXPIRY"`).
