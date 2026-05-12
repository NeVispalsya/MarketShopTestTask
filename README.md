# Market Shop Test Task

A console-based store management application built with Java, Spring Boot, Spring Data JPA, and MySQL.

This project was created as a backend test task and demonstrates:
- layered architecture;
- CRUD operations;
- database interaction with JPA/Hibernate;
- entity relationships;
- unit testing with Mockito and JUnit 5;
- command-line interaction.

---

# Technologies

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Lombok
- JUnit 5
- Mockito
- Maven

---

# Project Structure

```text
src
 ├── entity
 │    ├── Product
 │    ├── Order
 │    └── OrderItem
 │
 ├── repository
 │    ├── ProductRepository
 │    ├── OrderRepository
 │    └── OrderItemsRepository
 │
 ├── service
 │    ├── ProductService
 │    ├── OrderService
 │    ├── OrderItemService
 │    └── MainService
 │
 └── MarketShopTestTaskApplication
```

---

# Features

## Product Management
- Create new products
- View all products
- Delete products (admin password protected)

## Order Management
- Create orders
- Add products to orders
- Update order items
- View all orders

## Statistics
- Show the most popular products using SQL aggregation query

---

# Database Structure

## Product

| Field | Type |
|---|---|
| id | Long |
| name | String |
| price | double |
| status | enum |

---

## Order

| Field | Type |
|---|---|
| id | Long |
| userName | String |
| status | enum |

---

## OrderItem

| Field | Type |
|---|---|
| id | Long |
| order | ManyToOne |
| product | ManyToOne |
| quantity | int |

---

# Application Menu

```text
1 Add a new product to the market
2 Add a product to your order
3 Update your order
4 Show all products
5 View the most popular products
6 Delete product
7 Exit
```

---

# local.properties

Create a `local.properties` file in the project root:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/marketshop
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

myapp.security.admin-password=admin123
```

---

# application.properties

```properties
spring.application.name=MarketShopTestTask
spring.config.import=optional:local.properties
```

---

# How To Run

## Clone repository

```bash
git clone <your-repository-url>
```

---

## Build project

```bash
mvn clean install
```

---

## Run application

```bash
mvn spring-boot:run
```

or run:

```text
MarketShopTestTaskApplication.java
```

from your IDE.

---

# Unit Tests

The project contains unit tests for:
- ProductService
- OrderService
- OrderItemService

Testing stack:
- JUnit 5
- Mockito

Run tests with:

```bash
mvn test
```

---

# Example Console Flow

```text
Choose what number action you want to do?

1 Add a new product to the market
2 Add a product to your order
3 Update your order
4 Show all products
5 View the most popular products
6 Delete product
7 Exit
```

---

# SQL Aggregation Example

The application uses JPQL aggregation to calculate the most popular products:

```java
@Query("""
SELECT oi.product, SUM(oi.quantity)
FROM OrderItem oi
GROUP BY oi.product
ORDER BY SUM(oi.quantity) DESC
""")
```

---

# Author

Developed by Nikita as a Java Backend Test Task project.