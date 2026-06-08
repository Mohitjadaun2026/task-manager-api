# Task Manager REST API

## Overview

Task Manager is a RESTful web service developed using Spring Boot and MongoDB Atlas. The application provides complete CRUD (Create, Read, Update, Delete) operations for managing tasks.

This project was built as part of the Java Developer Internship Assignment and demonstrates REST API development, MongoDB integration, and layered architecture implementation using Spring Boot.

---

## Technologies Used

* Java 21
* Spring Boot 3.5.6
* Spring Data MongoDB
* MongoDB Atlas
* Maven
* Lombok
* Postman

---

## Project Structure

```text
src/main/java/com/mohit/taskmanager
│
├── controller
│   └── TaskController.java
│
├── service
│   └── TaskService.java
│
├── repository
│   └── TaskRepository.java
│
├── model
│   └── Task.java
│
└── TaskmanagerApplication.java
```

---

## MongoDB Configuration

Configure your MongoDB Atlas connection string in:

```properties
spring.data.mongodb.uri=YOUR_MONGODB_CONNECTION_STRING
```

---

## API Endpoints

### Create Task

**POST** `/tasks`

Request Body:

```json
{
  "title": "HKCS Assignment",
  "description": "Create Spring Boot CRUD API",
  "status": "Pending"
}
```

---

### Get All Tasks

**GET** `/tasks`

Sample Response:

```json
[
  {
    "id": "6845ab123456",
    "title": "HKCS Assignment",
    "description": "Create Spring Boot CRUD API",
    "status": "Pending"
  }
]
```

---

### Get Task By ID

**GET** `/tasks/{id}`

Example:

```http
GET /tasks/6845ab123456
```

---

### Update Task

**PUT** `/tasks/{id}`

Request Body:

```json
{
  "title": "Updated Task",
  "description": "Updated Description",
  "status": "Completed"
}
```

---

### Delete Task

**DELETE** `/tasks/{id}`

Example:

```http
DELETE /tasks/6845ab123456
```

---

## Features

* Create Tasks
* View All Tasks
* View Task By ID
* Update Existing Tasks
* Delete Tasks
* MongoDB Atlas Integration
* RESTful API Architecture
* Layered Project Structure
* Repository Pattern Implementation

---

## How To Run

1. Clone the repository.

```bash
git clone <repository-url>
```

2. Open the project in IntelliJ IDEA.

3. Configure MongoDB Atlas connection string in `application.properties`.

4. Install Maven dependencies.

```bash
mvn clean install
```

5. Run the application.

```bash
mvn spring-boot:run
```

6. The application will start on:

```text
http://localhost:8080
```

7. Test all endpoints using Postman.

---

## Testing

All API endpoints were tested successfully using Postman.

Tested Operations:

* Create Task
* Get All Tasks
* Get Task By ID
* Update Task
* Delete Task

---

## Author

Mohit Jadaun
