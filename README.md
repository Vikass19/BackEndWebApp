# BackEndWebApp

A production-ready RESTful API built with Spring Boot featuring complete 
CRUD operations and JWT-based authentication for secure access control.

## Tech Stack
- Java 17
- Spring Boot 3
- Spring Security (JWT)
- Spring Data JPA
- PostgreSQL

## Features
- JWT login and registration with token-based authentication
- Secure endpoints — all CRUD routes protected behind JWT
- Full Create, Read, Update, Delete operations
- Global exception handling with consistent error responses
- Clean layered architecture — Controller → Service → Repository

## API Endpoints

### Auth
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | /api/auth/register | Register new user | No |
| POST | /api/auth/login | Login and receive JWT token | No |

### CRUD
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | /api/items | Create new record | Yes |
| GET | /api/items | Get all records | Yes |
| GET | /api/items/{id} | Get single record | Yes |
| PUT | /api/items/{id} | Update record | Yes |
| DELETE | /api/items/{id} | Delete record | Yes |

## Project Structure
