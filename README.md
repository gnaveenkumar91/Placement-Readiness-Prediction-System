## Project Title
Placement Readiness Prediction System

## Overview
The Placement Readiness Prediction System is a web-based application developed using Spring Boot to manage student profiles and evaluate their placement readiness based on academic performance and skill assessment scores.

The application allows users to add, view, update, and delete student records. It calculates a placement status using predefined conditions based on CGPA, aptitude, communication, mock interview, and resume scores.

## Key Features
- Add student details, including name, branch, CGPA, and skills.
- Record aptitude, communication, mock interview, and resume scores.
- Automatically calculate placement readiness status.
- View all students in a dashboard.
- Update existing student records.
- Delete student records with confirmation.
- Persist student information in a MySQL database.
- Display placement status with visual indicators.

## Placement Status Calculation
The application uses a **rule-based approach** to determine placement readiness.

| Condition | Placement Status |
|---|---|
| CGPA ≥ 7.5 and total assessment score ≥ 300 | Ready for Placement |
| CGPA ≥ 6.5 and total assessment score ≥ 220, but the first condition is not satisfied | Need Improvement |
| All other cases | High Risk |

The total assessment score is calculated as:

`Aptitude + Communication + Mock Interview + Resume`

**Note:** This implementation uses predefined business rules, not a trained machine learning model.

## Technology Stack
- **Language:** Java 21
- **Backend:** Spring Boot 3.5.14, Spring MVC
- **Persistence:** Spring Data JPA, Hibernate
- **Database:** MySQL
- **Frontend:** HTML, Thymeleaf, Bootstrap 5
- **Build Tool:** Maven
- **Libraries:** Lombok
- **Testing:** Spring Boot Starter Test

## Project Architecture
The application follows a layered architecture:

- **Controller:** Handles web requests and navigation.
- **Service:** Implements student management and placement status calculation.
- **Repository:** Uses Spring Data JPA for database operations.
- **Entity:** Represents student data and maps it to the database.
- **Thymeleaf Templates:** Render student lists, add forms, and update forms.

## Project Structure

```text
PlacementReadinessPredictionSystem/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/vcube/PlacementReadinessPredictionSystem/
│   │   │       ├── controller/
│   │   │       │   └── StudentController.java
│   │   │       ├── entity/
│   │   │       │   └── Student.java
│   │   │       ├── repository/
│   │   │       │   └── StudentRepository.java
│   │   │       ├── service/
│   │   │       │   └── StudentService.java
│   │   │       └── PlacementReadinessPredictionSystemApplication.java
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── students.html
│   │       │   ├── add-student.html
│   │       │   └── update-student.html
│   │       └── application.properties
│   └── test/
├── pom.xml
├── mvnw
└── mvnw.cmd
```

## Database Configuration

The application uses MySQL with the database name `springbootdb`.

Create the database:

```sql
CREATE DATABASE springbootdb;
```

Configure the connection in `src/main/resources/application.properties`:

```properties
spring.application.name=PlacementReadinessPredictionSystem

spring.datasource.url=jdbc:mysql://localhost:3306/springbootdb
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

server.port=8080

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password. The student table is mapped to `studentsdetails`, and Hibernate can create or update its schema with the configured `ddl-auto` setting.

Do not commit actual database passwords to a public repository.

## Prerequisites
- JDK 21
- MySQL Server
- Maven, or the included Maven Wrapper
- An IDE such as Eclipse or IntelliJ IDEA

## How to Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/gnaveenkumar91/Placement-Readiness-Prediction-System.git
   ```

2. Open the `PlacementReadinessPredictionSystem` directory, which contains `pom.xml`.

3. Create the MySQL database:

   ```sql
   CREATE DATABASE springbootdb;
   ```

4. Update the database username and password in `application.properties`.

5. Open a terminal in the directory containing `pom.xml`.

6. Run the application using Maven:

   ```bash
   mvn spring-boot:run
   ```

   Alternatively, on Windows, use the Maven Wrapper:

   ```bat
   mvnw.cmd spring-boot:run
   ```

7. Open the application in your browser:

   **http://localhost:8080/**

## Application Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/` | View all student records |
| GET | `/add` | Open the add-student form |
| POST | `/save` | Save a student record |
| GET | `/edit/{id}` | Open the update form for a student |
| POST | `/update` | Update an existing student |
| GET | `/delete/{id}` | Delete a student record |

These are Spring MVC page routes, not a REST API.

## Future Enhancements
- Integrate a machine learning model for data-driven placement predictions.
- Add authentication and role-based access control.
- Implement server-side validation and improved exception handling.
- Add search, filtering, and pagination.
- Create dashboards with placement statistics and charts.
- Add unit and integration tests.

## Author
**Naveen Kumar**

GitHub: https://github.com/gnaveenkumar91

## License
This project is intended for educational and portfolio purposes. Add a license file if you wish to specify formal reuse and distribution terms.
