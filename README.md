# Devices API

A robust REST API for managing device resources with comprehensive CRUD operations, business rule validations, and production-ready features. Built as a technical assessment demonstrating senior-level Java/Spring Boot development skills.

## 🎯 Project Overview

This application provides a complete solution for device management, implementing all required functionalities with clean architecture, comprehensive testing, and containerized deployment. The API enforces business rules around device states and modifications, ensuring data integrity throughout the device lifecycle.

## ✨ Features

### Core Functionality
- **Create devices** with name, brand, and initial state
- **Retrieve devices** individually, in bulk, or filtered by brand/state
- **Update devices** with full or partial modifications
- **Delete devices** with proper validation
- **State management** for device availability (available, in-use, inactive)

### Business Rules
- Creation timestamp is immutable and automatically set
- Name and brand cannot be modified when device is in use
- In-use devices cannot be deleted
- Optimistic locking prevents concurrent update conflicts
- Input validation for all requests

### Technical Features
- RESTful API design with proper HTTP semantics
- Interactive API documentation with Swagger/OpenAPI
- Database migrations with Flyway
- Structured logging with Logback
- Health checks and metrics via Actuator
- Docker containerization for easy deployment

## 🛠️ Technology Stack

| Category | Technology |
|----------|-----------|
| **Language** | Java 21 |
| **Framework** | Spring Boot 3.3.5 |
| **Build Tool** | Gradle 8+ |
| **Database** | PostgreSQL 16 |
| **ORM** | Spring Data JPA / Hibernate |
| **Migrations** | Flyway |
| **Mapping** | MapStruct |
| **Documentation** | SpringDoc OpenAPI 3 |
| **Testing** | JUnit 5, Mockito, H2 |
| **Containerization** | Docker, Docker Compose |
| **Utilities** | Lombok |

## 📋 Prerequisites

- **Java 21** or higher
- **Docker** and **Docker Compose**
- **Git**

## 🚀 Getting Started

### Clone the Repository

git clone <repository-url>
cd devices-api


### Run with Docker Compose (Recommended)

This starts both the application and PostgreSQL database:

docker-compose up --build


The API will be available at `http://localhost:8080`

### Run Locally (Manual Setup)

If you prefer to run without Docker:

Ensure PostgreSQL is running locally
Set environment variables

export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/devices_db
export POSTGRES_USER=devices_user
export POSTGRES_PASSWORD=devices_password
Build and run

./gradlew bootRun


## 📚 API Documentation

Once running, access the interactive documentation:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

### Quick API Reference

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/v1/devices` | Create a new device |
| `GET` | `/api/v1/devices` | Get all devices |
| `GET` | `/api/v1/devices/{id}` | Get device by ID |
| `GET` | `/api/v1/devices/brand/{brand}` | Get devices by brand |
| `GET` | `/api/v1/devices/state/{state}` | Get devices by state |
| `PUT` | `/api/v1/devices/{id}` | Fully update device |
| `PATCH` | `/api/v1/devices/{id}` | Partially update device |
| `DELETE` | `/api/v1/devices/{id}` | Delete device |

### Example Requests

#### Create a Device

curl -X POST http://localhost:8080/api/v1/devices
-H "Content-Type: application/json"
-d '{
"name": "iPhone 15 Pro",
"brand": "Apple",
"state": "available"
}'

#### Get All Devices

curl http://localhost:8080/api/v1/devices


#### Get Devices by Brand

curl http://localhost:8080/api/v1/devices/brand/Apple


#### Update Device State

curl -X PATCH http://localhost:8080/api/v1/devices/{id}
-H "Content-Type: application/json"
-d '{
"state": "in-use"
}'


#### Delete Device

curl -X DELETE http://localhost:8080/api/v1/devices/{id}

## 🧪 Testing

### Run All Tests

./gradlew test

### Generate Coverage Report

./gradlew test jacocoTestReport

View the report at `build/reports/jacoco/test/html/index.html`

### Test Structure

- **Unit Tests**: Service layer with Mockito mocks
- **Integration Tests**: Full Spring context with H2 in-memory database
- **Coverage**: 70%+ code coverage across all layers

## 🏗️ Architecture

### Design Pattern: Layered Architecture

- Controller Layer │ ← REST endpoints, DTOs 
- Service Layer │ ← Business logic, validation
- Repository Layer │ ← Data access, JPA
- Database (PostgreSQL)

### Key Design Decisions

**Layered Architecture**
- Chosen for its simplicity and clarity
- Each layer has well-defined responsibilities
- Easy to test and maintain
- Appropriate for the project scope

**MapStruct for Mapping**
- Compile-time code generation
- Type-safe with zero runtime overhead
- Cleaner than manual mapping

**PostgreSQL Database**
- ACID compliance ensures data integrity
- Native UUID support
- Production-grade reliability

**Docker Containerization**
- Consistent environment across development and production
- Easy deployment and scaling
- Isolated dependencies

## 🔒 Business Rules Implementation

### Immutable Creation Time
- Set automatically via `@CreatedDate`
- Field marked as `updatable = false` in JPA

### In-Use Device Restrictions
- Service layer validates state before name/brand updates
- Prevents deletion when state is `IN_USE`
- Returns HTTP 409 Conflict with descriptive error

### Optimistic Locking
- `@Version` field prevents lost updates
- Automatic conflict detection on concurrent modifications

## 🔍 Monitoring & Observability

### Health Checks

curl http://localhost:8080/actuator/health

### Application Metrics

curl http://localhost:8080/actuator/metrics


### Logs

Logs are written to both console and file:
- Console: Colorized output for development
- File: `logs/devices-api.log` with daily rotation

## 🐳 Docker Configuration

### Services

- **postgres**: PostgreSQL 16 Alpine
- **app**: Spring Boot application

### Volumes

- `postgres_data`: Persistent database storage

### Networks

- `devices-network`: Bridge network for service communication

### Commands

Start services

docker-compose up -d
View logs

docker-compose logs -f app
Stop services

docker-compose down
Remove volumes (data)

docker-compose down -v

## 🔮 Future Improvements

### Technical Enhancements
- Implement caching with Redis for read-heavy operations
- Add pagination and sorting for list endpoints
- Implement request rate limiting
- Add authentication/authorization with JWT
- Introduce event-driven architecture for audit logging

### Observability
- Integrate Prometheus for metrics collection
- Add distributed tracing with Zipkin
- Centralized logging with ELK stack
- Custom business metrics dashboard

### DevOps
- CI/CD pipeline with GitHub Actions
- Kubernetes deployment manifests
- Infrastructure as Code with Terraform
- Automated performance testing

### Features
- Soft delete with audit trail
- Device assignment to users/departments
- Bulk operations support
- Advanced search with multiple filters
- Export data in multiple formats

## 🤝 Development Guidelines

### Code Style
- Follow standard Java conventions
- Use Lombok to reduce boilerplate
- Comprehensive JavaDoc for public APIs
- Meaningful commit messages

### Testing Standards
- Minimum 70% code coverage
- Test business rules thoroughly
- Use meaningful test names
- Arrange-Act-Assert pattern

### Git Workflow
- Feature branches for new development
- Descriptive commit messages
- Pull requests for code review

## 📝 License

This project is licensed under the Apache License 2.0.

## 👨‍💻 Author

Developed as a technical assessment demonstrating enterprise-level Java development capabilities.

---

**Note**: This project was built following industry best practices and senior-level engineering standards, including clean architecture, comprehensive testing, proper error handling, and production-ready configurations.
