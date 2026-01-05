# 🏦 Banking Application - Complete Setup & Run Guide

## 📦 What You Have

A **complete, production-ready banking application** with:

✅ **Backend** - Spring Boot REST API (Java)
✅ **Frontend** - Angular Web Application (TypeScript)
✅ **Database** - PostgreSQL with sample data
✅ **Docker** - Containerized deployment
✅ **CI/CD** - Jenkins pipeline
✅ **Documentation** - Comprehensive guides

---

## 🚀 3 Ways to Run the Application

### Option 1: Docker (Easiest - Recommended)
**Time: 2 minutes | Skill: Beginner**

```bash
cd banking-app/docker
docker-compose up -d
```

Access:
- Frontend: http://localhost:4200
- Backend: http://localhost:8080/api
- Swagger: http://localhost:8080/api/swagger-ui.html

Stop:
```bash
docker-compose down
```

---

### Option 2: Automated Scripts
**Time: 5 minutes | Skill: Beginner**

#### Windows:
```cmd
cd banking-app
start-windows.bat
```

#### Linux/Mac:
```bash
cd banking-app
./start-linux-mac.sh
```

The scripts will:
1. Check PostgreSQL
2. Setup database
3. Start backend (new window)
4. Start frontend (new window)

---

### Option 3: Manual Setup
**Time: 10 minutes | Skill: Intermediate**

See detailed instructions in **HOW_TO_RUN.md**

---

## 📋 Prerequisites

### For Docker (Option 1):
- Docker Desktop
- Docker Compose

### For Local Run (Options 2 & 3):
- Java 17+
- Maven 3.9+
- Node.js 18+
- PostgreSQL 15+

---

## 📁 Project Structure

```
banking-app/
│
├── backend/                    # Spring Boot Application
│   ├── src/main/java/         # Java source code
│   ├── src/main/resources/    # Configuration files
│   ├── pom.xml                # Maven dependencies
│   └── README.md              # Backend guide
│
├── frontend/                   # Angular Application
│   ├── src/app/               # Angular source code
│   ├── angular.json           # Angular configuration
│   ├── package.json           # npm dependencies
│   └── README.md              # Frontend guide
│
├── database/                   # Database Scripts
│   └── schema.sql             # PostgreSQL schema + data
│
├── docker/                     # Docker Configuration
│   ├── Dockerfile.backend     # Backend container
│   ├── Dockerfile.frontend    # Frontend container
│   └── docker-compose.yml     # Multi-container setup
│
├── cicd/                       # CI/CD Pipeline
│   └── Jenkinsfile            # Jenkins configuration
│
├── Documentation/
│   ├── README.md              # Main documentation
│   ├── HOW_TO_RUN.md         # Detailed run guide
│   ├── QUICK_START.md         # Quick setup
│   ├── HANDS_ON_ACTIVITIES.md # Training exercises
│   ├── HOW_TO_READ_CODE.md    # Code reading guide
│   └── PROJECT_OVERVIEW.md    # Project summary
│
├── start-windows.bat          # Windows auto-start
└── start-linux-mac.sh         # Linux/Mac auto-start
```

---

## 🎯 Quick Verification

### 1. Check Backend is Running
```bash
curl http://localhost:8080/api/accounts
```
Should return JSON with account data.

### 2. Check Frontend is Running
Open browser: http://localhost:4200
Should show Banking Dashboard.

### 3. Test a Transaction
1. Select an account on dashboard
2. Enter deposit amount: 1000
3. Click "Deposit"
4. Should see success message

---

## 📊 Sample Data

The database comes pre-loaded with:

**Users:**
- john.doe (3 accounts)
- jane.smith (1 account)
- bob.wilson (1 account)

**Accounts:**
| Account Number | Owner | Type | Balance |
|----------------|-------|------|---------|
| ACC1001234567890 | John Doe | Savings | ₹50,000 |
| ACC1001234567891 | John Doe | Current | ₹150,000 |
| ACC1002234567890 | Jane Smith | Savings | ₹75,000 |
| ACC1003234567890 | Bob Wilson | Savings | ₹100,000 |

