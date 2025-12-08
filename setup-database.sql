-- Database setup script for Ticket Booking Application

-- Create database
CREATE DATABASE ticketdb;

-- Connect to the database
\c ticketdb;

-- Create user (optional, if you want a dedicated user)
-- CREATE USER ticketuser WITH PASSWORD 'ticketpass';

-- Grant privileges
-- GRANT ALL PRIVILEGES ON DATABASE ticketdb TO ticketuser;

-- Note: The application will auto-create tables using Hibernate
-- This script is for manual database setup if needed
