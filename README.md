# 📋 Task Manager REST API

<div align="center">

![Banner](https://img.shields.io/badge/Backend%20API-Production%20Ready-brightgreen?style=for-the-badge&logo=spring)
![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-green?style=for-the-badge&logo=spring&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-green?style=for-the-badge&logo=mongodb&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.8+-blue?style=for-the-badge&logo=apache-maven&logoColor=white)

### ⚡ A Modern REST API for Task Management

*Built with Spring Boot 3.5.6, Spring Data MongoDB, and Java 21*

[Live Demo](#) • [Documentation](#api-endpoints) • [Installation](#-installation) • [Features](#-features)

</div>

---

## 🎯 Overview

**Task Manager** is a production-grade REST API demonstrating professional backend development practices. This project showcases:

- ✅ **Complete CRUD Operations** - Full task lifecycle management
- ✅ **RESTful Architecture** - Industry-standard API design
- ✅ **MongoDB Integration** - Scalable NoSQL database with Atlas
- ✅ **Layered Architecture** - Clean separation of concerns
- ✅ **Spring Boot Best Practices** - Modern Java development standards
- ✅ **Production Ready** - Error handling, validation, and proper HTTP status codes

> **Built during:** Java Developer Internship at **Mphasis** (Jan - April 2026)

---

## 🚀 Quick Start

### Prerequisites
```
✓ Java 21 or higher
✓ Maven 3.8+
✓ MongoDB Atlas Account (free tier available)
✓ Postman (optional)
```

### Installation

**1️⃣ Clone the Repository**
```bash
git clone https://github.com/Mohitjadaun2026/task-manager.git
cd task-manager
```

**2️⃣ Configure MongoDB Connection**
```properties
# src/main/resources/application.properties

spring.data.mongodb.uri=mongodb+srv://YOUR_USERNAME:YOUR_PASSWORD@cluster.mongodb.net/taskdb?retryWrites=true&w=majority
spring.data.mongodb.database=taskmanager
```

**Get MongoDB Connection String:**
1. Visit [MongoDB Atlas](https://www.mongodb.com/cloud/atlas)
2. Create a free cluster (no credit card needed)
3. Click "Connect" → "Connect your application"
4. Copy the connection string

**3️⃣ Install Dependencies**
```bash
mvn clean install
```

**4️⃣ Run the Application**
```bash
mvn spring-boot:run
```

✅ **Server starts on:** `http://localhost:8080`

---

## 📚 API Endpoints

### Base URL
```
http://localhost:8080/tasks
```

---

### **➕ CREATE Task**

**Request:**
```http
POST /tasks
Content-Type: application/json

{
  "title": "Complete Spring Boot Project",
  "description": "Develop a REST API with MongoDB integration",
  "status": "Pending"
}
```

**Response:** `201 Created`
```json
{
  "id": "6734ab5c9f2a1e4b8c9d0e1f",
  "title": "Complete Spring Boot Project",
  "description": "Develop a REST API with MongoDB integration",
  "status": "Pending",
  "createdDate": "2026-01-15T10:30:00.000Z",
  "updatedDate": "2026-01-15T10:30:00.000Z"
}
```

---

### **📖 GET All Tasks**

**Request:**
```http
GET /tasks
```

**Response:** `200 OK`
```json
[
  {
    "id": "6734ab5c9f2a1e4b8c9d0e1f",
    "title": "Complete Spring Boot Project",
    "description": "Develop a REST API with MongoDB integration",
    "status": "In Progress",
    "createdDate": "2026-01-15T10:30:00.000Z",
    "updatedDate": "2026-01-15T14:45:00.000Z"
  }
]
```

---

### **🔍 GET Task By ID**

**Request:**
```http
GET /tasks/6734ab5c9f2a1e4b8c9d0e1f
```

**Response:** `200 OK`
```json
{
  "id": "6734ab5c9f2a1e4b8c9d0e1f",
  "title": "Complete Spring Boot Project",
  "description": "Develop a REST API with MongoDB integration",
  "status": "In Progress",
  "createdDate": "2026-01-15T10:30:00.000Z",
  "updatedDate": "2026-01-15T14:45:00.000Z"
}
```

---

### **✏️ UPDATE Task**

**Request:**
```http
PUT /tasks/6734ab5c9f2a1e4b8c9d0e1f
Content-Type: application/json

{
  "title": "Complete Spring Boot & MongoDB Project",
  "description": "Develop a REST API with full CRUD operations",
  "status": "Completed"
}
```

**Response:** `200 OK`
```json
{
  "id": "6734ab5c9f2a1e4b8c9d0e1f",
  "title": "Complete Spring Boot & MongoDB Project",
  "description": "Develop a REST API with full CRUD operations",
  "status": "Completed",
  "createdDate": "2026-01-15T10:30:00.000Z",
  "updatedDate": "2026-01-15T18:20:00.000Z"
}
```

---

### **🗑️ DELETE Task**

**Request:**
```http
DELETE /tasks/6734ab5c9f2a1e4b8c9d0e1f
```

**Response:** `200 OK`
```json
{
  "message": "Task deleted successfully",
  "id": "6734ab5c9f2a1e4b8c9d0e1f",
  "timestamp": "2026-01-15T18:20:00.000Z"
}
```

---

## ✨ Features

| Feature | Status | Details |
|---------|--------|---------|
| **CRUD Operations** | ✅ | Create, Read, Update, Delete tasks |
| **MongoDB Integration** | ✅ | Cloud-hosted Atlas database |
| **RESTful API** | ✅ | Proper HTTP methods & status codes |
| **Error Handling** | ✅ | Custom exceptions & error messages |
| **Input Validation** | ✅ | Data validation & constraints |
| **Layered Architecture** | ✅ | Controller → Service → Repository |
| **Spring Boot Best Practices** | ✅ | Modern Java development standards |
| **Professional Code** | ✅ | Clean, maintainable, documented |

---

## 🏗️ Project Architecture

```
┌─────────────────────────────────────────────────────────┐
│                   REST Controller                        │
│              (REST API Endpoints)                        │
└────────────────────┬────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────┐
│                  Service Layer                          │
│            (Business Logic & Validation)                │
└────────────────────┬────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────┐
│              Repository (DAO Layer)                     │
│         (Database Access & Queries)                     │
└────────────────────┬────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────┐
│              MongoDB Atlas (Cloud)                      │
│            (NoSQL Database Storage)                     │
└─────────────────────────────────────────────────────────┘
```

---

## 📁 Project Structure

```
task-manager/
│
├── src/main/java/com/mohit/taskmanager/
│   │
│   ├── controller/
│   │   └── TaskController.java              ← REST endpoints
│   │
│   ├── service/
│   │   └── TaskService.java                 ← Business logic
│   │
│   ├── repository/
│   │   └── TaskRepository.java              ← Data access layer
│   │
│   ├── model/
│   │   └── Task.java                        ← Entity model
│   │
│   ├── exception/
│   │   └── TaskNotFoundException.java        ← Error handling
│   │
│   └── TaskManagerApplication.java          ← Application entry point
│
├── src/main/resources/
│   └── application.properties                ← Configuration
│
├── pom.xml                                   ← Maven dependencies
└── README.md                                 ← This file
```

---

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|-----------|---------|---------|
| **Java** | 21 | Programming Language |
| **Spring Boot** | 3.5.6 | Web Framework |
| **Spring Data MongoDB** | Latest | Database Layer |
| **MongoDB Atlas** | Cloud | NoSQL Database |
| **Lombok** | 1.18.30 | Reduce Boilerplate |
| **Maven** | 3.8+ | Build Tool |

---

## 📊 Database Schema

```json
{
  "_id": "ObjectId",
  "title": "String (Required, Max 100)",
  "description": "String (Required, Max 500)",
  "status": "String (Pending/In Progress/Completed)",
  "createdDate": "DateTime (Auto-generated)",
  "updatedDate": "DateTime (Auto-updated)"
}
```

---

## 🧪 Testing

### Using cURL

```bash
# Create Task
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title":"Test Task",
    "description":"Testing API",
    "status":"Pending"
  }'

# Get All Tasks
curl http://localhost:8080/tasks

# Get Specific Task
curl http://localhost:8080/tasks/{id}

# Update Task
curl -X PUT http://localhost:8080/tasks/{id} \
  -H "Content-Type: application/json" \
  -d '{
    "title":"Updated Task",
    "status":"Completed"
  }'

# Delete Task
curl -X DELETE http://localhost:8080/tasks/{id}
```

### Using Postman

1. Import API collection
2. Set base URL: `http://localhost:8080/tasks`
3. Test each endpoint with provided requests

### Test Results

| Operation | Method | Endpoint | Status |
|-----------|--------|----------|--------|
| Create Task | POST | `/tasks` | ✅ Passed |
| Get All Tasks | GET | `/tasks` | ✅ Passed |
| Get By ID | GET | `/tasks/{id}` | ✅ Passed |
| Update Task | PUT | `/tasks/{id}` | ✅ Passed |
| Delete Task | DELETE | `/tasks/{id}` | ✅ Passed |

---

## 📖 Learning Resources

- [Spring Boot Official Documentation](https://spring.io/projects/spring-boot)
- [Spring Data MongoDB Guide](https://spring.io/projects/spring-data-mongodb)
- [MongoDB Documentation](https://docs.mongodb.com/)
- [RESTful API Best Practices](https://restfulapi.net/)
- [Java 21 Features](https://www.oracle.com/java/technologies/javase/jdk21-release-notes.html)

---

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/amazing-feature`)
3. **Commit** your changes (`git commit -m 'Add amazing feature'`)
4. **Push** to the branch (`git push origin feature/amazing-feature`)
5. **Open** a Pull Request

### Code Standards
- Follow Java naming conventions
- Write clear commit messages
- Add comments for complex logic
- Test thoroughly before submitting

---

## 📝 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

---

## 🐛 Troubleshooting

### MongoDB Connection Failed
```
✓ Check MongoDB Atlas cluster status
✓ Verify connection string in application.properties
✓ Whitelist your IP in MongoDB Atlas
✓ Check internet connectivity
```

### Port 8080 Already in Use
```bash
# Change port in application.properties
server.port=8081

# Or kill process using port 8080
lsof -i :8080
kill -9 <PID>
```

### Dependencies Not Downloading
```bash
mvn clean install -U
mvn dependency:tree
```

---

## 👨‍💻 Author

**Mohit Jadaun**

<div align="center">

[![Email](https://img.shields.io/badge/Email-jadaunmohit0@gmail.com-red?style=flat-square&logo=gmail)](mailto:jadaunmohit0@gmail.com)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Mohit%20Jadaun-blue?style=flat-square&logo=linkedin)](https://linkedin.com/in/mohit-jadaun)
[![GitHub](https://img.shields.io/badge/GitHub-Mohitjadaun2026-black?style=flat-square&logo=github)](https://github.com/Mohitjadaun2026)
[![LeetCode](https://img.shields.io/badge/LeetCode-mohit__jadaun-orange?style=flat-square&logo=leetcode)](https://leetcode.com/mohit_jadaun)

</div>

---

## 🌟 Support

If you found this project helpful, please consider giving it a ⭐ on GitHub!

For questions or issues, please open an [Issue](https://github.com/Mohitjadaun2026/task-manager/issues) or contact via email.

---

<div align="center">

**Made with ❤️ during Mphasis Java Developer Internship**

*Last Updated: January 2026*

</div>
