@echo off
echo ================================================
echo ClaimWise Backend - Quick Start Script
echo ================================================
echo.

echo [1/4] Checking MySQL Connection...
mysql -u root -p -e "SELECT 1;" 2>nul
if %errorlevel% neq 0 (
    echo [ERROR] MySQL is not running or credentials are incorrect!
    echo Please start MySQL and update credentials in application.yml
    pause
    exit /b 1
)
echo [SUCCESS] MySQL is running!
echo.

echo [2/4] Creating database if not exists...
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS claimwise_db;" 2>nul
echo [SUCCESS] Database ready!
echo.

echo [3/4] Building the project...
call mvnw.cmd clean compile -DskipTests
if %errorlevel% neq 0 (
    echo [ERROR] Build failed! Check Lombok configuration.
    echo Try: 1. Close IDE, 2. Delete target folder, 3. Run again
    pause
    exit /b 1
)
echo [SUCCESS] Build completed!
echo.

echo [4/4] Starting ClaimWise Backend...
echo Access the API at: http://localhost:8080/api/v1
echo Press Ctrl+C to stop the server
echo.
call mvnw.cmd spring-boot:run

pause
