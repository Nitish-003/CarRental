@echo off
echo Testing Car Rental Microservices
echo =================================

REM Wait for services to start
echo Waiting for services to start...
timeout /t 30 /nobreak > nul

REM Test Vehicle Availability Service
echo.
echo Testing Vehicle Availability Service...
echo GET /api/vehicles
curl -s http://localhost:8081/api/vehicles

echo.
echo GET /api/vehicles/available
curl -s http://localhost:8081/api/vehicles/available

REM Test Customer Service
echo.
echo Testing Customer Service...
echo GET /api/customers
curl -s http://localhost:8083/api/customers

REM Test Booking Service
echo.
echo Testing Booking Service...
echo GET /api/bookings
curl -s http://localhost:8082/api/bookings

REM Test Health Checks
echo.
echo Testing Health Checks...
echo Vehicle Service Health:
curl -s http://localhost:8081/actuator/health

echo.
echo Booking Service Health:
curl -s http://localhost:8082/actuator/health

echo.
echo Customer Service Health:
curl -s http://localhost:8083/actuator/health

echo.
echo Test completed!
pause 