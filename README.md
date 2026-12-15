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

```mermaid
flowchart TD
    A["<b>Postman</b><br/><small>Sends POST and GET API requests</small>"]
    B["<b>Student Controller</b><br/><small>Handles incoming HTTP requests</small>"]
    C["<b>Student Service</b><br/><small>Processes business logic</small>"]
    D["<b>Student Repository</b><br/><small>Performs database operations</small>"]
    E[("<b>MySQL Database</b><br/><small>Stores student records</small>")]

    A --> B
    B --> C
    C --> D
    D --> E
```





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

