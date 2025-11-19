# ATM Machine Backend - Spring Boot Project

## Project Structure
This is a dummy ATM machine backend built with Spring Boot and PostgreSQL.

## Prerequisites
- Java 17 or higher
- Maven
- PostgreSQL database

## Setup Instructions

1. **Create PostgreSQL Database**
   ```sql
   CREATE DATABASE atmdb;
   ```

2. **Configure Database Connection**
   Update `src/main/resources/application.properties` with your PostgreSQL credentials:
   - Username (default: postgres)
   - Password (update: yourpassword)
   - Database URL (default: localhost:5432/atmdb)

3. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Access Application**
   - Backend API: http://localhost:8080
   - The database tables will be created automatically

## Next Steps
- Add Service layer code
- Add Controller layer code
- Implement ATM features (withdraw, deposit, balance inquiry, etc.)

## Features to Implement
- Account authentication
- Cash withdrawal
- Cash deposit
- Balance inquiry
- PIN change
- Transaction history
- Mini statement
