📚 Library Management System (Servlet + JDBC + Oracle)

A simple Java web application built using HTML, Java Servlets, JDBC, and Oracle Database.
The project demonstrates a basic layered architecture with Beans, DAO, Service, and Servlet layers.

This application provides minimal functionality focused on adding and viewing books.

🎯 Project Objective

To understand and implement:

Java Servlets

JDBC connectivity with Oracle

MVC-style separation using DAO and Service layers

Basic HTML–Servlet interaction

🧩 Application Pages
Page	Description
Menu.html	Main menu page
AddBook.html	Add new book details
ViewBook.html	View all books
Failure.html	Operation failure page
Invalid.html	Invalid request page
🛠️ Technologies Used

Frontend: HTML

Backend: Java Servlets

Database: Oracle (JDBC)

Server: Apache Tomcat

IDE: Eclipse

🗂️ Project Structure
                                                                  LibraryManagementSystem/
                                                                  │
                                                                  ├── src/main/java
                                                                  │   └── com.kce.boot
                                                                  │       ├── bean
                                                                  │       │   ├── AuthorBean.java
                                                                  │       │   └── BookBean.java
                                                                  │       │
                                                                  │       ├── dao
                                                                  │       │   ├── AuthorDAO.java
                                                                  │       │   └── BookDAO.java
                                                                  │       │
                                                                  │       ├── service
                                                                  │       │   └── Administrator.java
                                                                  │       │
                                                                  │       ├── servlets
                                                                  │       │   ├── MainServlet.java
                                                                  │       │   └── ViewServlet.java
                                                                  │       │
                                                                  │       └── util
                                                                  │           └── DBUtil.java
                                                                  │
                                                                  ├── src/main/webapp
                                                                  │   ├── AddBook.html
                                                                  │   ├── Menu.html
                                                                  │   ├── ViewBook.html
                                                                  │   ├── Failure.html
                                                                  │   ├── Invalid.html
                                                                  │
                                                                  └── README.md

🧠 Layer Explanation
🔹 Bean Layer

BookBean, AuthorBean

Used to store and transfer data

🔹 DAO Layer

BookDAO, AuthorDAO

Handles all database operations

🔹 Service Layer

Administrator

Contains business logic

🔹 Servlet Layer

MainServlet – handles main actions

ViewServlet – retrieves and displays book data

🔹 Utility

DBUtil – manages Oracle DB connection

🗄️ Database Setup (Oracle)
Book Table
Author Table

🔌 JDBC Configuration

Oracle connection is handled in DBUtil.java:

DriverManager.getConnection(
    "jdbc:oracle:thin:@localhost:1521:XE",
    "username",
    "password"
);


Ensure:

Oracle DB is running

ojdbc driver is added to the project

▶️ How to Run the Project

Import project into Eclipse

Add Oracle JDBC driver

Configure Apache Tomcat

Start the server

Open browser and visit:

http://localhost:8080/LibraryManagementSystem/Menu.html

#Screenshots


<img width="800" height="408" alt="image" src="https://github.com/user-attachments/assets/4bbd8e57-c352-465a-b817-c3be83dae41b" />


<img width="762" height="440" alt="image" src="https://github.com/user-attachments/assets/1db5f0f5-83ac-48ec-a73e-d17910aeb302" />


<img width="804" height="402" alt="image" src="https://github.com/user-attachments/assets/47c4a110-d16b-499a-b3fa-d8d11e608cb9" />


<img width="773" height="404" alt="image" src="https://github.com/user-attachments/assets/9d8347b1-ee99-4f99-a185-c5ca8838d46d" />




🚧 Limitations

No authentication

No CSS styling

No update/delete functionality

Minimal validation

(Designed intentionally for learning purposes.)


👨‍💻 Author

Nirmaladevi S
Java Web Development Learner 🚀
