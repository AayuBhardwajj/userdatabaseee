# 👤 User Management App

A full-stack **User Management** application built with **Spring Boot** (backend) and **React + Vite** (frontend). It allows you to register users and view all registered users in a table.

---

## 🏗️ Tech Stack

| Layer     | Technology                          |
|-----------|--------------------------------------|
| Backend   | Spring Boot 4.x, Java 21, Maven      |
| Database  | H2 (in-memory)                       |
| ORM       | Spring Data JPA / Hibernate          |
| Validation| Jakarta Validation, Lombok           |
| Frontend  | React 19, Vite, Axios                |

---

## 📁 Project Structure

```
demo/
├── src/
│   └── main/
│       ├── java/com/example/demo/
│       │   ├── controller/
│       │   │   └── UserController.java      # REST API endpoints
│       │   ├── model/
│       │   │   └── User.java                # JPA Entity
│       │   └── repository/
│       │       └── UserRepository.java      # Spring Data JPA repository
│       └── resources/
│           └── application.properties       # App configuration
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   │   └── UserManagement.jsx           # Register & list users UI
│   │   └── App.jsx
│   ├── package.json
│   └── vite.config.js
└── pom.xml
```

---

## ⚙️ Prerequisites

- **Java 21+**
- **Maven 3.8+**
- **Node.js 18+** and **npm**

---

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone <your-repo-url>
cd demo
```

### 2. Run the Backend (Spring Boot)

```bash
./mvnw spring-boot:run
```

> The backend starts on **http://localhost:8080**

### 3. Run the Frontend (React + Vite)

```bash
cd frontend
npm install
npm run dev
```

> The frontend starts on **http://localhost:5173**

---

## 🌐 API Endpoints

| Method | Endpoint             | Description          |
|--------|----------------------|----------------------|
| POST   | `/api/user/register` | Register a new user  |
| GET    | `/api/user/all`      | Get all users        |

### Sample Request – Register User

```json
POST /api/user/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "mobile": 9876543210,
  "password": "secret123"
}
```

---

## 🗄️ Database – H2 Console

An in-memory H2 database is used for development. Access the console at:

```
http://localhost:8080/h2-console
```

| Setting       | Value                  |
|---------------|------------------------|
| JDBC URL      | `jdbc:h2:mem:demo`     |
| Username      | `sa`                   |
| Password      | `password`             |

> ⚠️ Data is **not persisted** between application restarts (in-memory DB).

---

## 🧩 Features

- ✅ Register a new user (Name, Email, Mobile, Password)
- ✅ View all registered users in a table
- ✅ In-memory H2 database with auto schema creation
- ✅ CORS enabled for local frontend-backend communication
- ✅ Lombok for boilerplate-free model code

---

## 🛠️ Configuration

Located at `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:demo
spring.datasource.username=sa
spring.datasource.password=password
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=create
```

---

## 📦 Dependencies (Backend)

- `spring-boot-starter-webmvc` – REST API
- `spring-boot-starter-data-jpa` – JPA/Hibernate ORM
- `spring-boot-starter-validation` – Input validation
- `spring-boot-h2console` – H2 web console
- `h2` – In-memory database
- `lombok` – Reduces boilerplate code

---

## 📦 Dependencies (Frontend)

- `react` + `react-dom` – UI library
- `axios` – HTTP client for API calls
- `vite` – Fast dev build tool

---

## 📝 License

This project is for learning/demo purposes. Feel free to use and modify it.
