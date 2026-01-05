@echo off
echo ========================================
echo Banking Application - Quick Start
echo ========================================
echo.

REM Check if PostgreSQL is running
echo [1/4] Checking PostgreSQL...
pg_isready -U postgres >nul 2>&1
if errorlevel 1 (
    echo PostgreSQL is not running!
    echo Please start PostgreSQL service and run this script again.
    pause
    exit /b 1
)
echo PostgreSQL is running!
echo.

REM Setup database
echo [2/4] Setting up database...
cd database
psql -U postgres -c "CREATE DATABASE banking_db;" 2>nul
psql -U postgres -c "CREATE USER banking_user WITH PASSWORD 'banking_password_2026';" 2>nul
psql -U postgres -c "GRANT ALL PRIVILEGES ON DATABASE banking_db TO banking_user;" 2>nul
psql -U banking_user -d banking_db -f schema.sql >nul 2>&1
if errorlevel 1 (
    echo Database already exists, skipping initialization...
) else (
    echo Database initialized successfully!
)
cd ..
echo.

REM Start backend
echo [3/4] Starting backend (this may take 2-3 minutes)...
cd backend
start "Banking Backend" cmd /k "mvn clean install && mvn spring-boot:run"
cd ..
echo Backend starting in new window...
echo.

REM Wait for backend
echo Waiting for backend to start (60 seconds)...
timeout /t 60 /nobreak >nul
echo.

REM Start frontend
echo [4/4] Starting frontend...
cd frontend
start "Banking Frontend" cmd /k "npm install && npm start"
cd ..
echo Frontend starting in new window...
echo.

echo ========================================
echo Application is starting!
echo ========================================
echo.
echo Please wait for both windows to show:
echo - Backend: "Banking Application Started Successfully"
echo - Frontend: "Compiled successfully"
echo.
echo Then open your browser:
echo - Frontend: http://localhost:4200
echo - Backend API: http://localhost:8080/api
echo - Swagger UI: http://localhost:8080/api/swagger-ui.html
echo.
echo To stop: Close both command windows or press Ctrl+C
echo.
pause
