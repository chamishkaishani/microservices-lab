@echo off
echo ========================================
echo Building Microservices Lab Project
echo ========================================
echo.

echo Building Item Service...
cd item-service
call mvnw.cmd clean package -DskipTests
cd ..

echo.
echo Building Order Service...
cd order-service
call mvnw.cmd clean package -DskipTests
cd ..

echo.
echo Building Payment Service...
cd payment-service
call mvnw.cmd clean package -DskipTests
cd ..

echo.
echo Building API Gateway...
cd api-gateway
call mvnw.cmd clean package -DskipTests
cd ..

echo.
echo ========================================
echo All services built successfully!
echo ========================================
echo.
echo Run 'docker-compose up --build' to start all services
