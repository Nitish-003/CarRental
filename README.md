# Car Rental Microservices

A comprehensive car rental system built with Spring Boot microservices architecture, featuring three main services: Vehicle Availability Service, Booking Service, and Customer Service.

## Architecture Overview

The system consists of three microservices and a web portal:

**Web Portal (Port: 3000)**
- Modern React-based user interface
- Connects to all three microservices
- Provides comprehensive management interface
- Real-time data visualization and statistics

The system consists of three microservices:

1. **Vehicle Availability Service** (Port: 8081)
   - Manages vehicle inventory and availability
   - Handles vehicle CRUD operations
   - Provides vehicle search and filtering capabilities

2. **Booking Service** (Port: 8082)
   - Manages booking operations
   - Handles booking creation, updates, and cancellations
   - Provides booking history and availability checks

3. **Customer Service** (Port: 8083)
   - Manages customer profiles and information
   - Handles customer registration and updates
   - Provides customer search and validation

## Technology Stack

- **Java 17**
- **Spring Boot 3.5.4**
- **Spring Data JPA**
- **PostgreSQL 15**
- **Docker & Docker Compose**
- **Gradle**
- **React & Bootstrap** (Web Portal)

## Prerequisites

- Java 17 or higher
- Docker and Docker Compose
- Node.js 18+ (for web portal development)
- Gradle (optional, wrapper included)

## Quick Start

