# Guesthouse Booking

Guesthouse Booking is a web application for managing reservations at guesthouses. It provides CRUD functionality for reservations and guesthouses, advanced data validations, and persistent storage using PostgreSQL. The project demonstrates advanced web development skills, REST API design, and best practices in data validation and testing.

## Features

- CRUD operations for reservations and guesthouses
- Advanced data validations (e.g., check-in date must be in the future)
- Unit and integration tests for Controller, Service, and Repository layers
- DTO (Data Transfer Objects) for clean API design
- Web frontend for users to make and manage reservations

## Technologies Used

- Backend: Java, Spring Boot
- Database: PostgreSQL
- API: REST API, DTO
- Testing: JUnit 5, MockMvc
- Validation: Java Validation API
- Frontend: Web interface (HTML/CSS/JS)
- Version Control: Git & GitHub

## Installation

1. Clone the repository:
```bash
git clone https://github.com/username/GuesthouseBooking.git
Navigate to the project folder:

cd GuesthouseBooking
Set up the PostgreSQL database and configure credentials in .env or application.properties (do not commit sensitive data):

spring.datasource.url=jdbc:postgresql://localhost:5432/guesthouse_db
spring.datasource.username=your_user
spring.datasource.password=your_password
Build and run the Spring Boot application:

mvn spring-boot:run
Open the web interface in a browser to manage reservations.

Usage
Use the web frontend to create, update, or delete reservations and guesthouses

API endpoints can be tested with Postman or similar tools
