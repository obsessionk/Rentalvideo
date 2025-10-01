# RentVideo

RentVideo is a Spring Boot application designed for managing video rentals. Users can register, login, and manage video rentals. Admin users can manage videos and monitor rental activities. The application uses JWT for secure authentication and authorization.

---

## Features

- User registration and login
- Password encryption using BCrypt
- JWT-based authentication
- Role-based access (Admin/User)
- RESTful APIs for managing videos and rentals
- Simple and scalable design for future extensions

---

## Technologies Used

- **Backend:** Java 17, Spring Boot, Spring Security, Spring Data JPA
- **Authentication:** JWT (JSON Web Token)
- **Database:** H2 (development) / MySQL (production)
- **Build Tool:** Gradle
- **Version Control:** Git
- **Containerization:** Docker (optional)

---

## ER Diagram
User

id (PK)
firstName
lastName
email
password
role

Video

id (PK)
title
description
genre
releaseDate
availableCopies

Rental

id (PK)
user_id (FK -> User.id)
video_id (FK -> Video.id)
rentalDate
returnDate
status

RentVideo/
│
├─ src/main/java/com/crio/RentVideo/
│ ├─ controller/ # REST controllers
│ ├─ dto/ # Data Transfer Objects
│ ├─ model/ # Entity models
│ ├─ repository/ # Spring Data JPA repositories
│ ├─ security/ # JWT and Spring Security configuration
│ └─ service/ # Business logic
│
├─ src/main/resources/
│ ├─ application.properties # Configurations
│
├─ build.gradle
├─ settings.gradle
├─ gradlew
├─ gradlew.bat
└─ .gitignore




