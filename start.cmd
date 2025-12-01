@echo off
title Spring Boot Applications Launcher
color 0A


echo ========================================
echo 1. Starting Eureka Server...
echo ========================================
cd "eureka-server"
if errorlevel 1 (
    echo ERROR: eureka-server folder not found!
    pause
    exit /b 1
)
start "Eureka Server" cmd /k "mvnw spring-boot:run"
cd ..
echo Waiting for Eureka Server to initialize (15 seconds)...
timeout /t 15 /nobreak >nul
echo.
echo ========================================
echo 2. Starting Configuration Service...
echo ========================================
cd "configuration-service"
if errorlevel 1 (
    echo ERROR: configuration-service folder not found!
    pause
    exit /b 1
)
start "Configuration Service" cmd /k "mvnw spring-boot:run"
cd ..
echo Waiting for Configuration Service to initialize (20 seconds)...
timeout /t 20 /nobreak >nul

echo.

echo ========================================
echo 3. Starting Gateway...
echo ========================================
cd "gateway"
if errorlevel 1 (
    echo ERROR: gateway folder not found!
    pause
    exit /b 1
)
start "Gateway" cmd /k "mvnw spring-boot:run"
cd ..
echo Waiting for Gateway to initialize (15 seconds)...
timeout /t 15 /nobreak >nul

echo.
echo ========================================
echo 4. Starting Service A...
echo ========================================
cd "servicea"
if errorlevel 1 (
    echo ERROR: servicea folder not found!
    pause
    exit /b 1
)
start "Service A" cmd /k "mvnw spring-boot:run"
cd ..
echo Waiting for Service A to initialize (10 seconds)...
timeout /t 10 /nobreak >nul

echo.
echo ========================================
echo 5. Starting Service B...
echo ========================================
cd "serviceb"
if errorlevel 1 (
    echo ERROR: serviceb folder not found!
    pause
    exit /b 1
)
start "Service B" cmd /k "mvnw spring-boot:run"
cd ..

echo.
echo ========================================
echo All Spring Boot applications are starting!
echo ========================================
echo.
echo Applications starting in this order:
echo 1. Eureka Server (Port: 8761)
echo 2. Configuration Service
echo 3. Gateway
echo 4. Service A
echo 5. Service B
echo.
echo Each application is running in its own window with: mvnw spring-boot:run
echo Check each window for startup progress and logs.
echo.
echo Press any key to close this launcher...
pause >nul