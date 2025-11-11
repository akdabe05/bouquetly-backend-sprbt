# Bouquetly Backend Spring Boot Application

## Project Structure Overview

```
backend-springboot/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── bouquetly/
│   │   │           └── backend/
│   │   │               ├── BouquetlyBackendApplication.java   # Main Application Class
│   │   │               ├── config/
│   │   │               │   └── WebConfig.java                # CORS & Web Configuration
│   │   │               ├── controller/                       # REST Controllers
│   │   │               │   ├── HealthController.java         # Health Check Endpoint
│   │   │               │   ├── OrderController.java          # Order Management API
│   │   │               │   └── ProductController.java        # Product Management API
│   │   │               ├── dto/                              # Data Transfer Objects
│   │   │               │   ├── CreateOrderRequest.java       # Order Creation DTO
│   │   │               │   └── OrderItemRequest.java         # Order Item DTO
│   │   │               ├── exception/                        # Exception Handling
│   │   │               │   └── GlobalExceptionHandler.java   # Global Error Handler
│   │   │               ├── model/                           # JPA Entities
│   │   │               │   ├── CustomerOrder.java           # Order Entity
│   │   │               │   ├── CustomerOrderItem.java       # Order Item Entity
│   │   │               │   └── Product.java                 # Product Entity
│   │   │               ├── repository/                      # Data Access Layer
│   │   │               │   ├── CustomerOrderRepository.java
│   │   │               │   ├── CustomerOrderItemRepository.java
│   │   │               │   └── ProductRepository.java
│   │   │               └── service/                         # Business Logic Layer
│   │   │                   ├── OrderService.java
│   │   │                   └── ProductService.java
│   │   └── resources/
│   │       └── application.properties                       # Configuration
│   └── test/                                               # Test Files
├── target/                                                 # Build Output
├── pom.xml                                                # Maven Configuration
└── README.md                                              # This File
```

## 🚀 Application Features

### ✅ Completed Components:
- **Java 17** - Modern LTS Java version
- **Spring Boot 3.2.0** - Latest Spring Boot framework
- **JPA/Hibernate** - Database ORM with MySQL
- **REST API** - Complete CRUD operations
- **CORS Configuration** - Frontend integration ready
- **Exception Handling** - Global error management
- **Validation** - Jakarta Bean Validation
- **Health Check** - Application monitoring endpoint

### 📊 Database Schema:
- **Products Table**: id, name, price, image_url, orders_count, category_id, description, created_at, updated_at
- **Customer Orders Table**: id, customer_name, customer_email, customer_phone, delivery_address, city, postal_code, payment_method, special_notes, total_amount, order_status, order_date, updated_at
- **Customer Order Items Table**: id, order_id, product_id, product_name, quantity, price, subtotal

## 🛠 API Endpoints

### Health Check:
- `GET /api/health` - Application health status

### Products:
- `GET /api/products` - Get all products
- `GET /api/products/top` - Get top 4 products by orders
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products/{id}/increment-orders` - Update order count

### Orders:
- `POST /api/orders` - Create new order
- `GET /api/orders` - Get all orders
- `GET /api/orders/{id}` - Get order by ID

## 🔧 Configuration

### Database Connection:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bouquetly
spring.datasource.username=bouquetly
spring.datasource.password=@jwwjjh78
```

### Server Configuration:
- **Port**: 3000
- **CORS**: Enabled for http://localhost:4200 (Angular frontend)

## 🏃‍♂️ Running the Application

### Prerequisites:
- Java 17 installed
- MySQL database running on localhost:3306
- Database named 'bouquetly' created

### Build Commands:
```bash
# Compile
mvn clean compile

# Package
mvn clean package -DskipTests

# Run
java -jar target/backend-1.0.0.jar
```

### Development Mode:
The application will auto-create database tables using Hibernate DDL generation.

## 🔍 Troubleshooting

### IDE Errors:
- If IDE shows compilation errors but Maven builds successfully, this is normal
- The errors are IDE-specific classpath resolution issues
- The application compiles and runs correctly via Maven

### Database Issues:
- Foreign key constraint warnings are non-blocking
- Schema updates may show warnings but don't prevent startup
- Check MySQL connection settings if startup fails

## 📝 Next Steps

1. **Frontend Integration**: Connect with Angular application
2. **Testing**: Add unit and integration tests
3. **Documentation**: API documentation with Swagger
4. **Security**: Add authentication/authorization
5. **Deployment**: Containerization with Docker