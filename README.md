# 🏆 Customer Rewards API – Spring Boot Project

## 📖 Overview

Customer Rewards API is a RESTful backend application built using Spring Boot that calculates reward points for customers based on their purchase transactions.

The reward rules are:

* 2 points for every dollar spent above $100
* 1 point for every dollar spent between $50 and $100
* No points for purchases below $50

The API calculates:

* Monthly reward points
* Total reward points within a given date range
* Proper error responses for invalid inputs

---

## 🛠 Technology Stack

* Java 17
* Spring Boot
* Spring Data JPA
* H2 In-Memory Database
* Maven
* REST API (JSON-based communication)

---

## 🚀 Spring Boot Features & Concepts Used

### 🔹 1. Spring Boot Core

* `@SpringBootApplication`
* Auto-configuration
* Embedded Tomcat server
* Convention over configuration
* Zero XML configuration

---

### 🔹 2. Spring Data JPA

* `@Entity`, `@Table`
* `@Id`, `@GeneratedValue`
* `JpaRepository`
* Derived query methods
* Automatic SQL generation

Example:

```java
findByCustomerIdAndTransactionDateBetween(...)
```

---

### 🔹 3. REST API Development

* `@RestController`
* `@RequestMapping`
* `@GetMapping`
* `@PathVariable`
* `@RequestParam`
* `@DateTimeFormat`

Endpoint:

```
GET /rewards/{customerId}?startDate=yyyy-MM-dd&endDate=yyyy-MM-dd
```

---

### 🔹 4. Exception Handling

* Custom Exceptions:

  * `CustomerNotFoundException`
  * `InvalidDateRangeException`
* `@RestControllerAdvice`
* Centralized error handling
* Custom `ErrorResponse` model
* Proper HTTP status codes (400, 404)

---

### 🔹 5. Layered Architecture

This project follows clean layered architecture:

```
Controller → Service → Repository → Database
```

| Layer      | Responsibility                      |
| ---------- | ----------------------------------- |
| Controller | Handles HTTP requests & responses   |
| Service    | Business logic (Reward calculation) |
| Repository | Database interaction                |
| Entity     | Database mapping                    |
| DTO        | Structured API response             |
| Exception  | Global error management             |

---

### 🔹 6. Java Concepts Applied

* Java Streams API
* `Collectors.groupingBy()`
* BigDecimal for financial precision
* Java Time API (`LocalDate`, `Month`)
* Functional programming style aggregation

---

## 🧮 Reward Calculation Example

If a purchase amount is **$120**:

* (120 − 100) × 2 = 40
* (100 − 50) × 1 = 50
* Total = 90 Points

---

## 🗄 Database

This project uses:

H2 In-Memory Database (for lightweight testing & development)

Configuration:

```
spring.datasource.url=jdbc:h2:mem:rewardsdb
spring.h2.console.enabled=true
```

H2 Console URL:

```
http://localhost:8080/h2-console
```

---

## ▶️ How to Run the Application

### 1️⃣ Clone Repository

```
git clone https://github.com/Rahulchoudhary2021/customer-rewards-springboot.git
```

### 2️⃣ Navigate to Project

```
cd customer-rewards-springboot
```

### 3️⃣ Run Application

```
mvn spring-boot:run
```

Application will start on:

```
http://localhost:8080
```

---

## 🧪 Sample API Request

```
GET http://localhost:8080/rewards/C1?startDate=2025-01-01&endDate=2025-03-31
```

---

## 📦 Sample JSON Response

```json
{
    "customerId": "C1",
    "monthlyRewards": {
        "MARCH": 250,
        "JANUARY": 90,
        "FEBRUARY": 25
    },
    "totalRewards": 365
}
```

---

## 🎯 Key Highlights

✔ Clean & Maintainable Code
✔ SOLID Design Principles
✔ Production-style Layered Architecture
✔ Proper Exception Handling
✔ Financial calculation using BigDecimal
✔ RESTful API Design
✔ Ready for extension (Swagger, MySQL, Docker)

---

## 📌 Future Enhancements

* Add Swagger API documentation
* Add Unit & Integration Tests (JUnit + Mockito)
* Add MySQL/PostgreSQL support
* Add Docker support
* Add Caching (Redis)

---

## 👨‍💻 Author

Rahul
Java Backend Developer
Tech Stack: Java | Spring Boot | JPA | REST APIs

GitHub: https://github.com/Rahulchoudhary2021
