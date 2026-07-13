# 🔗 URL Shortener - Spring Boot

A RESTful URL Shortener application built using **Spring Boot**, **Spring Security**, **JPA (Hibernate)**, and **MySQL**. This application allows users to register, log in, generate short URLs, and redirect users to the original URLs.

---

## 🚀 Features

- 👤 User Registration
- 🔐 User Login
- 🔒 Password Encryption using BCrypt
- 🔗 Generate Short URLs
- 🌐 Redirect to Original URLs
- 🗄️ MySQL Database Integration
- 📡 RESTful APIs
- 🧪 API Testing with Postman
- 📁 Clean Layered Architecture

---

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA (Hibernate)
- MySQL
- Maven
- Postman
- Git & GitHub

---

## 📂 Project Structure

```
src
├── main
│   ├── java
│   │   └── com
│   │       └── priyanka
│   │           └── urlshortener
│   │               ├── config
│   │               ├── controller
│   │               ├── dto
│   │               ├── entity
│   │               ├── repository
│   │               ├── security
│   │               ├── service
│   │               └── UrlShortenerApplication.java
│   └── resources
│       └── application.properties
└── test
```

---

## 📌 API Endpoints

### Authentication

### Register User

```
POST /api/auth/register
```

### Login User

```
POST /api/auth/login
```

---

### URL Operations

### Create Short URL

```
POST /api/url/shorten
```

### Redirect to Original URL

```
GET /{shortCode}
```

---

## 🗄️ Database Tables

### users

| Column | Type |
|---------|------|
| id | BIGINT |
| name | VARCHAR |
| email | VARCHAR |
| password | VARCHAR |

---

### url_mapping

| Column | Type |
|---------|------|
| id | BIGINT |
| original_url | TEXT |
| short_code | VARCHAR |
| created_at | TIMESTAMP |
| user_id | BIGINT |

---

## 📸 Screenshots

Screenshots are available in the **screenshots/** folder.

- ✅ User Registration
- ✅ User Login
- ✅ URL Shortening
- ✅ URL Redirection
- ✅ MySQL Users Table
- ✅ MySQL URL Mapping Table

---

## ▶️ How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/Priya-droid-hub/url-shortener-springboot.git
```

### 2. Navigate to the Project

```bash
cd url-shortener-springboot
```

### 3. Configure MySQL

Update your `application.properties` file with your MySQL username and password.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/urlshortener
spring.datasource.username=root
spring.datasource.password=your_password
```

### 4. Build the Project

```bash
mvn clean install
```

### 5. Run the Application

```bash
mvn spring-boot:run
```

or run the `UrlShortenerApplication.java` file from IntelliJ IDEA.

---

## 🧪 Testing

Use **Postman** to test the following APIs:

- Register User
- Login User
- Create Short URL
- Redirect Using Short URL

---

## 🔮 Future Enhancements

- JWT Authentication
- Custom URL Alias
- URL Expiration
- QR Code Generation
- Click Analytics
- User Dashboard
- Docker Support
- AWS Deployment

---

## 👩‍💻 Author

**Priyanka Jagtap**

GitHub: https://github.com/Priya-droid-hub

---

## 📜 License

This project is created for learning and educational purposes.

---

⭐ If you like this project, don't forget to **Star** the repository!
