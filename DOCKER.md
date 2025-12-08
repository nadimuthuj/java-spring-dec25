# Docker Deployment Guide

This guide explains how to run the Ticket Booking Application using Docker.

## Prerequisites

- Docker installed (https://www.docker.com/get-started)
- Docker Compose installed (usually comes with Docker Desktop)

## Quick Start

### 1. Build and Start Services

```bash
docker-compose up --build
```

This will:
- Build the Spring Boot application Docker image
- Pull PostgreSQL 14 Alpine image
- Create a network for the services
- Start PostgreSQL with persistent data storage
- Start the Spring Boot application
- Set up port forwarding (8080 for app, 5432 for database)

### 2. Access the Application

- **Web UI:** http://localhost:8080
- **API Endpoints:** http://localhost:8080/api/tickets

### 3. Stop Services

```bash
# Stop and remove containers
docker-compose down

# Stop, remove containers, and delete volumes (WARNING: deletes database data)
docker-compose down -v
```

## Detailed Commands

### Build Only (without starting)
```bash
docker-compose build
```

### Start in Detached Mode (background)
```bash
docker-compose up -d
```

### View Logs
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f app
docker-compose logs -f postgres
```

### Restart Services
```bash
docker-compose restart
```

### Stop Services (without removing containers)
```bash
docker-compose stop
```

### Check Running Services
```bash
docker-compose ps
```

## Data Persistence

PostgreSQL data is stored in `./postgres-data/` directory on your host machine. This ensures:
- Data persists between container restarts
- Database state is preserved even if containers are removed
- Easy backup by copying this directory

**Important:** The `postgres-data/` directory is created automatically and contains all database files.

## Database Connection from Host

You can connect to PostgreSQL from your host machine:

```bash
psql -h localhost -p 5432 -U postgres -d ticketdb
# Password: postgres
```

Or use any database client with these credentials:
- **Host:** localhost
- **Port:** 5432
- **Database:** ticketdb
- **Username:** postgres
- **Password:** postgres

## Troubleshooting

### Port Already in Use

If ports 8080 or 5432 are already in use, modify `docker-compose.yml`:

```yaml
ports:
  - "8081:8080"  # Use different host port
  # or
  - "5433:5432"  # Use different host port for postgres
```

### Database Connection Issues

Check if PostgreSQL is healthy:
```bash
docker-compose logs postgres
```

Wait for the message: "database system is ready to accept connections"

### Application Won't Start

Check application logs:
```bash
docker-compose logs app
```

Ensure PostgreSQL is healthy before app starts (configured with `depends_on` and `healthcheck`)

### Clean Restart

To start fresh (deletes all data):
```bash
docker-compose down -v
rm -rf postgres-data/
docker-compose up --build
```

## Environment Variables

You can override environment variables by creating a `.env` file:

```env
POSTGRES_USER=myuser
POSTGRES_PASSWORD=mypassword
POSTGRES_DB=mydb
```

## Production Considerations

For production deployment:

1. **Use secrets management** instead of hardcoded passwords
2. **Enable SSL/TLS** for PostgreSQL connections
3. **Set up proper backup strategy** for postgres-data directory
4. **Use specific image tags** instead of `latest`
5. **Configure resource limits** in docker-compose.yml:

```yaml
services:
  app:
    deploy:
      resources:
        limits:
          cpus: '1'
          memory: 512M
```

## Architecture

```
┌─────────────────────────────────────┐
│         Docker Network              │
│  ┌──────────────┐  ┌─────────────┐ │
│  │              │  │             │ │
│  │  Spring Boot │──│  PostgreSQL │ │
│  │     App      │  │     DB      │ │
│  │  (port 8080) │  │ (port 5432) │ │
│  │              │  │             │ │
│  └──────┬───────┘  └──────┬──────┘ │
└─────────┼──────────────────┼────────┘
          │                  │
    Port Forward        Port Forward
          │                  │
    localhost:8080    localhost:5432
          │                  │
          └─────────┬────────┘
                    │
              Host Machine
                    │
          ./postgres-data (Volume)
```
