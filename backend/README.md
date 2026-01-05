# Banking Backend - Spring Boot Application

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.9+
- PostgreSQL 15+

### Setup Database
```bash
createdb banking_db
psql -d banking_db -f ../database/schema.sql
```

### Run Application
```bash
mvn clean install
mvn spring-boot:run
```

Application will start at: http://localhost:8080

### Run Tests
```bash
mvn test
```

### Build JAR
```bash
mvn clean package
java -jar target/banking-application-1.0.0.jar
```

## Project Structure

```
src/main/java/com/learnlytica/banking/
├── BankingApplication.java              # Main class
├── config/
│   └── GlobalExceptionHandler.java      # Exception handling
├── controller/
│   ├── AccountController.java           # Account REST endpoints
│   └── TransactionController.java       # Transaction REST endpoints
├── dto/
│   └── BankingDTOs.java                # Request/Response objects
├── entity/
│   ├── User.java                        # User entity
│   ├── Account.java                     # Account entity
│   └── Transaction.java                 # Transaction entity
├── repository/
│   ├── UserRepository.java              # User data access
│   ├── AccountRepository.java           # Account data access
│   └── TransactionRepository.java       # Transaction data access
├── service/
│   ├── AccountService.java              # Account business logic
│   └── TransactionService.java          # Transaction business logic
└── exception/
    └── BankingExceptions.java           # Custom exceptions
```

## API Endpoints

### Accounts
- `POST /api/accounts` - Create account
- `GET /api/accounts` - Get all accounts
- `GET /api/accounts/{id}` - Get account by ID
- `GET /api/accounts/user/{userId}` - Get user accounts
- `GET /api/accounts/number/{accountNumber}` - Get by account number
- `PUT /api/accounts/{id}/status` - Update account status
- `GET /api/accounts/{id}/balance` - Get account balance

### Transactions
- `POST /api/transactions/deposit` - Deposit funds
- `POST /api/transactions/withdraw` - Withdraw funds
- `POST /api/transactions/transfer` - Transfer funds
- `GET /api/transactions/{id}` - Get transaction by ID
- `GET /api/transactions/reference/{ref}` - Get by reference
- `GET /api/transactions/account/{accountId}` - Get account transactions

## API Documentation

Swagger UI: http://localhost:8080/api/swagger-ui.html
OpenAPI JSON: http://localhost:8080/api/api-docs

## Configuration

Edit `src/main/resources/application.properties`:

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/banking_db
spring.datasource.username=banking_user
spring.datasource.password=banking_password_2026

# JPA
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
```

## Monitoring

Health Check: http://localhost:8080/api/actuator/health
Metrics: http://localhost:8080/api/actuator/metrics

## Testing

```bash
# Unit tests
mvn test

# Integration tests
mvn verify

# With coverage
mvn clean test jacoco:report
```

## Security

- Input validation on all endpoints
- SQL injection prevention
- Error message sanitization
- CORS configured

## Technologies

- Spring Boot 3.2.1
- Spring Data JPA
- Spring Security
- PostgreSQL
- Lombok
- Swagger/OpenAPI
- Spring Boot Actuator
