# Banking Application - Full Stack Enterprise Development

## 🏦 Learnlytica Training Demo Project

A comprehensive banking application demonstrating enterprise-grade full-stack development with modern technologies including Java Spring Boot, Angular, PostgreSQL, Docker, Kubernetes, and CI/CD pipelines.

## 📋 Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Technology Stack](#technology-stack)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Database Schema](#database-schema)
- [CI/CD Pipeline](#cicd-pipeline)
- [Testing](#testing)
- [Monitoring](#monitoring)
- [Project Structure](#project-structure)
- [Contributing](#contributing)

## 🎯 Overview

This banking application is a complete, production-ready system built to demonstrate enterprise development best practices. It includes:

- **Backend**: RESTful API built with Spring Boot 3.x
- **Frontend**: Modern responsive UI built with Angular 17
- **Database**: PostgreSQL 15 with optimized schema
- **Containerization**: Docker & Docker Compose
- **CI/CD**: Jenkins pipeline with automated testing
- **Security**: JWT authentication, input validation, SQL injection prevention
- **Monitoring**: Actuator, Prometheus, Grafana integration
- **Event-Driven**: Optional Kafka integration for real-time events

## 🏗 Architecture

```
┌─────────────┐      ┌──────────────┐      ┌──────────────┐
│   Angular   │ ───▶ │ Spring Boot  │ ───▶ │  PostgreSQL  │
│   Frontend  │      │   Backend    │      │   Database   │
└─────────────┘      └──────────────┘      └──────────────┘
       │                     │                      │
       │                     ▼                      │
       │              ┌──────────────┐              │
       │              │    Kafka     │              │
       │              │  (Optional)  │              │
       │              └──────────────┘              │
       │                                            │
       └────────────────── Docker ──────────────────┘
```

## 💻 Technology Stack

### Backend
- **Java 17** - Programming Language
- **Spring Boot 3.2.1** - Application Framework
- **Spring Data JPA** - Data Access Layer
- **Spring Security** - Authentication & Authorization
- **JWT** - Token-based Authentication
- **PostgreSQL** - Primary Database
- **Hibernate** - ORM Framework
- **Maven** - Build Tool
- **Lombok** - Code Generation
- **Swagger/OpenAPI** - API Documentation

### Frontend
- **Angular 17** - Frontend Framework
- **TypeScript** - Programming Language
- **RxJS** - Reactive Programming
- **HTML5/CSS3** - Markup & Styling
- **npm** - Package Manager

### DevOps & Infrastructure
- **Docker** - Containerization
- **Docker Compose** - Multi-container orchestration
- **Kubernetes** - Container Orchestration (production)
- **Jenkins** - CI/CD Pipeline
- **Prometheus** - Metrics Collection
- **Grafana** - Monitoring & Visualization
- **Apache Kafka** - Event Streaming (optional)

## ✨ Features

### Core Banking Features
- ✅ **Account Management**
  - Create multiple account types (Savings, Current, Fixed Deposit)
  - View account details and balance
  - Account status management (Active, Inactive, Frozen, Closed)

- ✅ **Transaction Operations**
  - Deposit funds
  - Withdraw funds with balance validation
  - Transfer funds between accounts
  - Real-time balance updates

- ✅ **Transaction History**
  - View all transactions for an account
  - Filter by date range
  - Transaction status tracking
  - Unique reference numbers for all transactions

- ✅ **User Management**
  - User registration and authentication
  - Profile management
  - Multiple accounts per user

### Technical Features
- ✅ RESTful API Design
- ✅ JWT-based Authentication
- ✅ Input Validation
- ✅ Error Handling & Custom Exceptions
- ✅ Database Transactions (ACID compliance)
- ✅ Optimistic Locking
- ✅ Comprehensive Logging
- ✅ API Documentation (Swagger)
- ✅ Health Checks
- ✅ Metrics & Monitoring

## 📦 Prerequisites

### Required Software
- **Java 17+** - [Download](https://adoptium.net/)
- **Node.js 18+** - [Download](https://nodejs.org/)
- **PostgreSQL 15+** - [Download](https://www.postgresql.org/download/)
- **Maven 3.9+** - [Download](https://maven.apache.org/download.cgi)
- **Docker & Docker Compose** - [Download](https://www.docker.com/products/docker-desktop)

### Optional
- **Jenkins** - For CI/CD pipeline
- **Kubernetes** - For production deployment
- **Kafka** - For event-driven architecture

## 🚀 Installation

### 1. Clone the Repository
```bash
git clone https://github.com/learnlytica/banking-application.git
cd banking-application
```

### 2. Database Setup

#### Manual Setup
```bash
# Create database and user
psql -U postgres
CREATE DATABASE banking_db;
CREATE USER banking_user WITH PASSWORD 'banking_password_2026';
GRANT ALL PRIVILEGES ON DATABASE banking_db TO banking_user;
\q

# Initialize schema
psql -U banking_user -d banking_db -f database/schema.sql
```

#### Docker Setup (Recommended)
```bash
cd docker
docker-compose up -d postgres
```

### 3. Backend Setup

```bash
cd backend

# Install dependencies and build
mvn clean install

# Run tests
mvn test

# Run the application
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 4. Frontend Setup

```bash
cd frontend

# Install dependencies
npm install

# Run development server
npm start
```

The frontend will start on `http://localhost:4200`

## 🐳 Running with Docker

### Using Docker Compose (Recommended)

```bash
cd docker

# Start all services
docker-compose up -d

# View logs
docker-compose logs -f

# Stop all services
docker-compose down

# Stop and remove volumes
docker-compose down -v
```

### With Kafka (Event-Driven)
```bash
docker-compose --profile kafka up -d
```

### With Monitoring (Prometheus & Grafana)
```bash
docker-compose --profile monitoring up -d
```

Access the services:
- **Frontend**: http://localhost:4200
- **Backend API**: http://localhost:8080/api
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **Grafana**: http://localhost:3000 (admin/admin)
- **Prometheus**: http://localhost:9090

## 📚 API Documentation

### Authentication Endpoints
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login
- `POST /api/auth/refresh` - Refresh JWT token

### Account Endpoints
- `POST /api/accounts` - Create new account
- `GET /api/accounts` - Get all accounts
- `GET /api/accounts/{id}` - Get account by ID
- `GET /api/accounts/user/{userId}` - Get accounts by user
- `GET /api/accounts/number/{accountNumber}` - Get account by number
- `PUT /api/accounts/{id}/status` - Update account status
- `GET /api/accounts/{id}/balance` - Get account balance

### Transaction Endpoints
- `POST /api/transactions/deposit` - Deposit funds
- `POST /api/transactions/withdraw` - Withdraw funds
- `POST /api/transactions/transfer` - Transfer funds
- `GET /api/transactions/{id}` - Get transaction by ID
- `GET /api/transactions/reference/{ref}` - Get by reference number
- `GET /api/transactions/account/{accountId}` - Get account transactions
- `GET /api/transactions/account/{accountId}/date-range` - Filter by date

### Interactive API Documentation
Visit `http://localhost:8080/api/swagger-ui.html` for interactive API documentation.

## 🗄 Database Schema

### Main Tables
- **users** - User account information
- **accounts** - Bank accounts
- **transactions** - All financial transactions
- **audit_log** - System audit trail

### Key Features
- Foreign key constraints
- Indexes for performance
- Triggers for automatic timestamps
- Views for reporting
- Sample data included

## 🔄 CI/CD Pipeline

The Jenkins pipeline includes:

1. **Build Stage**
   - Maven compilation
   - npm build

2. **Test Stage**
   - Unit tests (Backend & Frontend)
   - Code coverage reports

3. **Code Quality**
   - SonarQube analysis
   - Checkstyle validation
   - ESLint checks

4. **Security**
   - Dependency vulnerability scanning
   - OWASP dependency check

5. **Docker Build**
   - Multi-stage Docker builds
   - Image optimization

6. **Deploy**
   - Staging deployment
   - Integration tests
   - Production deployment (with approval)

### Running the Pipeline
```bash
# Trigger Jenkins build
curl -X POST http://jenkins:8080/job/banking-app/build
```

## 🧪 Testing

### Backend Tests
```bash
cd backend

# Unit tests
mvn test

# Integration tests
mvn verify -P integration-tests

# Code coverage
mvn jacoco:report
```

### Frontend Tests
```bash
cd frontend

# Unit tests
npm test

# E2E tests
npm run e2e

# Code coverage
npm test -- --code-coverage
```

## 📊 Monitoring

### Application Metrics
- **Actuator Endpoints**: `http://localhost:8080/api/actuator`
- **Health Check**: `http://localhost:8080/api/actuator/health`
- **Metrics**: `http://localhost:8080/api/actuator/metrics`

### Prometheus
Access Prometheus at `http://localhost:9090` to query metrics

### Grafana
1. Access Grafana at `http://localhost:3000`
2. Login with `admin/admin`
3. Add Prometheus as data source
4. Import pre-built dashboards

## 📁 Project Structure

```
banking-application/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/learnlytica/banking/
│   │   │   │   ├── config/          # Configuration classes
│   │   │   │   ├── controller/      # REST controllers
│   │   │   │   ├── dto/             # Data Transfer Objects
│   │   │   │   ├── entity/          # JPA entities
│   │   │   │   ├── repository/      # Data repositories
│   │   │   │   ├── service/         # Business logic
│   │   │   │   ├── security/        # Security config
│   │   │   │   └── exception/       # Custom exceptions
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/                    # Test classes
│   └── pom.xml
├── frontend/
│   ├── src/
│   │   ├── app/
│   │   │   ├── components/          # Angular components
│   │   │   ├── services/            # API services
│   │   │   ├── models/              # TypeScript interfaces
│   │   │   └── guards/              # Route guards
│   │   └── assets/
│   └── package.json
├── database/
│   └── schema.sql                   # Database schema
├── docker/
│   ├── Dockerfile.backend
│   ├── Dockerfile.frontend
│   ├── docker-compose.yml
│   └── prometheus.yml
├── cicd/
│   └── Jenkinsfile                  # CI/CD pipeline
└── README.md
```

## 🤝 Contributing

This is a training demo project for Learnlytica Academy. For questions or improvements:

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

## 📞 Contact

For training inquiries or support:
- **Website**: https://www.learnlytica.com
- **Email**: training@learnlytica.com

## 📄 License

This project is part of Learnlytica's training curriculum.
© 2026 Learnlytica Academy. All rights reserved.

---

**Happy Learning! 🚀**
