# Banking Application - Hands-On Activities Guide

## 🎓 Learnlytica Training - Practical Exercises

This guide provides structured hands-on activities for trainees to practice and master full-stack development concepts using the Banking Application.

---

## 📚 Table of Contents

1. [Backend Development Activities](#backend-development-activities)
2. [Frontend Development Activities](#frontend-development-activities)
3. [Database Management Activities](#database-management-activities)
4. [DevOps & CI/CD Activities](#devops--cicd-activities)
5. [Integration Activities](#integration-activities)
6. [Advanced Challenges](#advanced-challenges)

---

## 🔧 Backend Development Activities

### Activity 1: Understanding the Project Structure (Day 1)
**Duration**: 60 minutes  
**Objective**: Familiarize yourself with the Spring Boot project structure

**Tasks**:
1. Navigate through the project structure
2. Identify the main components:
   - Controllers
   - Services
   - Repositories
   - Entities
   - DTOs
3. Understand the dependency injection pattern
4. Review the `application.properties` file

**Deliverable**: Document the purpose of each package and class

---

### Activity 2: Create a New Entity (Day 2)
**Duration**: 90 minutes  
**Objective**: Add a "Beneficiary" feature for saved transfer recipients

**Tasks**:
1. Create `Beneficiary` entity class with fields:
   - beneficiaryId
   - userId
   - accountNumber
   - beneficiaryName
   - nickname
2. Create `BeneficiaryRepository` interface
3. Create `BeneficiaryService` with CRUD operations
4. Create `BeneficiaryController` with REST endpoints
5. Test using Postman or curl

**Deliverable**: Working REST API for beneficiary management

---

### Activity 3: Implement Complex Business Logic (Day 3)
**Duration**: 120 minutes  
**Objective**: Add account statement generation feature

**Tasks**:
1. Create `StatementService` class
2. Implement methods:
   - Generate monthly statement
   - Calculate interest earned
   - Identify top 5 transactions
   - Export to PDF
3. Add REST endpoint `/api/statements/account/{accountId}`
4. Handle edge cases (no transactions, date ranges)

**Deliverable**: Working statement generation API

---

### Activity 4: Add Input Validation (Day 4)
**Duration**: 60 minutes  
**Objective**: Enhance data validation using Bean Validation

**Tasks**:
1. Add validation annotations to DTOs:
   - `@NotNull`, `@NotBlank`
   - `@Email`, `@Pattern`
   - `@Min`, `@Max`
   - Custom validation annotations
2. Create custom validator for account numbers
3. Test validation with invalid inputs
4. Verify error messages in responses

**Deliverable**: Comprehensive input validation

---

### Activity 5: Exception Handling (Day 5)
**Duration**: 90 minutes  
**Objective**: Implement robust exception handling

**Tasks**:
1. Create custom exception classes:
   - `InsufficientBalanceException`
   - `InvalidAccountException`
   - `TransactionLimitExceededException`
2. Update `GlobalExceptionHandler`
3. Add meaningful error messages
4. Test each exception scenario

**Deliverable**: Professional error handling system

---

## 🎨 Frontend Development Activities

### Activity 6: Component Development (Day 6)
**Duration**: 120 minutes  
**Objective**: Create a new "Account Details" component

**Tasks**:
1. Generate new component: `ng generate component account-details`
2. Design the UI to display:
   - Account information
   - Current balance
   - Recent transactions
   - Quick actions (deposit, withdraw)
3. Implement routing
4. Style with CSS

**Deliverable**: Functional account details page

---

### Activity 7: Service Integration (Day 7)
**Duration**: 90 minutes  
**Objective**: Connect components to backend services

**Tasks**:
1. Inject `AccountService` into components
2. Implement data fetching with observables
3. Handle loading states
4. Implement error handling
5. Add retry logic for failed requests

**Deliverable**: Fully integrated components with backend

---

### Activity 8: Forms and Validation (Day 8)
**Duration**: 120 minutes  
**Objective**: Create reactive forms with validation

**Tasks**:
1. Create a "Transfer Money" form with:
   - Source account dropdown
   - Destination account input
   - Amount input
   - Description textarea
2. Add validators:
   - Required fields
   - Minimum/maximum amount
   - Account number format
3. Show validation errors
4. Disable submit until form is valid

**Deliverable**: Professional transfer form with validation

---

### Activity 9: Routing and Navigation (Day 9)
**Duration**: 60 minutes  
**Objective**: Implement application routing

**Tasks**:
1. Configure routes for:
   - Dashboard
   - Accounts list
   - Account details
   - Transactions
   - Transfer money
2. Add navigation menu
3. Implement route guards
4. Add lazy loading

**Deliverable**: Complete navigation system

---

### Activity 10: State Management (Day 10)
**Duration**: 90 minutes  
**Objective**: Implement simple state management

**Tasks**:
1. Create a shared service for:
   - Current user
   - Selected account
   - Recent transactions
2. Use BehaviorSubject for state
3. Subscribe to state changes in components
4. Update UI reactively

**Deliverable**: Reactive state management

---

## 💾 Database Management Activities

### Activity 11: Complex Queries (Day 11)
**Duration**: 90 minutes  
**Objective**: Write advanced SQL and JPQL queries

**Tasks**:
1. Find top 10 accounts by balance
2. Calculate average transaction amount per month
3. Identify dormant accounts (no transactions in 6 months)
4. Generate transaction summary report
5. Implement pagination for large result sets

**Deliverable**: Optimized database queries

---

### Activity 12: Database Optimization (Day 12)
**Duration**: 120 minutes  
**Objective**: Optimize database performance

**Tasks**:
1. Analyze slow queries using `EXPLAIN`
2. Add appropriate indexes
3. Optimize N+1 queries with JOIN FETCH
4. Implement database connection pooling
5. Add query result caching

**Deliverable**: Performance improvement report

---

### Activity 13: Data Migration (Day 13)
**Duration**: 90 minutes  
**Objective**: Create and execute database migrations

**Tasks**:
1. Create Flyway migration scripts
2. Add new column to accounts table
3. Migrate existing data
4. Test rollback scenarios
5. Document migration process

**Deliverable**: Version-controlled database schema

---

## 🐳 DevOps & CI/CD Activities

### Activity 14: Containerization (Day 14)
**Duration**: 120 minutes  
**Objective**: Containerize the application

**Tasks**:
1. Write Dockerfile for backend
2. Write Dockerfile for frontend
3. Optimize image sizes (multi-stage builds)
4. Test containers locally
5. Push to Docker Hub

**Deliverable**: Production-ready Docker images

---

### Activity 15: Docker Compose (Day 15)
**Duration**: 90 minutes  
**Objective**: Orchestrate multi-container application

**Tasks**:
1. Update docker-compose.yml
2. Add health checks
3. Configure volumes for data persistence
4. Set up networks
5. Test full stack deployment

**Deliverable**: Complete docker-compose configuration

---

### Activity 16: CI/CD Pipeline (Day 16)
**Duration**: 120 minutes  
**Objective**: Set up automated pipeline

**Tasks**:
1. Configure Jenkins job
2. Add build stages:
   - Checkout
   - Compile
   - Test
   - Package
   - Deploy
3. Integrate code quality tools
4. Set up notifications
5. Test pipeline execution

**Deliverable**: Automated CI/CD pipeline

---

## 🔗 Integration Activities

### Activity 17: API Testing (Day 17)
**Duration**: 90 minutes  
**Objective**: Write integration tests

**Tasks**:
1. Set up test database
2. Write integration tests for:
   - Account creation
   - Deposit transaction
   - Withdrawal transaction
   - Fund transfer
3. Use TestRestTemplate or MockMvc
4. Test happy paths and edge cases

**Deliverable**: Comprehensive integration test suite

---

### Activity 18: End-to-End Testing (Day 18)
**Duration**: 120 minutes  
**Objective**: Implement E2E tests for frontend

**Tasks**:
1. Set up Protractor or Cypress
2. Write E2E tests for:
   - Login flow
   - Account selection
   - Transaction operations
   - Navigation
3. Run tests in CI pipeline

**Deliverable**: Automated E2E test suite

---

## 🚀 Advanced Challenges

### Challenge 1: Implement Authentication
**Duration**: 180 minutes  
**Difficulty**: Advanced

**Tasks**:
1. Implement JWT-based authentication
2. Create login/register endpoints
3. Add JWT token generation
4. Implement security filters
5. Protect endpoints
6. Add frontend auth guard
7. Store tokens securely

---

### Challenge 2: Add Kafka Integration
**Duration**: 240 minutes  
**Difficulty**: Advanced

**Tasks**:
1. Set up Kafka broker
2. Create topics for:
   - Transaction events
   - Account events
3. Implement event producers
4. Create event consumers
5. Add event-driven notifications

---

### Challenge 3: Implement Monitoring
**Duration**: 180 minutes  
**Difficulty**: Intermediate

**Tasks**:
1. Add Spring Boot Actuator
2. Integrate Prometheus
3. Set up Grafana dashboards
4. Add custom metrics
5. Configure alerts

---

### Challenge 4: Microservices Architecture
**Duration**: 360 minutes  
**Difficulty**: Expert

**Tasks**:
1. Split application into microservices:
   - Account Service
   - Transaction Service
   - User Service
2. Implement service discovery
3. Add API Gateway
4. Implement inter-service communication
5. Handle distributed transactions

---

## 📊 Assessment Criteria

Each activity will be assessed on:

1. **Functionality** (40%)
   - Does it work as expected?
   - Are all requirements met?

2. **Code Quality** (30%)
   - Clean code principles
   - Proper naming conventions
   - Code organization

3. **Testing** (15%)
   - Unit tests
   - Integration tests
   - Edge case handling

4. **Documentation** (15%)
   - Code comments
   - README updates
   - API documentation

---

## 🎯 Learning Outcomes

By completing these activities, trainees will:

✅ Master Spring Boot application development  
✅ Build professional Angular applications  
✅ Design and optimize databases  
✅ Implement CI/CD pipelines  
✅ Containerize applications  
✅ Write comprehensive tests  
✅ Follow industry best practices  
✅ Work with modern development tools  

---

## 📝 Submission Guidelines

1. Create a Git branch for each activity
2. Commit regularly with meaningful messages
3. Write unit tests for new code
4. Update documentation
5. Create pull request for review
6. Address review comments

---

## 💡 Tips for Success

- Start with understanding before coding
- Break down problems into smaller tasks
- Test incrementally
- Ask questions when stuck
- Review others' code
- Keep learning and experimenting

---

**Happy Coding! 🚀**

*Learnlytica Academy - Empowering Developers*
