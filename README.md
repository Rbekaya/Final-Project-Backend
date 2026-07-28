# Cube Store - Backend

Backend application for an online Rubik's Cube store.

The project provides REST APIs for managing users, products, favorites, shopping cart and orders.

The backend is built with Spring Boot and follows a layered architecture:

```
Controller → Service → Repository → Database
```

The backend communicates with a React frontend through REST API requests.

---

# Features

- User registration and login
- JWT authentication and authorization
- User management
- Product management
- Search products by name
- Add/remove products from favorites
- Shopping cart management
- Create pending orders
- Update cart item quantities
- Close orders
- Order history
- Stock availability validation
- Automatic order total price calculation

---

# Technologies

## Backend

- Java 17
- Spring Boot
- Spring Web
- Spring Security
- JWT Authentication
- Spring JDBC
- Spring Data JPA
- H2 Database
- Gradle

## Tools

- IntelliJ IDEA
- Postman
- Git & GitHub

---

# Project Architecture

The project follows a layered architecture:

```
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

---

## Controller Layer

Responsible for handling HTTP requests and returning responses.

Controllers:

- UserController
- ItemController
- OrderController
- OrderItemController
- FavoritesController

---

## Service Layer

Contains business logic, validation and communication between controllers and repositories.

Responsibilities:

- User validation
- Order management
- Stock validation
- Business rules implementation
- Data processing

---

## Repository Layer

Responsible for database operations.

The project uses:

- JdbcTemplate
- Spring Data JPA

for communication with the database.

---

# Database

The project uses H2 database with MySQL compatibility mode.

Database configuration:

```
jdbc:h2:mem:testdb;MODE=MySQL
```

H2 Console:

```
http://localhost:8079/h2-console
```

---

# Database Tables

## users

Stores registered users.

Fields:

- user_id
- first_name
- last_name
- user_name
- password
- email
- phone
- address

---

## item

Stores available products.

Fields:

- item_id
- item_name
- photo_path
- price
- stock_available

---

## orders

Stores user orders.

Fields:

- order_id
- user_name
- order_date
- shipping_address
- total_price
- order_status

---

## ordered_items

Stores products inside orders.

Fields:

- order_id
- item_id
- quantity

---

## favorites

Stores user favorite products.

Fields:

- user_name
- item_id

---

# API Endpoints

## User

```
POST   /api/user/public/register

POST   /api/user/public/login

GET    /api/user/validate
```

---

## Items

```
GET    /api/item/public/all
```

---

## Favorites

```
GET    /api/favorites/private/all

POST   /api/favorites/private/add

DELETE /api/favorites/private/remove
```

---

## Orders

```
GET    /api/order/private/allOrders

GET    /api/order/private/pending

POST   /api/order/private/create

PUT    /api/order/private/close
```

---

## Cart / Order Items

```
POST   /api/cart/add

PUT    /api/cart/updateQuantity

DELETE /api/cart/remove
```

---

# Authentication

The project uses JWT authentication.

Authentication flow:

1. User sends login credentials.
2. Server validates user information.
3. Server generates JWT token.
4. Token is returned to the frontend.
5. Frontend sends the token with protected requests.
6. Spring Security validates the token using a custom JWT filter.

Protected endpoints require a valid JWT token.

---

# Running the Project

## Clone repository

```bash
git clone https://github.com/Rbekaya/Final-Project-Backend.git
```

## Navigate to project folder

```bash
cd Final-Project-Backend
```

## Run application

Using Gradle:

```bash
./gradlew bootRun
```

or on Windows:

```bash
gradlew bootRun
```

The server will run on:

```
http://localhost:8079
```

---

# Frontend Repository

Frontend application:

```
https://github.com/Rbekaya/Final-Project-Frontend.git
```

---

# Author

Rachel Bekaya

Full Stack Developer

Technologies:

Java | Spring Boot | REST API | JWT | MySQL | React