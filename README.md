# Student Management System

A RESTful Student Management System developed using Java and Spring Boot. This application allows users to create, retrieve, update, delete, and search student records using REST APIs.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## Features

- Create new student records.
- Retrieve student details using roll number.
- Retrieve all student records.
- Update existing student information.
- Delete student records using roll number.
- Search student details using email address.

## Project Architecture

```mermaid
flowchart TD
    A["Postman<br/>API Requests"]
    B["Student Controller<br/>Handles HTTP Requests"]
    C["Student Service<br/>Business Logic"]
    D["Student Repository<br/>Database Operations"]
    E[("MySQL Database<br/>Student Records")]

    A --> B
    B --> C
    C --> D
    D --> E
```

## Project Structure

```text
src/main/java/com/example/springbootcrudapp/
│
├── Controller/
│   └── StudentController.java
│
├── Entity/
│   └── Student.java
│
├── Service/
│   └── StudentService.java
│
└── Repository/
    └── StudentRepo.java
```

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create a new student |
| GET | `/get/{roll}` | Retrieve student by roll number |
| GET | `/getall` | Retrieve all students |
| PUT | `/update/{roll}` | Update student details |
| DELETE | `/delete/{roll}` | Delete student by roll number |
| GET | `/getmail/{email}` | Retrieve student by email |

## Database Configuration

MySQL is used to store student records.

Configure your database credentials in your local `application.properties` file.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Note:** Do not upload your actual `application.properties` file or database credentials to GitHub.

## How to Run

1. Clone this repository.
2. Open the project in VS Code or your preferred IDE.
3. Configure MySQL database credentials in `application.properties`.
4. Run the application using Maven:

```bash
.\mvnw.cmd spring-boot:run
```

5. Test the REST API endpoints using Postman.

## API Testing

Postman is used to test all REST API operations.

## Author

**Deepa Noolvi**

