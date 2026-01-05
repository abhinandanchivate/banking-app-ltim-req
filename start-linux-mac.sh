#!/bin/bash

echo "========================================"
echo "Banking Application - Quick Start"
echo "========================================"
echo ""

# Check if PostgreSQL is running
echo "[1/4] Checking PostgreSQL..."
if ! pg_isready -U postgres &>/dev/null; then
    echo "PostgreSQL is not running!"
    echo "Starting PostgreSQL..."
    
    # Try different methods based on OS
    if command -v systemctl &>/dev/null; then
        sudo systemctl start postgresql
    elif command -v brew &>/dev/null; then
        brew services start postgresql
    else
        echo "Could not start PostgreSQL automatically."
        echo "Please start PostgreSQL manually and run this script again."
        exit 1
    fi
    
    sleep 3
fi
echo "PostgreSQL is running!"
echo ""

# Setup database
echo "[2/4] Setting up database..."
cd database || exit
psql -U postgres -c "CREATE DATABASE banking_db;" 2>/dev/null
psql -U postgres -c "CREATE USER banking_user WITH PASSWORD 'banking_password_2026';" 2>/dev/null
psql -U postgres -c "GRANT ALL PRIVILEGES ON DATABASE banking_db TO banking_user;" 2>/dev/null
psql -U banking_user -d banking_db -f schema.sql &>/dev/null
if [ $? -eq 0 ]; then
    echo "Database initialized successfully!"
else
    echo "Database already exists, skipping initialization..."
fi
cd ..
echo ""

# Start backend in new terminal
echo "[3/4] Starting backend..."
cd backend || exit

# Detect terminal and start backend
if command -v gnome-terminal &>/dev/null; then
    gnome-terminal -- bash -c "mvn clean install && mvn spring-boot:run; exec bash"
elif command -v xterm &>/dev/null; then
    xterm -e "mvn clean install && mvn spring-boot:run; bash" &
elif [[ "$OSTYPE" == "darwin"* ]]; then
    osascript -e 'tell app "Terminal" to do script "cd '$(pwd)' && mvn clean install && mvn spring-boot:run"'
else
    echo "Starting backend in background..."
    nohup mvn spring-boot:run > ../backend.log 2>&1 &
    echo "Backend logs: backend.log"
fi

cd ..
echo "Backend starting..."
echo ""

# Wait for backend
echo "Waiting for backend to start (60 seconds)..."
sleep 60
echo ""

# Start frontend in new terminal
echo "[4/4] Starting frontend..."
cd frontend || exit

# Detect terminal and start frontend
if command -v gnome-terminal &>/dev/null; then
    gnome-terminal -- bash -c "npm install && npm start; exec bash"
elif command -v xterm &>/dev/null; then
    xterm -e "npm install && npm start; bash" &
elif [[ "$OSTYPE" == "darwin"* ]]; then
    osascript -e 'tell app "Terminal" to do script "cd '$(pwd)' && npm install && npm start"'
else
    echo "Starting frontend in background..."
    nohup npm start > ../frontend.log 2>&1 &
    echo "Frontend logs: frontend.log"
fi

cd ..
echo "Frontend starting..."
echo ""

echo "========================================"
echo "Application is starting!"
echo "========================================"
echo ""
echo "Please wait for services to start, then open:"
echo "- Frontend: http://localhost:4200"
echo "- Backend API: http://localhost:8080/api"
echo "- Swagger UI: http://localhost:8080/api/swagger-ui.html"
echo ""
echo "To stop: Close terminal windows or run 'pkill -f spring-boot' and 'pkill -f ng serve'"
echo ""
