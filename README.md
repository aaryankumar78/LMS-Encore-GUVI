# LMS Encore – Learning Management System

**Learning Today, Leading Tomorrow**

LMS Encore is a Java-based web application developed as a B.Tech Computer Science Engineering college project. It provides a centralized platform where students can register, log in, explore courses, enroll in courses, view assignments, and submit their work. Administrators can manage courses, assignments, students, and enrollments.

## 📌 Project Overview

The main purpose of LMS Encore is to simplify academic activities by providing a single web-based platform for students and administrators.

Instead of managing course information and assignments manually, the system organizes these activities through a user-friendly interface connected to a MySQL database.

## ✨ Key Features

### 👨‍🎓 Student Module
- Student registration and login.
- Student dashboard with learning progress.
- View available courses.
- Enroll in courses.
- View course assignments.
- Submit assignments using text or file upload.
- View submitted assignments.
- Manage student profile.

### 👨‍💻 Admin Module
- Secure administrator login.
- Admin dashboard.
- Add, edit, and delete courses.
- Manage assignments.
- View registered students.
- View student enrollments.
- Manage academic information.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| JSP | Dynamic web pages |
| Jakarta Servlets | Request and response handling |
| JDBC | Database connectivity |
| MySQL | Database management |
| HTML5 | Web page structure |
| CSS3 | Styling and layout |
| JavaScript | Client-side functionality |
| Apache Tomcat 10.1 | Web application server |
| Maven | Project build and dependency management |
| Visual Studio Code | Development environment |

## 🏗️ System Architecture

The application follows a Java web application architecture.

```text
        Student / Administrator
                  |
                  v
           Web Interface
             (JSP)
                  |
                  v
         Jakarta Servlets
                  |
                  v
          Java Business Logic
                  |
                  v
             DAO Layer
                  |
                  v
              JDBC
                  |
                  v
            MySQL Database
```

## 🗄️ Database Design

The application uses MySQL for centralized data storage.

The main database tables include:

| Table Name | Description |
|---|---|
| Users | Stores student and administrator details |
| Courses | Stores course information |
| Enrollments | Stores student course enrollment records |
| Assignments | Stores assignment information |
| Submissions | Stores student assignment submissions |

## ⚙️ Installation and Setup

Follow these steps to run the project on your local computer.

### 1. Prerequisites

Install the following software:

- JDK 17
- Apache Tomcat 10.1
- MySQL Server
- MySQL Workbench
- Visual Studio Code
- Maven

### 2. Clone the Repository

Open the terminal and execute:

```bash
git clone https://github.com/YOUR_USERNAME/LMS-Encore.git
```

Move into the project directory:

```bash
cd LMS-Encore
```

### 3. Configure the Database

1. Start MySQL Server.
2. Open MySQL Workbench.
3. Create a database for LMS Encore.
4. Create the required tables using the project's SQL schema.
5. Update the database connection details in the project's database configuration.

Example database connection settings:

```text
Database: YOUR_DATABASE_NAME
Username: YOUR_MYSQL_USERNAME
Password: YOUR_MYSQL_PASSWORD
```

**Note:** Replace the example values with your local MySQL credentials. Never upload real database passwords to GitHub.

### 4. Configure Apache Tomcat

1. Install Apache Tomcat 10.1.
2. Configure Tomcat in your development environment.
3. Build the application.
4. Deploy the generated WAR file to Tomcat.
5. Start the Tomcat server.

For a Maven project, build using:

```bash
mvn clean package
```

### 5. Run the Application

Open your browser and visit:

```text
http://localhost:8080/LMSEncore/
```

The application context path may differ depending on the deployed project name.

## 🔄 Application Workflow

1. A student creates an account through the registration page.
2. The student logs in using their credentials.
3. The student dashboard displays learning information.
4. Students browse and enroll in available courses.
5. Students view assignments and submit their work.
6. The administrator logs in through the admin login page.
7. The administrator manages courses, assignments, students, and enrollments.

## 📸 Application Screenshots

The project includes the following user interface screens:

| Module | Screenshot |
|---|---|
| Student Login | Login page |
| Student Registration | Registration page |
| Student Dashboard | Student dashboard |
| Available Courses | Course listing |
| Assignment List | Assignment management |
| Submit Assignment | Assignment submission |
| Admin Login | Administrator login |
| Admin Dashboard | Admin dashboard |
| Manage Courses | Course management |

## 🧪 Testing

The following operations can be checked during project testing:

- Student registration and login.
- Course listing and enrollment.
- Administrator login.
- Course creation, editing, and deletion.
- Assignment creation and display.
- Assignment submission through text or file upload.
- Database connectivity and data retrieval.
- Access restrictions for student and administrator roles.

Actual test results should be recorded after executing these operations.

## 🔮 Future Enhancements

Some possible improvements for future versions include:

- Assignment grading and marks management.
- Student-teacher feedback system.
- Password reset functionality.
- Email and in-app notifications.
- Attendance management.
- Automated testing.
- Improved reporting and analytics.

## 🎯 Learning Outcomes

Through this project, we aim to demonstrate practical knowledge of:

- Core Java and Object-Oriented Programming.
- Encapsulation and other OOP concepts.
- JDBC database connectivity.
- MySQL database management.
- JSP and Jakarta Servlet development.
- HTTP request and response handling.
- Session management and role-based access.
- Java web application development and deployment.

## 👨‍💻 Project Information

**Project Name:** LMS Encore – Learning Management System

**Project Type:** Java Web Application

**Department:** Computer Science and Engineering

**Degree:** B.Tech

**University:** [GALGOTIAS UNIVERSITY]

**Developed By:** [AARYAN KUMAR]



## 📄 License

This project is developed for academic and educational purposes as part of a B.Tech Computer Science Engineering project.

---

⭐ **LMS Encore – Learning Today, Leading Tomorrow**

Thank you for visiting this project repository!
