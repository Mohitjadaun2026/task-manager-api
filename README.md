# Task Manager REST API

## Overview

Task Manager is a RESTful web service developed using Spring Boot and MongoDB. The application provides complete CRUD (Create, Read, Update, Delete) operations for managing tasks.

This project was built as part of the Java Developer Internship Assignment.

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

src/main/java/com/mohit/taskmanager

├── controller

├── service

├── repository

├── model

└── TaskmanagerApplication

---

## MongoDB Configuration

Configure your MongoDB Atlas connection string in:

application.properties

spring.data.mongodb.uri=YOUR_MONGODB_CONNECTION_STRING

---

## API Endpoints

### Create Task

POST /tasks

Request Body:

{
"title": "HKCS Assignment",
"description": "Create Spring Boot CRUD API",
"status": "Pending"
}

---

### Get All Tasks

GET /tasks

---

### Get Task By ID

GET /tasks/{id}

---

### Update Task

PUT /tasks/{id}

Request Body:

{
"title": "Updated Task",
"description": "Updated Description",
"status": "Completed"
}

---

### Delete Task

DELETE /tasks/{id}

---

## How To Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure MongoDB Atlas connection string in application.properties.
4. Install Maven dependencies.
5. Run TaskmanagerApplication.java.
6. Application will start on:

http://localhost:8080

7. Test APIs using Postman.

---

## Features

* Create Tasks
* View All Tasks
* View Task By ID
* Update Existing Tasks
* Delete Tasks
* MongoDB Atlas Integration
* RESTful API Architecture

---

## Testing

All API endpoints were tested successfully using Postman.

---

## Author

Mohit Jadaun
