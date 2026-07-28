# Cube Store - Backend

Backend application for an online Rubik's Cube store.

The project provides REST APIs for managing users, products, favorites, shopping cart and orders.

The backend is built with Spring Boot and follows a layered architecture:

Controller → Service → Repository → Database

The backend communicates with a React frontend through REST API requests.

---

## Features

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

## Technologies

### Backend

- Java 17
- Spring Boot
- Spring Web
- Spring Security
- JWT Authentication
- Spring JDBC
- Spring Data JPA
- H2 Database
- Gradle

### Tools

- IntelliJ IDEA
- Postman
- Git & GitHub

---

## Project Architecture

The project follows a layered architecture:

### Controller Layer

Responsible for handling HTTP requests and returning responses.

Controllers:

- UserController
- ItemController
- OrderController
- OrderItemController
- FavoritesController


### Service Layer

Contains business logic, validation and communication between controllers and repositories.


### Repository Layer

Responsible for database operations using JdbcTemplate.

---

# Database

The project uses H2 database with MySQL compatibility mode.

Database configuration:

H2 Console:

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


## item

Stores available products.

Fields:

- item_id
- item_name
- photo_path
- price
- stock_available


## orders

Stores user orders.

Fields:

- order_id
- user_name
- order_date
- shipping_address
- total_price
- order_status


## ordered_items

Stores products inside orders.

Fields:

- order_id
- item_id
- quantity


## favorites

Stores user favorite products.

Fields:

- user_name
- item_id

---

# API Endpoints

## User

---

## Items

---

## Favorites

---

## Orders

---

## Cart / Order Items

---

# Authentication

The project uses JWT authentication.

After successful login, the server returns a JWT token.

The token is sent with protected requests:

Spring Security validates the token using a custom JWT filter.

---

# Running the Project

## Clone repository

```bash
git clone <repository-url>
cd Final_Project_Backend
./gradlew bootRun
