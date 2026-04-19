# Microservices Platform

A Maven multi-module project with the following services:

- **common** — shared library (`libs/common`)
- **order-service** (`services/order-service`)
- **inventory-service** (`services/inventory-service`)
- **notification-service** (`services/notification-service`)

## Prerequisites

- Java 17
- Maven (or use the Maven Wrapper if installed)

## Build

Build all modules from the project root:

```bash
mvn clean install
```

## Running Services

Run individual services from the project root using the `-pl` flag:

```bash
mvn spring-boot:run -pl services/order-service
mvn spring-boot:run -pl services/inventory-service
mvn spring-boot:run -pl services/notification-service
```

## Installing the Maven Wrapper (Optional)

To add the Maven Wrapper so all contributors use a consistent Maven version:

```bash
mvn wrapper:wrapper
```

Then use `./mvnw` (Linux/Mac) or `mvnw.cmd` (Windows) in place of `mvn`.
