#!/bin/bash

echo "========================================"
echo "Car Rental Microservices System Startup"
echo "========================================"
echo

echo "Starting all services with Docker Compose..."
echo "This will:"
echo "- Create and start 3 PostgreSQL databases"
echo "- Build and start 3 Spring Boot microservices"
echo "- Build and start the React web portal"
echo

echo "Please wait while the system starts up..."
echo "This may take several minutes on first run."
echo

docker-compose up --build

echo
echo "System startup complete!"
echo
echo "Access the web portal at: http://localhost:3000"
echo
echo "Individual service endpoints:"
echo "- Vehicle Service: http://localhost:8081"
echo "- Booking Service: http://localhost:8082"
echo "- Customer Service: http://localhost:8083"
echo
