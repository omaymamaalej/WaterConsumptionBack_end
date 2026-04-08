# Water Consumption Management System (Back-End)

## Description

This project is a Spring Boot backend application designed to manage water consumption.  
It provides functionalities such as user management, consumption tracking, notifications, and billing support.

The system is built with a secure architecture and follows a layered structure (Controller, Service, Repository).

---

## Features

- User authentication and authorization (JWT)
- Water consumption tracking
- Consumption history management
- Notification system (email/SMS integration ready)
- Billing calculation support
- Secure API endpoints
- MySQL database integration

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Security (JWT)
- Spring Data JPA
- MySQL
- Maven

---

## Project Structure
src/
├── controller/ # REST APIs
├── service/ # Business logic
├── repository/ # Database access
├── entity/ # JPA models
├── security/ # JWT configuration
├── config/ # App configuration
## Installation & Setup
### 1. Clone the repository
```bash
git clone https://github.com/your-username/water-consumption-backend.git
cd water-consumption-backend
```
###2. Configure database
Create a MySQL database:
```bash
CREATE DATABASE water_db;
```
Update application.properties:
```bash
spring.datasource.url=jdbc:mysql://localhost:3306/water_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
JWT_SECRET=your_secret_key
EMAIL_USERNAME=your_email
EMAIL_PASSWORD=your_password
TWILIO_SID=your_sid
TWILIO_TOKEN=your_token
```

### 3. Run the project
```bash
mvn spring-boot:run
```
The front-end repository is available here:  
https://github.com/omaymamaalej/WaterConsumption.git
## Author

Omayma Maalej
Final Year Project – Water Consumption Management System

## License

This project is for educational purposes.

