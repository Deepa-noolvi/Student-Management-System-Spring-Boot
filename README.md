# Student Management System

A RESTful Student Management application developed using Java and Spring Boot. It allows users to create and retrieve student records through REST APIs.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## Project Structure
- **Entity:** Student – defines student attributes.
- **Controller:** StudentController – handles HTTP requests.
- **Service:** StudentService – handles business logic.
- **Repository:** StudentRepo – handles database operations.

## Architecture

flowchart TD
    A[Postman] -->|POST / GET Requests| B[StudentController]
    B --> C[StudentService]
    C --> D[StudentRepo]
    D --> E[(MySQL Database)]

    style A fill:#dbeafe,stroke:#2563eb,color:#111
    style E fill:#dcfce7,stroke:#16a34a,color:#111


## Features
- Create student records using POST API.
- Retrieve student details using GET API and roll number.
- Store student information in MySQL database.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create a student |
| GET | `/get/{roll}` | Retrieve student by roll number |

## Database
MySQL is used to store student records.

## API Testing
Postman is used to test the REST API endpoints.

## How to Run
1. Clone this repository.
2. Configure MySQL database credentials in your local `application.properties`.
3. Run the Spring Boot application using Maven.
4. Test the APIs using Postman.

