#!/bin/bash

echo "Testing Car Rental Microservices"
echo "================================="

# Wait for services to start
echo "Waiting for services to start..."
sleep 30

# Test Vehicle Availability Service
echo ""
echo "Testing Vehicle Availability Service..."
echo "GET /api/vehicles"
curl -s http://localhost:8081/api/vehicles | jq '.[0:3]' || echo "Service not ready yet"

echo ""
echo "GET /api/vehicles/available"
curl -s http://localhost:8081/api/vehicles/available | jq '.[0:3]' || echo "Service not ready yet"

# Test Customer Service
echo ""
echo "Testing Customer Service..."
echo "GET /api/customers"
curl -s http://localhost:8083/api/customers | jq '.[0:3]' || echo "Service not ready yet"

# Test Booking Service
echo ""
echo "Testing Booking Service..."
echo "GET /api/bookings"
curl -s http://localhost:8082/api/bookings | jq '.[0:3]' || echo "Service not ready yet"

# Test Health Checks
echo ""
echo "Testing Health Checks..."
echo "Vehicle Service Health:"
curl -s http://localhost:8081/actuator/health | jq '.status' || echo "Service not ready yet"

echo "Booking Service Health:"
curl -s http://localhost:8082/actuator/health | jq '.status' || echo "Service not ready yet"

echo "Customer Service Health:"
curl -s http://localhost:8083/actuator/health | jq '.status' || echo "Service not ready yet"

echo ""
echo "Test completed!" 