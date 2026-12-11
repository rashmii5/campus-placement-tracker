# Campus Placement Tracker

A web-based application to manage job applications, track recruitment progress, and organize interview schedules in one place.

## Overview

Campus Placement Tracker helps students keep track of their placement journey by maintaining application details, monitoring recruitment statuses, and recording interview dates and notes.

## Features

- **Dashboard:** View total applications, applied applications, interviews, and selections.
- **Application Management:** Add, edit, view, and delete job applications.
- **Status Tracking:** Track applications through Applied, Assessment, Interview, Selected, and Rejected.
- **Search:** Find applications by company name.
- **Filtering:** Filter applications by recruitment status.
- **Interview Scheduling:** Record upcoming interview dates.
- **Notes:** Store additional information for each application.
- **Data Persistence:** Store application records in a MySQL database.
- **Input Validation:** Validate required fields and application details.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Database |
| HTML | Frontend structure |
| CSS | Frontend styling |
| JavaScript | Frontend functionality |
| Maven | Dependency management |

## Project Structure

```text
campus-placement-tracker/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── controller/
│   │   │   │   ├── HelloController.java
│   │   │   │   ├── JobApplicationController.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── entity/
│   │   │   │   └── JobApplication.java
│   │   │   ├── repository/
│   │   │   │   └── JobApplicationRepository.java
│   │   │   └── PlacementTrackerApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   └── index.html
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Getting Started

### Prerequisites

Make sure you have installed:

- Java JDK
- MySQL Server
- Git
- Maven (optional, since the project includes Maven Wrapper)

### 1. Clone the Repository

```bash
git clone https://github.com/rashmii5/campus-placement-tracker.git
```

Navigate into the project:

```bash
cd campus-placement-tracker
```

### 2. Create the Database

Open MySQL and execute:

```sql
CREATE DATABASE placement_tracker;
```

### 3. Configure Database Credentials

Open:

`src/main/resources/application.properties`

Configure your database connection:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/placement_tracker
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8081
```

Set your MySQL password as an environment variable.

For PowerShell:

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

### 4. Run the Application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

### 5. Open the Application

Visit:

http://localhost:8081/

## REST API Endpoints

Base URL: `/api/applications`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/applications` | Retrieve all applications |
| GET | `/api/applications/{id}` | Retrieve an application by ID |
| POST | `/api/applications` | Add a new application |
| PUT | `/api/applications/{id}` | Update an application |
| DELETE | `/api/applications/{id}` | Delete an application |

Additional endpoints:

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/health` | Check application health |

Search and filtering can be performed using the optional query parameters:

```text
/api/applications?company=Google
/api/applications?status=Interview
```

## Future Enhancements

- User authentication and individual student accounts.
- Email reminders for upcoming interviews.
- Placement analytics and visual charts.
- Resume management.
- Cloud deployment.

## Author

**Rashmi Nayak**

GitHub: [rashmii5](https://github.com/rashmii5)

---

Built as a personal project to practice Java, Spring Boot, REST APIs, database integration, and frontend development.
