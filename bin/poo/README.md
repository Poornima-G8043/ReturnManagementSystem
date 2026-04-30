# 📦 Return Management System

## 📌 Overview

The **Return Management System** is a Java-based console application designed to manage product returns in an e-commerce environment. It allows users to create return requests, track return cases, update statuses, and process refunds efficiently.

---

## 🚀 Features

* 🛒 View available products
* 📄 Create return cases based on billing records
* 📊 View all return cases with details
* 🔄 Update return status (Pending / Approved / Rejected)
* 💰 Process refunds for returned products

---

## 🛠️ Tech Stack

* **Language:** Java
* **Database:** MySQL
* **Connectivity:** JDBC
* **Tools:** IntelliJ IDEA / Eclipse, Git, GitHub

---

## 🗂️ Project Structure

```
ReturnManagementSystem.java
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/ReturnManagementSystem.git
cd ReturnManagementSystem
```

---

### 2️⃣ Setup Database (MySQL)

Create database:

```sql
CREATE DATABASE ecommerce;
```

Create required tables:

```sql
CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100),
    price DOUBLE
);

CREATE TABLE billing (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT,
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE returns_up (
    return_id INT PRIMARY KEY AUTO_INCREMENT,
    bill_id INT,
    product_id INT,
    reason VARCHAR(255),
    status VARCHAR(50),
    refund_amount DOUBLE
);
```

---

### 3️⃣ Configure Environment Variables 🔐

Set these in your system:

```bash
DB_URL=jdbc:mysql://localhost:3306/ecommerce
DB_USER=root
DB_PASS=your_password
```

---

### 4️⃣ Run the Application

* Compile and run the Java file
* Follow on-screen menu options

---

## 📋 Sample Workflow

1. View available products
2. Enter valid Bill ID
3. Create return request
4. Update return status
5. Process refund

---

## 🔐 Security Note

Sensitive data like database credentials are stored using **environment variables** instead of hardcoding, ensuring safe usage and preventing exposure on GitHub.

---

## 📈 Future Enhancements

* Convert to **Spring Boot REST API**
* Add **frontend (React / Angular)**
* Implement **user authentication**
* Add **admin dashboard**
* Improve validation and error handling

---

## 👩‍💻 Author

**Poornima Ghosarwade**

---

## ⭐ Contribution

Feel free to fork this repository and improve the project!

---
