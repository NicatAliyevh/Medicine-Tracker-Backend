# Medicine Tracker — Backend

A Spring Boot REST API for the Medicine Tracker application. Handles authentication, medicine management, schedules, intake tracking, notifications, and role-based access for Patients, Caregivers, and Admins.

---

## Prerequisites

Make sure the following are installed before getting started:

- [Java 21](https://adoptium.net/)
- [Docker](https://www.docker.com/) & Docker Compose (for the database)
- A Gmail account (or any SMTP provider) for sending emails

---

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/NicatAliyevh/Medicine-Tracker-Backend.git
cd Medicine-Tracker-Backend
```

### 2. Start the database

The project uses PostgreSQL via Docker Compose. Start it with:

```bash
docker compose up -d
```

This spins up:
- **PostgreSQL** on port `5433` (mapped from container port 5432)
  - Database: `medicine_tracker_db`
  - User: `medicine_user` / Password: `medicine_pass`
- **pgAdmin** on [http://localhost:5056](http://localhost:5056)
  - Email: `admin@medicine.com` / Password: `admin123`

### 3. Set environment variables

The app requires the following environment variables. You can set them in your terminal, in a `.env` file, or in your IDE run configuration:

| Variable | Description |
|---|---|
| `NO_REPLY_EMAIL_USERNAME` | Gmail address used to send emails |
| `NO_REPLY_EMAIL_PASSWORD` | Gmail app password (not your account password) |
| `JWT_SECRET_KEY` | A secure random string for signing JWT tokens |
| `ACCESS_TOKEN_EXPIRATION` | Access token expiry in milliseconds (e.g. `900000` for 15 min) |
| `REFRESH_TOKEN_EXPIRATION` | Refresh token expiry in milliseconds (e.g. `604800000` for 7 days) |

> **Gmail tip:** To get an app password, go to your Google Account → Security → 2-Step Verification → App passwords.

Example (Linux/macOS):
```bash
export NO_REPLY_EMAIL_USERNAME=youraddress@gmail.com
export NO_REPLY_EMAIL_PASSWORD=your_app_password
export JWT_SECRET_KEY=your_super_secret_key_here
export ACCESS_TOKEN_EXPIRATION=900000
export REFRESH_TOKEN_EXPIRATION=604800000
```

### 4. Run the application

```bash
./gradlew bootRun
```

On Windows:
```bash
gradlew.bat bootRun
```

The server will start on **http://localhost:8080**

Database migrations run automatically on startup via **Liquibase**.

---

## API Documentation

Once the app is running, the interactive Swagger UI is available at:

**http://localhost:8080/swagger-ui.html**

---

## Project Structure

```
src/main/java/az/medicine_tracker/
├── configuration/     # Security and Swagger config
├── controller/        # REST controllers (Auth, User, Admin, etc.)
├── handler/           # Global exception handler and custom exceptions
├── listener/          # Event listeners (e.g. notifications)
├── mapper/            # Entity ↔ DTO mappers
├── model/
│   ├── dto/request/   # Request DTOs
│   └── dto/response/  # Response DTOs
└── ...

src/main/resources/
├── application.yml          # App configuration
├── db/changelog/            # Liquibase migration scripts
└── templates/               # Thymeleaf email templates
```

---

## Tech Stack

- **Java 21** + **Spring Boot 3.5**
- **Spring Security** — JWT-based authentication with access & refresh tokens
- **Spring Data JPA** + **PostgreSQL** — data persistence
- **Liquibase** — database migrations
- **Quartz Scheduler** — scheduled medication reminders
- **Spring Mail** + **Thymeleaf** — email notifications
- **Springdoc OpenAPI** — Swagger UI
- **Resilience4j** — rate limiting on auth endpoints
- **Lombok** — boilerplate reduction
