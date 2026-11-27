# Splitwise Backend API

A backend REST API for an expense-sharing application inspired by Splitwise. The application allows users to create groups, manage group members, record shared expenses, calculate balances, and settle outstanding amounts.

The project is built with **Java and Spring Boot**, following a layered backend architecture with RESTful APIs, Spring Data JPA, Hibernate, and MySQL.

---

## 🚀 Features

* User management
* Create and manage expense groups
* Add and remove group members
* Record group expenses
* Support multiple participants in an expense
* Expense splitting
* Balance calculation
* Settlement management
* Request validation
* Global exception handling
* DTO-based API communication
* JPA/Hibernate entity relationships
* UUID-based entity identification

> **Note:** Features will be added incrementally as the project is developed.

---

## 🛠️ Tech Stack

| Technology         | Purpose                       |
| ------------------ | ----------------------------- |
| Java               | Backend programming           |
| Spring Boot        | Application framework         |
| Spring Web         | REST API development          |
| Spring Data JPA    | Data access layer             |
| Hibernate          | ORM                           |
| MySQL              | Relational database           |
| Maven              | Dependency management & build |
| Lombok             | Boilerplate code reduction    |
| Jakarta Validation | Request validation            |

---

## 🏗️ Architecture

The project follows a layered architecture:

```text
Client
  │
  ▼
Controller
  │
  ▼
Service
  │
  ▼
Repository
  │
  ▼
MySQL Database
```

### Layers

**Controller**

* Exposes REST endpoints
* Handles HTTP requests and responses
* Performs request-level validation

**Service**

* Contains business logic
* Handles expense calculations
* Manages group and user operations

**Repository**

* Provides database access through Spring Data JPA

**Entity**

* Represents database tables and relationships

**DTO**

* Defines request and response structures
* Prevents direct exposure of persistence entities through APIs

---

## 📂 Project Structure

```text
src
└── main
    └── java
        └── com.splitwise.splitwise
            ├── controllers
            ├── services
            ├── repositories
            ├── entities
            ├── dtos
            ├── exceptions
            └── SplitwiseApplication.java
```

> Package names may change as the project evolves.

---

## 🗄️ Database Design

The application uses **MySQL** as its relational database.

The core domain currently revolves around:

```text
User
  │
  │ Many-to-Many
  ▼
ExpenseGroup
  │
  │
  ▼
Expense
  │
  │
  ▼
Expense Participants / Splits
```

The database design will evolve as additional expense-splitting and settlement requirements are implemented.

---

## 🔗 API Endpoints

### User APIs

| Method | Endpoint          | Description    |
| ------ | ----------------- | -------------- |
| POST   | `/api/users`      | Create a user  |
| GET    | `/api/users/{id}` | Get user by ID |
| GET    | `/api/users`      | Get all users  |

### Group APIs

| Method | Endpoint                            | Description            |
| ------ | ----------------------------------- | ---------------------- |
| POST   | `/api/groups`                       | Create a group         |
| GET    | `/api/groups/{id}`                  | Get group details      |
| POST   | `/api/groups/{id}/members`          | Add members to a group |
| DELETE | `/api/groups/{id}/members/{userId}` | Remove a member        |

### Expense APIs

| Method | Endpoint                         | Description         |
| ------ | -------------------------------- | ------------------- |
| POST   | `/api/groups/{groupId}/expenses` | Add an expense      |
| GET    | `/api/groups/{groupId}/expenses` | Get group expenses  |
| GET    | `/api/expenses/{id}`             | Get expense details |

> Endpoint names are placeholders and will be updated according to the final API design.

---

## 💰 Expense Splitting

The application is designed to support different ways of splitting an expense.

### Equal Split

Example:

```text
Total Expense = ₹900

User A → ₹300
User B → ₹300
User C → ₹300
```

### Exact Amount Split

```text
Total Expense = ₹1000

User A → ₹500
User B → ₹300
User C → ₹200
```

### Percentage Split

```text
Total Expense = ₹1000

User A → 50%
User B → 30%
User C → 20%
```

The backend will validate that the split values correctly correspond to the total expense.

---

## ⚖️ Balance Calculation

The system calculates the net balance between group members based on their expenses and contributions.

For example:

```text
Expense = ₹900

Paid by: User A

Participants:
User A → ₹300
User B → ₹300
User C → ₹300
```

The resulting balances are:

```text
User A → +₹600
User B → -₹300
User C → -₹300
```

This allows the application to determine who owes money and who should receive money.

---

## 🧪 Testing

API endpoints can be tested using tools such as:

* Postman
* IntelliJ HTTP Client
* cURL

Example:

```http
POST /api/users
Content-Type: application/json
```

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

---

## ⚙️ Getting Started

### Prerequisites

Make sure you have installed:

* Java 21+
* Maven
* MySQL
* Git

Verify Java:

```bash
java -version
```

Verify Maven:

```bash
mvn -version
```

---

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/splitwise-backend-api.git
```

Navigate to the project:

```bash
cd splitwise-backend-api
```

---

### 2. Configure MySQL

Create a database:

```sql
CREATE DATABASE splitwise;
```

Update the database configuration in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/splitwise
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Do not commit your actual database password to GitHub.**

For production, environment variables or a secrets-management solution should be used.

---

### 3. Build the project

```bash
mvn clean install
```

---

### 4. Run the application

```bash
mvn spring-boot:run
```

The API will start on:

```text
http://localhost:8080
```

---

## 📌 Project Goals

This project is being developed to demonstrate practical backend development concepts including:

* REST API design
* Spring Boot
* Dependency Injection
* Layered architecture
* JPA/Hibernate
* Relational database modeling
* Entity relationships
* DTO design
* Validation
* Exception handling
* Business logic implementation
* Transaction management
* Clean and maintainable backend code

---

## 🔮 Future Improvements

Possible future enhancements include:

* JWT-based authentication
* Role-based authorization
* Expense history
* Advanced debt simplification
* Notifications
* Pagination and sorting
* API documentation using Swagger/OpenAPI
* Unit and integration testing
* Docker containerization
* Redis caching
* CI/CD pipeline

---