---

## 🔧 Troubleshooting

### Port Already in Use

**Backend (8080):**
Edit `backend/src/main/resources/application.properties`:
```properties
server.port=8081
```

**Frontend (4200):**
```bash
npm start -- --port 4201
```

### Database Connection Error

Check if PostgreSQL is running:
```bash
# Windows
net start postgresql-x64-15

# Linux
sudo systemctl status postgresql

# Mac
brew services list
```

### Maven Build Fails

```bash
mvn clean install -DskipTests
```

### npm Install Fails

```bash
npm cache clean --force
rm -rf node_modules package-lock.json
npm install
```

---

## 📖 Documentation Guide

| File | Purpose | When to Read |
|------|---------|--------------|
| **README.md** | Complete project documentation | First time setup |
| **HOW_TO_RUN.md** | Detailed step-by-step run guide | Having trouble running |
| **QUICK_START.md** | Fast 5-minute setup | Want to start quickly |
| **PROJECT_OVERVIEW.md** | Project summary & statistics | Understanding the project |
| **HANDS_ON_ACTIVITIES.md** | 18+ training exercises | Learning & practicing |
| **HOW_TO_READ_CODE.md** | Code reading strategies | Understanding the code |
| **backend/README.md** | Backend-specific guide | Working with Java/Spring |
| **frontend/README.md** | Frontend-specific guide | Working with Angular |

---

## 🎓 Learning Path

### Day 1: Setup & Explore
1. ✅ Run the application
2. ✅ Explore the dashboard
3. ✅ Try all transaction types
4. ✅ Check Swagger API documentation
5. ✅ View database data

### Day 2-3: Backend
1. ✅ Read backend code structure
2. ✅ Understand entities & relationships
3. ✅ Study service layer logic
4. ✅ Review REST controllers
5. ✅ Complete backend activities

### Day 4-5: Frontend
1. ✅ Read frontend code structure
2. ✅ Understand Angular components
3. ✅ Study services & API integration
4. ✅ Review data models
5. ✅ Complete frontend activities

### Day 6-7: Database & DevOps
1. ✅ Study database schema
2. ✅ Practice SQL queries
3. ✅ Understand Docker setup
4. ✅ Review CI/CD pipeline
5. ✅ Complete advanced activities

---

## 🌐 Access Points

Once running, access these URLs:

| Service | URL | Description |
|---------|-----|-------------|
| **Frontend** | http://localhost:4200 | Main application UI |
| **Backend API** | http://localhost:8080/api | REST API base |
| **Swagger UI** | http://localhost:8080/api/swagger-ui.html | Interactive API docs |
| **Health Check** | http://localhost:8080/api/actuator/health | App health status |
| **API Docs JSON** | http://localhost:8080/api/api-docs | OpenAPI specification |

---

## ✅ Success Checklist

After running, verify:

- [ ] Backend starts without errors
- [ ] Frontend compiles successfully
- [ ] Can access dashboard at localhost:4200
- [ ] Dashboard shows 4 accounts
- [ ] Swagger UI loads correctly
- [ ] Can perform deposit
- [ ] Can perform withdrawal
- [ ] Can transfer money
- [ ] Balance updates after transactions
- [ ] Transaction history shows new entries

---

## 🎉 You're Ready!

Choose your preferred method:
1. **Docker** → Fastest, most reliable
2. **Automated Scripts** → Easy, runs locally
3. **Manual Setup** → Full control, best for learning

For detailed instructions on any method, see **HOW_TO_RUN.md**

---

## 📞 Support

- **Documentation**: Check relevant .md files
- **Code Issues**: Review HOW_TO_READ_CODE.md
- **Setup Problems**: See HOW_TO_RUN.md troubleshooting
- **Learning**: Follow HANDS_ON_ACTIVITIES.md

---

**🚀 Happy Coding!**

*Learnlytica Academy - Empowering Developers*
