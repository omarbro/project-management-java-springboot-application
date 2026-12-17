# Project Management System

[![CI](https://github.com/omarbro/project-management-java-springboot-application/actions/workflows/ci.yml/badge.svg)](https://github.com/omarbro/project-management-java-springboot-application/actions/workflows/ci.yml)

A web application for managing projects and team members, built with Java, Spring Boot and PostgreSQL. Users can create, edit and delete their own projects, assign team members, filter projects by date range and download PDF reports.

## Features

- Registration and login with Spring Security. Passwords are hashed with BCrypt.
- All pages need login, except the login and register pages.
- Create, read, update and delete projects. Only the owner can edit or delete a project.
- Assign several users to a project as members.
- Filter projects by start and end date.
- Download a project report as a PDF, made with JasperReports.
- REST API: `GET /api/v1/projects` returns projects as JSON. It returns member names only, never emails or passwords.
- CSRF protection on all forms. Logout and delete use POST.

## Tech Stack

- Backend: Java, Spring Boot 2.7.8, Spring Security
- Database: PostgreSQL, Spring Data JPA, Hibernate
- Frontend: Thymeleaf, HTML, CSS, Bootstrap
- Reporting: JasperReports
- Testing: JUnit 5, Mockito, MockMvc, Spring Security Test
- Build: Maven

## Screenshots

### Projects
All projects with members and a date range filter. Edit and Delete show only for the owner.

![Projects List](screenshots/project_list.png)

### Create a New Project
Form to add a project with name, dates, status and team members.

![Create Project](screenshots/create_project.png)

### PDF Report
Project report downloaded as a PDF.

![Project Report](screenshots/report.png)

### Welcome Page
The page a user sees after logging in.

![Welcome](screenshots/dashboard.png)

## Getting Started

### Prerequisites

- Java 17 or newer. Tested with Java 23.
- PostgreSQL 16
- Maven, or the included Maven wrapper `./mvnw`

### Setup

**1. Clone the repository**

```bash
git clone https://github.com/omarbro/project-management-java-springboot-application.git
cd project-management-java-springboot-application/demo
```

**2. Create the PostgreSQL database**

```bash
psql postgres
```

```sql
CREATE DATABASE "projMan";
\q
```

**3. Configure the database connection**

Open `src/main/resources/application.properties` and set your PostgreSQL username and password:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/projMan
spring.datasource.username=your_username
spring.datasource.password=your_password
```

**4. Run the application**

```bash
./mvnw spring-boot:run
```

Then open http://localhost:8080 and register a new user.

### Running the tests

```bash
./mvnw clean test
```

PostgreSQL must be running, because `DemoApplicationTests` starts the full application. The controller tests use MockMvc and a mocked repository, so they need no database.

## Project Structure

```
demo/
├── src/main/java/com/example/demo/
│   ├── DemoApplication.java              # Application entry point
│   ├── config/
│   │   ├── SecurityConfig.java           # Spring Security rules, login and logout
│   │   └── PasswordConfig.java           # BCrypt password encoder
│   ├── controller/
│   │   ├── LoginController.java          # Home page and login page
│   │   ├── RegCont.java                  # User registration
│   │   ├── ProjectController.java        # Project pages: list, filter, add, edit, delete, PDF report
│   │   ├── ProjectRestController.java    # REST API: GET /api/v1/projects (JSON)
│   │   └── UserApiController.java        # Page that shows user data from the public reqres.in API
│   ├── dto/
│   │   └── ProjectResponse.java          # JSON shape of the projects API, without emails or passwords
│   ├── model/
│   │   ├── Project.java                  # Project entity
│   │   ├── User.java                     # User entity
│   │   └── Report.java                   # Data for the PDF report
│   ├── repository/
│   │   ├── ProjectRepository.java        # Database access for projects
│   │   └── UserRepository.java           # Database access for users
│   └── service/
│       ├── ProjectService.java           # Business logic for projects
│       ├── UserService.java              # User registration and password hashing
│       ├── CustomUserDetailsService.java # Loads users from the database for login
│       └── ReportService.java            # PDF report generation with JasperReports
├── src/main/resources/
│   ├── templates/                        # Thymeleaf HTML pages
│   ├── projectreport.jrxml               # JasperReports report layout
│   └── application.properties            # App and database configuration
├── src/test/java/com/example/demo/
│   ├── DemoApplicationTests.java         # Checks that the application context starts
│   └── controller/
│       └── ProjectRestControllerTest.java # Checks the projects API never exposes emails or passwords
└── pom.xml                               # Maven dependencies
```

## Roadmap

Fixes and improvements planned next:

- Registering with a username that already exists shows a clear error instead of a 500 page.
- Forms accept only the fields they should, using form DTOs with validation.
- Business logic and ownership checks move from controllers to the service layer.
- Shared navbar as one Thymeleaf fragment, and old commented-out code removed.
- More tests: service unit tests, security tests and repository tests with Testcontainers.
- Docker, GitHub Actions CI and deployment to AWS.

## Author

**Omar Been Hasib**
MSc in Software Engineering, University of Oulu, Finland

- Email: hasib.omarbeen@gmail.com
- GitHub: [@omarbro](https://github.com/omarbro)