### Option 1: Using Docker Compose (Recommended)

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd CarRental
   ```

2. **Build and run all services**
   ```bash
   docker-compose up --build
   ```

   This will:
   - Build all three microservices
   - Start three PostgreSQL databases
   - Start all microservices
   - Create a Docker network for inter-service communication

3. **Access the services**
   - **Web Portal**: http://localhost:3000 (Main interface)
   - Vehicle Availability Service: http://localhost:8081
   - Booking Service: http://localhost:8082
   - Customer Service: http://localhost:8083

### Option 2: Local Development

1. **Start the databases**
   ```bash
   docker-compose up vehicle-availability-db booking-db customer-db
   ```

2. **Build the services**
   ```bash
   ./gradlew build
   ```

3. **Run individual services**
   ```bash
   # Vehicle Availability Service
   ./gradlew :vehicle-availability-service:bootRun
   
   # Booking Service
   ./gradlew :booking-service:bootRun
   
   # Customer Service
   ./gradlew :customer-service:bootRun
   ```

## API Endpoints

### Vehicle Availability Service (Port 8081)

#### Vehicle Management
- `GET /api/vehicles` - Get all vehicles
- `GET /api/vehicles/{id}` - Get vehicle by ID
- `GET /api/vehicles/license-plate/{licensePlate}` - Get vehicle by license plate
- `POST /api/vehicles` - Create new vehicle
- `PUT /api/vehicles/{id}` - Update vehicle
- `DELETE /api/vehicles/{id}` - Delete vehicle

#### Vehicle Search & Filtering
- `GET /api/vehicles/available` - Get available vehicles
- `GET /api/vehicles/type/{type}` - Get vehicles by type
- `GET /api/vehicles/available/type/{type}` - Get available vehicles by type
- `GET /api/vehicles/search?query={searchTerm}` - Search vehicles by make/model
- `GET /api/vehicles/price-range?minRate={min}&maxRate={max}` - Get vehicles by price range
- `GET /api/vehicles/{id}/available` - Check if vehicle is available

#### Vehicle Status Management
- `PATCH /api/vehicles/{id}/status?status={status}` - Update vehicle status

### Booking Service (Port 8082)

#### Booking Management
- `GET /api/bookings` - Get all bookings
- `GET /api/bookings/{id}` - Get booking by ID
- `POST /api/bookings` - Create new booking
- `PUT /api/bookings/{id}` - Update booking
- `DELETE /api/bookings/{id}` - Delete booking

#### Booking Queries
- `GET /api/bookings/customer/{customerId}` - Get bookings by customer
- `GET /api/bookings/vehicle/{vehicleId}` - Get bookings by vehicle
- `GET /api/bookings/status/{status}` - Get bookings by status
- `GET /api/bookings/customer/{customerId}/status/{status}` - Get customer bookings by status
- `GET /api/bookings/customer/{customerId}/upcoming` - Get upcoming bookings for customer
- `GET /api/bookings/date-range?startDate={start}&endDate={end}` - Get bookings in date range

#### Booking Operations
- `PATCH /api/bookings/{id}/status?status={status}` - Update booking status
- `PATCH /api/bookings/{id}/confirm` - Confirm booking
- `PATCH /api/bookings/{id}/cancel` - Cancel booking
- `GET /api/bookings/vehicle/{vehicleId}/availability?startDate={start}&endDate={end}` - Check vehicle availability

### Customer Service (Port 8083)

#### Customer Management
- `GET /api/customers` - Get all customers
- `GET /api/customers/{id}` - Get customer by ID
- `POST /api/customers` - Create new customer
- `PUT /api/customers/{id}` - Update customer
- `DELETE /api/customers/{id}` - Delete customer

#### Customer Queries
- `GET /api/customers/email/{email}` - Get customer by email
- `GET /api/customers/driver-license/{driverLicense}` - Get customer by driver license
- `GET /api/customers/status/{status}` - Get customers by status
- `GET /api/customers/city/{city}` - Get customers by city
- `GET /api/customers/state/{state}` - Get customers by state
- `GET /api/customers/search/name?name={name}` - Search customers by name
- `GET /api/customers/search/phone?phone={phone}` - Search customers by phone

#### Customer Operations
- `PATCH /api/customers/{id}/status?status={status}` - Update customer status
- `GET /api/customers/{id}/active` - Check if customer is active

## Data Models

### Vehicle
- `id` (Long) - Primary key
- `licensePlate` (String) - Unique license plate
- `make` (String) - Vehicle make
- `model` (String) - Vehicle model
- `year` (Integer) - Manufacturing year
- `color` (String) - Vehicle color
- `dailyRate` (BigDecimal) - Daily rental rate
- `status` (VehicleStatus) - Current status (AVAILABLE, RENTED, MAINTENANCE, OUT_OF_SERVICE)
- `type` (VehicleType) - Vehicle type (SEDAN, SUV, TRUCK, VAN, LUXURY, ECONOMY, SPORTS)

### Booking
- `id` (Long) - Primary key
- `customerId` (Long) - Customer ID
- `vehicleId` (Long) - Vehicle ID
- `startDate` (LocalDateTime) - Booking start date
- `endDate` (LocalDateTime) - Booking end date
- `totalAmount` (BigDecimal) - Total booking amount
- `status` (BookingStatus) - Booking status (PENDING, CONFIRMED, ACTIVE, COMPLETED, CANCELLED)
- `createdAt` (LocalDateTime) - Creation timestamp
- `updatedAt` (LocalDateTime) - Last update timestamp

### Customer
- `id` (Long) - Primary key
- `firstName` (String) - First name
- `lastName` (String) - Last name
- `email` (String) - Unique email address
- `phoneNumber` (String) - Phone number
- `address` (String) - Street address
- `city` (String) - City
- `state` (String) - State/Province
- `zipCode` (String) - ZIP/Postal code
- `country` (String) - Country
- `dateOfBirth` (String) - Date of birth (YYYY-MM-DD)
- `driverLicense` (String) - Driver license number
- `status` (CustomerStatus) - Customer status (ACTIVE, INACTIVE, SUSPENDED, BLACKLISTED)
- `createdAt` (LocalDateTime) - Creation timestamp
- `updatedAt` (LocalDateTime) - Last update timestamp

## Database Configuration

Each microservice has its own PostgreSQL database:

- **Vehicle Availability DB**: `vehicle_availability_db` (Port: 5432)
- **Booking DB**: `booking_db` (Port: 5433)
- **Customer DB**: `customer_db` (Port: 5434)

Database credentials:
- Username: `postgres`
- Password: `password`

## Web Portal Features

The web portal provides a comprehensive interface for managing all aspects of the car rental system:

### Dashboard
- Real-time statistics and system overview
- Quick access to all management functions
- System status monitoring

### Vehicle Management
- View all vehicles in the inventory
- Add, edit, and delete vehicles
- Filter vehicles by type, status, and availability
- Update vehicle status and information

### Customer Management
- Manage customer profiles and information
- Add new customers with validation
- Update customer status and details
- Search and filter customers

### Booking Management
- Create new bookings with customer and vehicle selection
- View all booking records
- Confirm, cancel, and manage booking status
- Real-time booking information

## Health Checks

Each service provides health check endpoints via Spring Boot Actuator:

- Vehicle Availability Service: http://localhost:8081/actuator/health
- Booking Service: http://localhost:8082/actuator/health
- Customer Service: http://localhost:8083/actuator/health

## Development

### Building Individual Services

```bash
# Build Vehicle Availability Service
./gradlew :vehicle-availability-service:build

# Build Booking Service
./gradlew :booking-service:build

# Build Customer Service
./gradlew :customer-service:build
```

### Running Tests

```bash
# Run all tests
./gradlew test

# Run tests for specific service
./gradlew :vehicle-availability-service:test
./gradlew :booking-service:test
./gradlew :customer-service:test
```

### Docker Commands

```bash
# Build specific service
docker build -t vehicle-availability-service ./vehicle-availability-service
docker build -t booking-service ./booking-service
docker build -t customer-service ./customer-service

# Run specific service
docker run -p 8081:8081 vehicle-availability-service
docker run -p 8082:8082 booking-service
docker run -p 8083:8083 customer-service
```

## Stopping the Services

```bash
# Stop all services
docker-compose down

# Stop and remove volumes
docker-compose down -v
```

## Troubleshooting

### Common Issues

1. **Port conflicts**: Ensure ports 8081, 8082, 8083, 5432, 5433, and 5434 are available
2. **Database connection**: Wait for databases to fully start before starting services
3. **Memory issues**: Ensure Docker has sufficient memory allocated

### Logs

```bash
# View logs for all services
docker-compose logs

# View logs for specific service
docker-compose logs vehicle-availability-service
docker-compose logs booking-service
docker-compose logs customer-service
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## License

This project is licensed under the MIT License. 