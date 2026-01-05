# 🚀 HOW TO RUN - Banking Application

## Complete Step-by-Step Guide to Run the Application

---

## ⚡ OPTION 1: Quick Start with Docker (EASIEST - 2 Minutes)

### Prerequisites
- Docker Desktop installed
- Docker Compose installed

### Steps

1. **Navigate to docker directory**
```bash
cd banking-app/docker
```

2. **Start all services**
```bash
docker-compose up -d
```

3. **Wait 60 seconds for services to start, then access:**
   - **Frontend**: http://localhost:4200
   - **Backend API**: http://localhost:8080/api
   - **Swagger UI**: http://localhost:8080/api/swagger-ui.html

4. **Stop services when done:**
```bash
docker-compose down
```

---

## 💻 OPTION 2: Run Locally (Step by Step)

### Prerequisites Checklist

✅ **Java 17 or higher**
```bash
java -version
# Should show version 17 or higher
```

✅ **Maven 3.9+**
```bash
mvn -version
# Should show Maven version 3.9+
```

✅ **Node.js 18+**
```bash
node -version
# Should show v18.x or higher
```

✅ **PostgreSQL 15+**
```bash
psql --version
# Should show PostgreSQL 15 or higher
```

---

### STEP 1: Setup Database (5 minutes)

#### Windows:
```cmd
# Open Command Prompt as Administrator
# Start PostgreSQL service (if not running)
net start postgresql-x64-15

# Connect to PostgreSQL
psql -U postgres

# In psql prompt, run these commands:
CREATE DATABASE banking_db;
CREATE USER banking_user WITH PASSWORD 'banking_password_2026';
GRANT ALL PRIVILEGES ON DATABASE banking_db TO banking_user;
\q

# Initialize schema
cd banking-app\database
psql -U banking_user -d banking_db -f schema.sql
```

#### Linux/Mac:
```bash
# Start PostgreSQL (if not running)
sudo systemctl start postgresql
# OR on Mac: brew services start postgresql

# Connect to PostgreSQL
sudo -u postgres psql

# In psql prompt, run these commands:
CREATE DATABASE banking_db;
CREATE USER banking_user WITH PASSWORD 'banking_password_2026';
GRANT ALL PRIVILEGES ON DATABASE banking_db TO banking_user;
\q

# Initialize schema
cd banking-app/database
psql -U banking_user -d banking_db -f schema.sql
```

**Verify Database Setup:**
```bash
psql -U banking_user -d banking_db -c "SELECT * FROM users;"
# Should show 3 sample users
```

---

### STEP 2: Run Backend (Spring Boot) - 3 minutes

#### Open Terminal/Command Prompt #1

**Windows:**
```cmd
cd banking-app\backend
mvn clean install
mvn spring-boot:run
```

**Linux/Mac:**
```bash
cd banking-app/backend
mvn clean install
mvn spring-boot:run
```

**Wait for this message:**
```
===========================================
  Banking Application Started Successfully
  Swagger UI: http://localhost:8080/api/swagger-ui.html
===========================================
```

**Test Backend:**
Open browser: http://localhost:8080/api/accounts
- You should see JSON with account data

**Keep this terminal running!**

---

### STEP 3: Run Frontend (Angular) - 3 minutes

#### Open NEW Terminal/Command Prompt #2

**Windows:**
```cmd
cd banking-app\frontend
npm install
npm start
```

**Linux/Mac:**
```bash
cd banking-app/frontend
npm install
npm start
```

**Wait for this message:**
```
✔ Compiled successfully.
** Angular Live Development Server is listening on localhost:4200 **
```

**Access Application:**
Open browser: http://localhost:4200

**Keep this terminal running!**

---

## ✅ Verify Everything Works

### 1. Check Frontend
- Go to: http://localhost:4200
- You should see the Banking Dashboard
- Should display 4 sample accounts

### 2. Check Backend API
- Go to: http://localhost:8080/api/swagger-ui.html
- You should see the Swagger API documentation
- Try the `/api/accounts` endpoint

### 3. Test a Transaction
1. On the dashboard, select an account
2. In the "Deposit" section:
   - Enter amount: 1000
   - Enter description: "Test deposit"
   - Click "Deposit"
3. You should see success message
4. Balance should update

---

