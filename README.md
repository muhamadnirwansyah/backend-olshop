# 🏬 Warehouse Inventory Management API

A RESTful backend system for managing shop warehouse inventory.

Built using Spring Boot, JPA, and H2 Database.

---

## 🚀 Tech Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 In-Memory Database
- Lombok
- Maven

---

## 📦 Features

### ✅ Item Management
- Create item
- Get all items
- Get item by ID
- Update item
- Delete item

### ✅ Variant Management
- Add variant to item
- Get variant detail
- Update variant
- Delete variant

### ✅ Stock Management
- Sell variant (reduce stock)
- Prevent selling when stock is insufficient
- Uses optimistic locking (`@Version`) to prevent race condition

### ✅ Data Persistence
- H2 in-memory database
- Automatic schema generation
- Auto seed sample data at startup

# 🏗 Design Decisions

### 1️⃣ Layered Architecture

The application follows clean layered architecture:
**Why?**
- Separation of concerns
- Easier testing
- Maintainable & scalable structure

---

### 2️⃣ Optimistic Locking

Used `@Version` on Variant entity.

**Why?**
To prevent overselling in concurrent transactions.

If two users try to sell the same variant simultaneously,
one transaction will fail with OptimisticLockException.

---

### 3️⃣ Stock Stored at Variant Level

Stock is stored in `Variant` instead of `Item`.

**Why?**
Each variant (size, color) may have different inventory.

---

### 4️⃣ H2 Database

Used H2 in-memory database.

**Why?**
- Easy setup
- No external DB required
- Perfect for assessment/demo

---

# 🧠 Assumptions Made

- Each variant has its own price and stock.
- SKU must be unique.
- Stock cannot go below zero.
- No authentication required.
- No pagination implemented (can be added easily).
- No soft delete (hard delete used).

---

# ⚙️ How to Run the Application

### 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/your-repo.git
cd your-repo
./mvnw spring-boot:run
http://localhost:8080
http://localhost:8080/h2-console

---

# 📊 API Endpoints

---

## 🏷 Items

### Create Item

Body:

```json
{
  "name": "T-Shirt",
  "description": "Premium cotton t-shirt"
}
GET /api/items
GET /api/items/{id}
PUT /api/items/{id}
DELETE /api/items/{id}

POST /api/items/{itemId}/variants
{
  "sku": "TS-RED-M",
  "size": "M",
  "color": "Red",
  "price": 100000,
  "stock": 10
}
GET /api/variants/{id}
PUT /api/variants/{id}
DELETE /api/variants/{id}
POST /api/variants/{id}/sell
{
  "quantity": 2
}

{
  "message": "Insufficient stock"
}

