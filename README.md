# Restaurant Ordering System - Backend API

A simple Spring Boot REST API for a restaurant ordering system, designed for internship preparation.

## Features

- **Menu Management**: View all menu items and individual items
- **Order Management**: Create orders, view all orders, and view individual orders
- **H2 In-Memory Database**: No external database setup required
- **Clean Architecture**: Layered architecture with Controller, Service, and Repository layers

## Technology Stack

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database (in-memory)
- Lombok
- Maven

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
4. The API will be available at `http://localhost:8080`

### H2 Database Console
Access the H2 console at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:restaurant_db`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Menu Endpoints

#### Get All Menu Items
```
GET /api/menu
```
**Response:**
```json
[
  {
    "id": 1,
    "name": "Classic Burger",
    "description": "Juicy beef patty with lettuce, tomato, and special sauce",
    "price": 12.99
  }
]
```

#### Get Menu Item by ID
```
GET /api/menu/{id}
```
**Response:**
```json
{
  "id": 1,
  "name": "Classic Burger",
  "description": "Juicy beef patty with lettuce, tomato, and special sauce",
  "price": 12.99
}
```

### Order Endpoints

#### Create Order
```
POST /api/orders
Content-Type: application/json

{
  "1": 2,
  "3": 1
}
```
This creates an order with 2 items of menu item ID 1 and 1 item of menu item ID 3.

**Response:**
```json
{
  "id": 1,
  "orderTime": "2024-12-12T10:30:00",
  "totalAmount": 40.97,
  "orderItems": [
    {
      "id": 1,
      "menuItem": {
        "id": 1,
        "name": "Classic Burger",
        "description": "Juicy beef patty with lettuce, tomato, and special sauce",
        "price": 12.99
      },
      "quantity": 2,
      "itemPrice": 12.99
    }
  ]
}
```

#### Get All Orders
```
GET /api/orders
```

#### Get Order by ID
```
GET /api/orders/{id}
```

## Project Structure

```
src/main/java/com/zihao/restaurantbackend/
├── RestaurantBackendApplication.java
├── entity/
│   ├── MenuItem.java
│   ├── Order.java
│   └── OrderItem.java
├── repository/
│   ├── MenuItemRepository.java
│   ├── OrderRepository.java
│   └── OrderItemRepository.java
├── service/
│   ├── MenuService.java
│   └── OrderService.java
└── controller/
    ├── MenuController.java
    └── OrderController.java
```

## Sample Data

The application comes pre-loaded with sample menu items:
- Classic Burger ($12.99)
- Chicken Caesar Salad ($11.49)
- Margherita Pizza ($14.99)
- Spaghetti Carbonara ($15.49)
- Grilled Salmon ($18.99)
- Vegetable Stir Fry ($10.99)
- Chocolate Brownie ($6.99)
- Iced Coffee ($3.99)

## Testing the API

You can test the API using tools like:
- Postman
- curl
- Any REST client

### Example curl commands:

```bash
# Get all menu items
curl http://localhost:8080/api/menu

# Get menu item by ID
curl http://localhost:8080/api/menu/1

# Create an order
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"1": 2, "3": 1}'

# Get all orders
curl http://localhost:8080/api/orders

# Get order by ID
curl http://localhost:8080/api/orders/1
```

## Learning Objectives

This project demonstrates:
- RESTful API design
- Spring Boot application structure
- JPA entity relationships (One-to-Many, Many-to-One)
- Repository pattern
- Service layer pattern
- JSON serialization/deserialization
- Database operations with Spring Data JPA