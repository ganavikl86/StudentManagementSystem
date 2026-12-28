# Student Management System

## About the Project
The Student Management System is a web-based application developed using Java, JSP, Servlets, JDBC and MySQL. It helps manage student information through a simple and user-friendly interface.

## Features
- Student Registration
- Student Login
- Add Student Details
- View Student Details
- Update Student Information
- Delete Student Records
- Database Connectivity using JDBC

## Technologies Used

**Frontend:**
- HTML
- CSS
- JSP

**Backend:**
- Java
- Servlets
- JDBC

**Database:**
- MySQL

**Tools:**
- Eclipse IDE
- Apache Tomcat 10.1
- Git and GitHub

## Project Structure

## Project Structure

```text
StudentManagement/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── studentapp/
│
├── src/main/webapp/
│   ├── WEB-INF/
│   ├── css/
│   └── JSP Files
│
├── StudentManagement.war
└── Dockerfile
```

## Database Configuration

The application uses MySQL as its database.

1. Create a database named student_app.
2. Create the required student table.
3. Configure the database connection using environment variables.
4. Run the application using Apache Tomcat.

**Note:** Database credentials are not included in this repository.

## How to Run Locally

1. Clone this repository.
2. Import the project into Eclipse.
3. Configure Apache Tomcat 10.1.
4. Configure MySQL database credentials.
5. Run the project on the Tomcat server.

## Deployment

The application is being prepared for cloud deployment using Docker, Apache Tomcat and Railway.
