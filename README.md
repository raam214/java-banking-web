# 🏦 Java Banking Web App

> Full-stack banking web application built with Spring Boot, MySQL, Thymeleaf and Bootstrap — featuring user authentication, account management, deposits, withdrawals, transfers and transaction history. Live deployed on Railway.

![Live](https://img.shields.io/badge/Live-Railway-brightgreen)
![Java](https://img.shields.io/badge/Java-17-orange)
![SpringBoot](https://img.shields.io/badge/Spring%20Boot-3.5-green)
![MySQL](https://img.shields.io/badge/Database-MySQL-blue)
![Bootstrap](https://img.shields.io/badge/UI-Bootstrap%205-purple)

## 🌐 Live App

**[https://java-banking-web-production.up.railway.app](https://java-banking-web-production.up.railway.app)**

---

## 🚀 What It Does

- ✅ User registration and login with session management
- ✅ Create Savings and Current accounts
- ✅ Deposit money into any account
- ✅ Withdraw money with balance validation
- ✅ Transfer funds between accounts
- ✅ View full transaction statement with history
- ✅ Real-time MySQL database persistence
- ✅ Responsive UI with Bootstrap 5
- ✅ Professional dashboard with account cards

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.5 |
| ORM | Spring Data JPA + Hibernate |
| Database | MySQL 8 |
| Frontend | Thymeleaf + Bootstrap 5 |
| Build Tool | Maven |
| Deployment | Railway |
| Architecture | MVC (Model-View-Controller) |

---

## 🏗️ Project Architecture
src/main/java/com/banking/
├── controller/    AuthController · BankingController
├── model/         User · Account · Transaction
├── repository/    UserRepository · AccountRepository · TransactionRepository
├── service/       UserService · AccountService
└── BankingWebApplication.java
src/main/resources/
├── templates/     login · register · dashboard · deposit · withdraw · transfer · statement
└── application.properties

---

## 📸 Screenshots

### Login Page
![Login](https://i.imgur.com/placeholder.png)

### Dashboard
![Dashboard](https://i.imgur.com/placeholder.png)

---

## ⚙️ Run Locally

### Prerequisites
- Java 17
- MySQL 8
- Maven

### Steps

**1. Clone the repo**
```bash
git clone https://github.com/raam214/java-banking-web.git
cd java-banking-web
```

**2. Set up MySQL**
```sql
CREATE DATABASE banking_system;
```

**3. Configure application.properties**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banking_system
spring.datasource.username=root
spring.datasource.password=your_password
```

**4. Run**
```bash
mvn spring-boot:run
```

**5. Open browser**
http://localhost:8080
---

## 🔄 How It Works

1. User registers → saved to MySQL via JPA
2. User logs in → session created
3. User creates account → unique account number generated
4. Deposit/Withdraw → balance updates in real-time
5. Transfer → atomic transaction, both accounts updated
6. Statement → full transaction history displayed

---

## 👨‍💻 Author

**Ram Dukare** — [Portfoio](https://raam214.me/) [GitHub](https://github.com/raam214) · [LinkedIn](https://linkedin.com/in/your-linkedin) · [Live App](https://java-banking-web-production.up.railway.app)
