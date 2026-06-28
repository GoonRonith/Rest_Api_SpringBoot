# Creator Store



---

## 🚀 Features

### Product Management
- Create a product
- Get all products
- Get product by ID
- Update product details
- Delete a product

### Order Management
- Place an order
- Cancel an order
- Automatic stock validation
- Automatic stock deduction during order placement
- Automatic stock restoration when an order is cancelled

### Database
- PostgreSQL
- Spring Data JPA
- Hibernate ORM

### DevOps
- Docker Compose
- PostgreSQL container
- pgAdmin container
- Environment variable configuration

---

## 🛠 Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Docker
- Docker Compose
- Lombok
- Maven

---

## 📂 Project Structure

```
src
├── controller
├── dto
├── entities
├── repositories
├── services

```

---

## Database Relationships

```
Order
│
├── id
├── customerName
├── customerEmail
├── totalPrice
└── List<OrderItem>

            │

OrderItem
│
├── quantity
├── priceAtPurchase
├── Order
└── Product

            │

Product
│
├── id
├── name
├── description
├── category
├── price
└── stockQuantity
```

Relationship Summary

- One Order → Many OrderItems
- One Product → Many OrderItems
- One OrderItem → One Product

---

## Running the Project

### 1. Clone the repository

```bash
git clone <repository-url>
cd creator-store
```

---

### 2. Configure environment variables

Create a `.env` file in the project root.

```properties
DATABASE_URL=

POSTGRES_USER=your-username
POSTGRES_PASSWORD=your-password
POSTGRES_DB=your-dbname

PGADMIN_DEFAULT_EMAIL=your-email@example.com
PGADMIN_DEFAULT_PASSWORD=your-password
```

---

### 3. Start PostgreSQL & pgAdmin

```bash
docker compose up -d
```

---

### 4. Run the Spring Boot application

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

---

## API Endpoints

### Product APIs

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/products` | Create Product |
| GET | `/api/products` | Get All Products |
| GET | `/api/products/{id}` | Get Product by ID |
| PUT | `/api/products/{id}` | Update Product |
| DELETE | `/api/products/{id}` | Delete Product |

---

### Order APIs

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/orders` | Place Order |
| DELETE | `/api/orders/{id}` | Cancel Order |
| GET | `/api/orders` | Get All Orders |
| GET | `/api/orders/{id}` | Get Order by ID |

---

## Example Order Request

```json
{
    "customerName": "Ronith",
    "customerEmail": "ronith@example.com",
    "items": [
        {
            "productId": 1,
            "quantity": 2
        },
        {
            "productId": 3,
            "quantity": 1
        }
    ]
}
```

---

## Business Logic

### Order Placement

- Validates product availability.
- Prevents ordering when stock is insufficient.
- Calculates total order price.
- Stores product price at purchase time.
- Reduces product stock automatically.

### Order Cancellation

- Restores product stock.
- Deletes associated order items using cascading.
- Removes the order from the database.

---

## Future Improvements

- Authentication & Authorization (JWT)
- User Management
- Shopping Cart
- Payment Integration
- Pagination & Sorting
- Product Search & Filtering
- Global Exception Handling
- Swagger/OpenAPI Documentation
- Unit & Integration Testing

---

## Author

**Ronith Goon**