## 🎯 Sample Data to Test

### Sample Accounts:
- **ACC1001234567890** - John Doe - Savings - ₹50,000
- **ACC1001234567891** - John Doe - Current - ₹150,000
- **ACC1002234567890** - Jane Smith - Savings - ₹75,000
- **ACC1003234567890** - Bob Wilson - Savings - ₹100,000

### Test Operations:

**Deposit:**
```json
{
  "accountId": 1,
  "amount": 5000,
  "description": "Test deposit"
}
```

**Withdraw:**
```json
{
  "accountId": 1,
  "amount": 2000,
  "description": "Test withdrawal"
}
```

**Transfer:**
```json
{
  "fromAccountId": 1,
  "toAccountNumber": "ACC1002234567890",
  "amount": 1000,
  "description": "Test transfer"
}
```

---

## 🛠 Troubleshooting

### Issue: Port 8080 already in use

**Solution 1:** Stop other applications using port 8080

**Solution 2:** Change backend port
- Edit: `backend/src/main/resources/application.properties`
- Change: `server.port=8081`
- Restart backend

### Issue: Port 4200 already in use

**Solution:** Change Angular port
```bash
npm start -- --port 4201
```

### Issue: Cannot connect to database

**Check if PostgreSQL is running:**
```bash
# Windows
net start postgresql-x64-15

# Linux
sudo systemctl status postgresql

# Mac
brew services list
```

**Check connection details in application.properties:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/banking_db
spring.datasource.username=banking_user
spring.datasource.password=banking_password_2026
```

### Issue: Maven build fails

**Solution:**
```bash
# Clear Maven cache
mvn clean

# Try with skip tests
mvn clean install -DskipTests

# If still fails, delete and redownload dependencies
rm -rf ~/.m2/repository
mvn clean install
```

### Issue: npm install fails

**Solution:**
```bash
# Clear npm cache
npm cache clean --force

# Delete node_modules and package-lock.json
rm -rf node_modules package-lock.json

# Reinstall
npm install
```

### Issue: Backend starts but no data

**Reinitialize database:**
```bash
psql -U banking_user -d banking_db -f database/schema.sql
```

---

## 📊 Monitoring

### Check Application Health
```bash
curl http://localhost:8080/api/actuator/health
```

### View Backend Logs
- Logs are in: `backend/logs/banking-app.log`
- Or check console where backend is running

### View Database Data
```bash
psql -U banking_user -d banking_db

# List accounts
SELECT * FROM accounts;

# List recent transactions
SELECT * FROM transactions ORDER BY transaction_date DESC LIMIT 10;

# Exit
\q
```

---

## 🎓 Next Steps

1. ✅ Explore the dashboard
2. ✅ Try all transaction operations
3. ✅ Check Swagger UI for API documentation
4. ✅ Review the code structure
5. ✅ Try hands-on activities in HANDS_ON_ACTIVITIES.md
6. ✅ Read HOW_TO_READ_CODE.md

---

## 📞 Quick Commands Reference

### Stop Everything

**Backend:** Press `Ctrl+C` in backend terminal

**Frontend:** Press `Ctrl+C` in frontend terminal

**Database:**
```bash
# Windows
net stop postgresql-x64-15

# Linux
sudo systemctl stop postgresql
```

### Restart Everything

1. Stop all services (see above)
2. Start database
3. Start backend (wait for startup message)
4. Start frontend (wait for compilation)

---

## ✅ Success Checklist

- [ ] PostgreSQL is running
- [ ] Database `banking_db` exists
- [ ] Sample data is loaded (3 users, 4 accounts)
- [ ] Backend runs without errors
- [ ] Backend accessible at http://localhost:8080
- [ ] Swagger UI accessible
- [ ] Frontend runs without errors
- [ ] Frontend accessible at http://localhost:4200
- [ ] Dashboard displays accounts
- [ ] Can perform deposit transaction
- [ ] Can perform withdrawal transaction
- [ ] Can perform transfer transaction

---

## 🎉 You're All Set!

Your banking application is now running successfully!

**Enjoy exploring and learning! 🚀**

---

*For more details, see:*
- README.md - Complete documentation
- HANDS_ON_ACTIVITIES.md - Training exercises
- HOW_TO_READ_CODE.md - Code reading guide
