# Quick Start Guide - Banking Application

## 🚀 Get Started in 5 Minutes!

This guide will help you get the banking application running quickly.

---

## Prerequisites

✅ Java 17 or higher  
✅ Node.js 18 or higher  
✅ PostgreSQL 15 or higher  
✅ Docker & Docker Compose (recommended)  
✅ Maven 3.9 or higher  

---

## Option 1: Docker (Recommended - Fastest)

### 1. Navigate to Docker Directory
```bash
cd banking-app/docker
```

### 2. Start All Services
```bash
docker-compose up -d
```

### 3. Access the Application
- **Frontend**: http://localhost:4200
- **Backend API**: http://localhost:8080/api
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html

### 4. Stop Services
```bash
docker-compose down
```

---

## Option 2: Manual Setup

### Step 1: Database Setup

```bash
# Create database
psql -U postgres
CREATE DATABASE banking_db;
CREATE USER banking_user WITH PASSWORD 'banking_password_2026';
GRANT ALL PRIVILEGES ON DATABASE banking_db TO banking_user;
\q

# Initialize schema
psql -U banking_user -d banking_db -f database/schema.sql
```

### Step 2: Backend Setup

```bash
# Navigate to backend
cd banking-app/backend

# Install dependencies and run
mvn clean install
mvn spring-boot:run
```

Backend will start on: http://localhost:8080

### Step 3: Frontend Setup

```bash
# Navigate to frontend (in new terminal)
cd banking-app/frontend

# Install dependencies
npm install

# Start development server
npm start
```

Frontend will start on: http://localhost:4200

---

## 🎯 Testing the Application

### Using Sample Data

The database comes with pre-populated sample data:

**Sample Users:**
- Username: `john.doe` | Password: `password123`
- Username: `jane.smith` | Password: `password123`
- Username: `bob.wilson` | Password: `password123`

**Sample Accounts:**
- John Doe: `ACC1001234567890` (Savings - ₹50,000)
- John Doe: `ACC1001234567891` (Current - ₹150,000)
- Jane Smith: `ACC1002234567890` (Savings - ₹75,000)
- Bob Wilson: `ACC1003234567890` (Savings - ₹100,000)

### Testing API Endpoints

#### Using cURL

**Get All Accounts:**
```bash
curl http://localhost:8080/api/accounts
```

**Deposit Money:**
```bash
curl -X POST http://localhost:8080/api/transactions/deposit \
  -H "Content-Type: application/json" \
  -d '{
    "accountId": 1,
    "amount": 1000,
    "description": "Test deposit"
  }'
```

**Transfer Money:**
```bash
curl -X POST http://localhost:8080/api/transactions/transfer \
  -H "Content-Type: application/json" \
  -d '{
    "fromAccountId": 1,
    "toAccountNumber": "ACC1002234567890",
    "amount": 500,
    "description": "Test transfer"
  }'
```

#### Using Swagger UI

1. Open http://localhost:8080/api/swagger-ui.html
2. Try out different endpoints
3. See request/response formats

---

## 📊 Viewing Data

### Database Access

```bash
psql -U banking_user -d banking_db

# View accounts
SELECT * FROM accounts;

# View transactions
SELECT * FROM transactions ORDER BY transaction_date DESC LIMIT 10;

# View account summary
SELECT * FROM account_summary;
```

---

## 🔍 Monitoring

### Application Health
```bash
curl http://localhost:8080/api/actuator/health
```

### Application Metrics
```bash
curl http://localhost:8080/api/actuator/metrics
```

### View Logs
```bash
# Backend logs
tail -f backend/logs/banking-app.log

# Docker logs
docker-compose logs -f backend
docker-compose logs -f frontend
```

---

## 🛠 Troubleshooting

### Port Already in Use

If ports are already in use, you can change them:

**Backend** (application.properties):
```properties
server.port=8081
```

**Frontend** (package.json):
```json
"start": "ng serve --port 4201"
```

### Database Connection Issues

Check if PostgreSQL is running:
```bash
# Linux/Mac
sudo systemctl status postgresql

# Windows
# Check Services panel
```

Update connection settings in `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/banking_db
spring.datasource.username=banking_user
spring.datasource.password=banking_password_2026
```

### Docker Issues

**Reset Everything:**
```bash
docker-compose down -v
docker-compose up -d
```

**View Container Logs:**
```bash
docker-compose logs backend
docker-compose logs postgres
```

---

## 📚 Next Steps

1. ✅ Explore the codebase structure
2. ✅ Read `README.md` for detailed documentation
3. ✅ Check `HANDS_ON_ACTIVITIES.md` for training exercises
4. ✅ Review `HOW_TO_READ_CODE.md` to understand the code
5. ✅ Try adding new features
6. ✅ Write tests for your changes

---

## 🎓 Learning Resources

### In This Project
- `README.md` - Complete project documentation
- `HANDS_ON_ACTIVITIES.md` - 18+ training exercises
- `HOW_TO_READ_CODE.md` - Code reading guide
- `database/schema.sql` - Database structure
- `cicd/Jenkinsfile` - CI/CD pipeline

### API Documentation
- Swagger UI: http://localhost:8080/api/swagger-ui.html
- Actuator: http://localhost:8080/api/actuator

---

## 💡 Quick Commands Reference

### Docker
```bash
# Start services
docker-compose up -d

# Stop services
docker-compose down

# View logs
docker-compose logs -f

# Restart a service
docker-compose restart backend
```

### Maven
```bash
# Clean and build
mvn clean install

# Run tests
mvn test

# Run application
mvn spring-boot:run

# Package JAR
mvn package
```

### npm
```bash
# Install dependencies
npm install

# Start dev server
npm start

# Build for production
npm run build

# Run tests
npm test
```

---

## 🆘 Getting Help

If you encounter issues:

1. Check the logs
2. Review error messages
3. Consult the README
4. Search for similar issues
5. Ask your trainer/mentor

---

## ✅ Success Checklist

- [ ] Database is running
- [ ] Backend starts without errors
- [ ] Frontend loads successfully
- [ ] Can view accounts on dashboard
- [ ] Can perform deposit transaction
- [ ] Can perform withdrawal transaction
- [ ] Can transfer money between accounts
- [ ] Swagger UI is accessible
- [ ] Docker containers are healthy (if using Docker)

---

**You're all set! Happy coding! 🚀**

*Learnlytica Academy - Your Partner in Talent Development*
