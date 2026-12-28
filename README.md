# ATM System

A Spring Boot ATM REST API backed by PostgreSQL, built primarily as a hands-on project to learn how the Java ecosystem works (Maven builds, Spring Boot configuration, JDBC integration, JWT auth in Spring Boot, and containerized deployments).

## Features

- Account creation
- Card-based login
- JWT authentication
- Deposits, withdrawals, and transfers (idempotency-key protected with database row locking)
- Transaction history
- Interactive API documentation (`/api/docs`)

## Prerequisites

- Docker and Docker Compose
- Make
- openssl

## How to run

Start the database and application (this also generates `.env` on the first run if it does not exist):

```bash
make up
```

The API documentation is available at `http://localhost:8080/api/docs`.

Stop the services with:

```bash
make down
```

## Project Setup Notes

- Database initialization uses `./schema.sql` mounted into PostgreSQL (`banking` database) with a `pgdata` volume.
- Application configuration is loaded from `.env` (`PORT`, `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`, `FRONTEND_URL`).
