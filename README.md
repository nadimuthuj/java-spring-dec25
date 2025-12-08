# Ticket Booking Application

A complete 3-tier Spring Boot application for managing ticket bookings with PostgreSQL database and Thymeleaf UI.

## Architecture

This application follows a 3-tier architecture:

1. **Presentation Layer**: REST API Controllers (`TicketApiController`) and Web Controllers (`TicketWebController`)
2. **Business Logic Layer**: Service layer (`TicketService`, `TicketServiceImpl`)
3. **Data Access Layer**: Repository layer (`TicketRepository`) using Spring Data JPA

## Features

- **Book Ticket** - Create new ticket bookings
- **View Tickets** - Display all tickets with their details
- **Modify Ticket** - Update existing ticket information
- Cancel tickets (changes status to CANCELLED)

## Technology Stack

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- PostgreSQL
- Thymeleaf (UI)
- Maven
- Lombok

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+

## Setup Instructions

### 1. Install PostgreSQL

**MacOS:**
```bash
brew install postgresql@14
brew services start postgresql@14
```

### 2. Create Database

```bash
# Connect to PostgreSQL
psql postgres

# Create database
CREATE DATABASE ticketdb;

# Create user (if needed)
CREATE USER postgres WITH PASSWORD 'postgres';

# Grant privileges
GRANT ALL PRIVILEGES ON DATABASE ticketdb TO postgres;

# Exit
\q
```

### 3. Configure Application

Edit `src/main/resources/application.properties` if your database credentials are different:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ticketdb
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### 4. Build the Application

```bash
mvn clean install
```

### 5. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/ticket-booking-app-1.0.0.jar
```

The application will start on http://localhost:8080

## API Endpoints

### REST API

1. **Book a Ticket**
   - **POST** `/api/tickets`
   - Body:
     ```json
     {
       "passengerName": "John Doe",
       "fromLocation": "New York",
       "toLocation": "Los Angeles",
       "travelDate": "2024-12-15T10:30:00"
     }
     ```

2. **View All Tickets**
   - **GET** `/api/tickets`

3. **View Ticket by ID**
   - **GET** `/api/tickets/{id}`

4. **Modify Ticket**
   - **PUT** `/api/tickets/{id}`
   - Body:
     ```json
     {
       "passengerName": "John Doe",
       "fromLocation": "New York",
       "toLocation": "Boston",
       "travelDate": "2024-12-16T10:30:00"
     }
     ```

5. **Cancel Ticket**
   - **DELETE** `/api/tickets/{id}`

### Web UI

- Home/View Tickets: http://localhost:8080
- Book Ticket: http://localhost:8080/tickets/book
- Modify Ticket: http://localhost:8080/tickets/modify/{id}

## Testing with cURL

### Book a Ticket
```bash
curl -X POST http://localhost:8080/api/tickets \
  -H "Content-Type: application/json" \
  -d '{
    "passengerName": "Jane Smith",
    "fromLocation": "San Francisco",
    "toLocation": "Seattle",
    "travelDate": "2024-12-20T14:30:00"
  }'
```

### View All Tickets
```bash
curl http://localhost:8080/api/tickets
```

### View Specific Ticket
```bash
curl http://localhost:8080/api/tickets/1
```

### Modify a Ticket
```bash
curl -X PUT http://localhost:8080/api/tickets/1 \
  -H "Content-Type: application/json" \
  -d '{
    "passengerName": "Jane Smith",
    "fromLocation": "San Francisco",
    "toLocation": "Portland",
    "travelDate": "2024-12-21T14:30:00"
  }'
```

### Cancel a Ticket
```bash
curl -X DELETE http://localhost:8080/api/tickets/1
```

## Project Structure

```
ticket-booking-app/
├── src/
│   ├── main/
│   │   ├── java/com/ticketbooking/
│   │   │   ├── TicketBookingApplication.java
│   │   │   ├── controller/
│   │   │   │   ├── TicketApiController.java
│   │   │   │   └── TicketWebController.java
│   │   │   ├── model/
│   │   │   │   └── Ticket.java
│   │   │   ├── repository/
│   │   │   │   └── TicketRepository.java
│   │   │   └── service/
│   │   │       ├── TicketService.java
│   │   │       └── TicketServiceImpl.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/
│   │           ├── tickets.html
│   │           ├── book-ticket.html
│   │           └── modify-ticket.html
└── pom.xml
```

## Database Schema

The application auto-creates the following table:

**tickets**
- id (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- passenger_name (VARCHAR, NOT NULL)
- from_location (VARCHAR, NOT NULL)
- to_location (VARCHAR, NOT NULL)
- travel_date (TIMESTAMP, NOT NULL)
- status (VARCHAR, NOT NULL, DEFAULT 'BOOKED')
- created_at (TIMESTAMP, NOT NULL)
- updated_at (TIMESTAMP, NOT NULL)

## Troubleshooting

### Database Connection Issues

If you get connection errors:
1. Make sure PostgreSQL is running: `pg_isready`
2. Check if the database exists: `psql -l`
3. Verify credentials in `application.properties`

### Port Already in Use

If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

## License

This project is open source and available for educational purposes.
