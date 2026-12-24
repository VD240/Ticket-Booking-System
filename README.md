Movie Ticket Booking System

A web-based movie ticket booking application built using Java, Spring Boot, MySQL, HTML, CSS, and JavaScript.

Features

- View all available seats.
- Select seats interactively.
- Book movie seats with confirmation.
- Cancel existing bookings.
- Prevent duplicate bookings.
- View booking and cancellation history.
- Clear booking history.
- Store booking information in MySQL.
- Maintain booking status after application restart.
- Responsive frontend for desktop and mobile devices.

Technologies Used

- Backend: Java, Spring Boot
- Database: MySQL
- Frontend: HTML, CSS, JavaScript
- Build Tool: Maven
- IDE: Eclipse

API Endpoints

Method| Endpoint| Description
GET| "/seats"| View all seats
POST| "/seats/{seatNumber}/book"| Book a seat
POST| "/seats/{seatNumber}/cancel"| Cancel a booking
GET| "/bookings/history"| View booking history
DELETE| "/bookings/history"| Clear booking history

Database Configuration

Create a MySQL database named:

"ticket_booking"

Configure your database credentials in "application.properties" using environment variables.

spring.datasource.url=jdbc:mysql://localhost:3306/ticket_booking
spring.datasource.username=root
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

Set the "DB_PASSWORD" environment variable before running the application.

How to Run

1. Clone or download this repository.
2. Open the project in Eclipse or another Java IDE.
3. Ensure Java and MySQL are installed.
4. Create the "ticket_booking" database.
5. Configure the database credentials.
6. Run the Spring Boot application.
7. Open your browser and visit:

"http://localhost:8080"

Project Purpose

This project demonstrates REST API development, database integration, frontend-backend communication, CRUD operations, exception handling, and responsive web design.

## Application Screenshots
### Home Page
![Home Page](home.png)

### Booking Confirmation
![Booking Confirmation](booking_confirmation.png)
