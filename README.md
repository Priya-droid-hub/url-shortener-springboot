# URL Shortener API

A secure URL Shortener REST API built with Spring Boot.

## Features

- User Registration
- User Login using JWT Authentication
- Create Short URLs
- Custom Short Codes
- URL Expiration
- QR Code Generation
- Redirect Short URL
- Swagger API Documentation
- MySQL Database
- Docker Support

## Technologies Used

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- MySQL
- Maven
- Swagger OpenAPI
- Docker

## Project Structure

src
├── controller
├── service
├── repository
├── entity
├── dto
├── security
├── config

## Getting Started

### Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/urlshortener.git
```

### Configure Database

Open

```
src/main/resources/application.properties
```

Update:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/url_shortener
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### Run

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

## API Documentation

After running:

```
http://localhost:8080/swagger-ui/index.html
```

## Author

Priyanka Jagtap