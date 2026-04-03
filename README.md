# User Management System - Backend

A simple backend application built with **Java** and **Spring Boot** that allows storing and retrieving users from a **PostgreSQL** database.

## Features

- Create a user (store name)
- Search for a user by name
- Retrieve all registered users
- Health check endpoint
- Persistent storage using PostgreSQL
- Containerized database using Docker

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker

## API Endpoints

| Method | Endpoint                  | Description                     |
|--------|---------------------------|---------------------------------|
| GET    | `/humans/findAll`         | Get all users                  |
| GET    | `/humans/by-name?name=...`| Get user by name               |
| POST   | `/humans/create`          | Create a new user              |
| GET    | `/humans/hello`           | Health check endpoint          |

## Getting Started

### Prerequisites

- Java 17+
- Maven
- Docker

## Run PostgreSQL with Docker

```bash
docker-compose up -d
