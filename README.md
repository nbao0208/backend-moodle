# Moodle Backend System 🎓

[![Java Version](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.5-brightgreen?style=for-the-badge&logo=springboot)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?style=for-the-badge&logo=postgresql)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Enabled-blue?style=for-the-badge&logo=docker)](https://www.docker.com/)

**Moodle Backend** is a modern Learning Management System (LMS) backend built on Spring Boot 3. The project provides robust APIs for course management, examination, documentation, and user administration, with deep integration into Google Cloud services and AI-powered OCR technology.

---

## 🚀 Key Features

*   **🔒 Security & Authentication**: JWT-based authentication system with Access and Refresh Token mechanisms.
*   **📚 Course Management**: Manage multi-tier course structures (Course -> Parts).
*   **📝 Examination System**: Support for creating and managing exams, questions, and grading.
*   **☁️ Cloud Integration**:
    *   **Google Drive**: Management and storage of course documents.
    *   **Google Cloud Storage**: Scalable storage for static files and system assets.
*   **🤖 AI Integration**: Integrated **OCR** service for text recognition from images and documents.
*   **📧 Notification System**: Automatic email delivery via SMTP.
*   **⚡ High Performance**: Optimized caching and session management using **Redis**.
*   **🛠️ Database Migration**: Database versioning and schema management using **Flyway**.

---

## 🛠️ Tech Stack

| Component | Technology |
| :--- | :--- |
| **Backend Framework** | Spring Boot 3.4.5 |
| **Language** | Java 17 |
| **Database** | PostgreSQL 16 |
| **Caching** | Redis |
| **Security** | Spring Security, JJWT |
| **Documentation** | SpringDoc OpenAPI (Swagger UI) |
| **Cloud Services** | Google Drive API, Google Cloud Storage |
| **Build Tool** | Maven |
| **Containerization** | Docker, Docker Compose |
| **Formatting** | Google Java Format (Spotless) |

---

## 🏗️ System Architecture

The project follows a standard Layered Architecture:

```mermaid
graph TD
    Client[React Frontend] --> Controllers[Controller Layer]
    Controllers --> Services[Service Layer]
    Services --> Repositories[Repository Layer]
    Repositories --> DB[(PostgreSQL)]
    Services --> Cloud[Google Cloud / Drive]
    Services --> REDIS[(Redis Cache)]
    Services --> OCR[OCR Service - AI]
```

### Project Structure

```text
src/main/java/com/self/moodlebackend/
├── configs/        # Security, JWT, Redis, GCP configurations
├── controllers/    # REST API Endpoints
├── services/       # Business logic implementation
├── repositories/   # Data access layer (Spring Data JPA)
├── dao/            # Custom Data Access Objects (Complex queries)
├── entities/       # Database entity models
├── dto/            # Data Transfer Objects
├── exceptions/     # Centralized exception handling
└── utilities/      # Common helper classes and utilities
```

---

## 🚦 Getting Started

### 📋 Prerequisites
*   JDK 17 or higher
*   Docker & Docker Compose (Recommended)
*   Maven 3.x
*   Google Cloud Platform project with Drive/Storage APIs enabled

### 🛠️ Installation & Setup

1. **Clone the repository:**
   ```bash
   git clone <repository_url>
   cd moodle-backend
   ```

2. **Environment Configuration:**
   Configure your environment variables in `.env` or directly in `docker-compose.yml` (e.g., Database credentials, JWT secrets, GCP credentials).

3. **Run with Docker (Recommended):**
   ```bash
   docker-compose -f docker/docker-compose.yml up -d
   ```

4. **Run manually with Maven:**
   ```bash
   ./mvnw clean install
   ./mvnw spring-boot:run
   ```

---

## 📖 API Documentation

Once the application is running, you can access the interactive API documentation:
*   **URL**: `http://localhost:8080/swagger-ui/index.html`

---

## 🧪 Testing & Code Standard

*   **Run Unit Tests**: `./mvnw test`
*   **Format Code (Google Style)**:
    ```bash
    ./mvnw spotless:apply
    ```

---

## 👤 Credits & License

Developed by Braden Nguyen and team.
For inquiries, please contact: teamprojects.dev@gmail.com
