# Online Complaint Management System using Java

![Java](https://img.shields.io/badge/Java-17-orange)
![OOP](https://img.shields.io/badge/Concepts-OOP-blue)
![File Handling](https://img.shields.io/badge/Storage-File%20Based-green)
![Project Type](https://img.shields.io/badge/Project-Console%20Application-purple)

## 📌 Project Overview

The **Online Complaint Management System using Java** is a console-based enterprise-style application developed using Java Object-Oriented Programming principles.

The system allows users to register complaints, track complaint status, and receive resolutions. Administrators can manage complaints, assign tasks, update priorities, change complaint status, and close complaints.

This project demonstrates how real-world complaint workflow systems work in organizations such as customer support departments, colleges, housing societies, IT service desks, and government grievance portals.

---

# 🎯 Problem Statement

Traditional complaint handling systems often depend on manual registers, emails, or spreadsheets.

This creates problems such as:

- Difficulty tracking complaints
- Delayed responses
- Lack of transparency
- No proper complaint history
- Poor communication between users and administrators

This project provides a structured digital solution for managing complaints efficiently.

---

# 💡 Solution

The Online Complaint Management System provides:

- User registration and authentication
- Complaint submission
- Unique complaint ID generation
- Category and priority assignment
- Complaint tracking
- Admin management dashboard
- Status updates
- Resolution management
- Feedback collection
- File-based data persistence

---

# 🚀 Features

## 👤 User Module

Users can:

- Register an account
- Login securely
- Submit complaints
- Select complaint category
- Set complaint priority
- View submitted complaints
- Track complaint status
- Provide feedback
- Close resolved complaints


## 🛡️ Admin Module

Administrators can:

- Login using admin credentials
- View all complaints
- Search complaints
- Assign complaints
- Update complaint priority
- Change complaint status
- Add resolution details
- Manage complaint workflow


---

# 🔄 Complaint Lifecycle

```
Complaint Submitted
        |
        ↓
Open
        |
        ↓
Assigned
        |
        ↓
In Progress
        |
        ↓
Resolved
        |
        ↓
User Feedback
        |
        ↓
Closed
```

---

# 🏗️ Project Architecture

```
Online Complaint Management System

                Main.java
                    |
        -------------------------
        |                       |
 User Module              Admin Module
        |                       |
        -------------------------
                    |
             Service Layer
                    |
        -------------------------
        |                       |
 UserService          ComplaintService
        |                       |
        -------------------------
                    |
          Repository Layer
                    |
        -------------------------
        |                       |
 UserRepository   ComplaintRepository
                    |
              File Storage
                    |
              data/*.txt
```

---

# 🛠️ Technologies Used

## Programming Language

- Java

## Concepts Used

- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Constructors
- Enums
- ArrayList
- Exception Handling
- File Handling
- Date and Time API
- Modular Programming


## Tools

- Java JDK
- Visual Studio Code
- Git
- GitHub

---

# 📂 Project Structure

```
Online-Complaint-Management-System-Java

│
├── src
│
│   ├── model
│   │   ├── User.java
│   │   ├── Complaint.java
│   │   ├── ComplaintStatus.java
│   │   ├── ComplaintPriority.java
│   │   └── ComplaintCategory.java
│
│   ├── service
│   │   ├── UserService.java
│   │   └── ComplaintService.java
│
│   ├── repository
│   │   ├── UserRepository.java
│   │   └── ComplaintRepository.java
│
│   ├── utility
│   │   └── FileManager.java
│
│   └── main
│       └── Main.java
│
├── data
│   ├── users.txt
│   └── complaints.txt
│
├── screenshots
│
├── docs
│
├── outputs
│
├── README.md
│
└── .gitignore
```

---

# ⚙️ How To Run

## Requirements

Install:

- Java Development Kit (JDK 17 or above)
- VS Code / IntelliJ IDEA / Eclipse


## Run using Terminal

Navigate to project folder:

```
cd Online-Complaint-Management-System-Java
```

Compile:

```
javac -d bin src/model/*.java src/repository/*.java src/service/*.java src/utility/*.java src/main/Main.java
```

Run:

```
java -cp bin main.Main
```

---

# 🔑 Default Admin Login

```
Email:
admin@cms.com

Password:
admin123
```

---

# 🖥️ Sample Workflow

## User Registration

```
Name:
Rahul Sharma

Email:
rahul@gmail.com

Password:
12345

Registration Successful
```

---

## Complaint Submission

```
Title:
Internet Connection Issue

Description:
WiFi is not working properly.

Category:
Technical

Priority:
High
```

Output:

```
Complaint Submitted Successfully

Complaint ID:
CMP8F29A1
```

---

## Admin Action

Admin logs in:

```
Email:
admin@cms.com

Password:
admin123
```

Admin updates:

```
Status:
In Progress

Resolution:
Network issue fixed.
```

---

# 🧪 Testing Performed

| Test Case | Result |
|---|---|
| User Registration | Passed |
| Duplicate Email Check | Passed |
| User Login | Passed |
| Admin Login | Passed |
| Complaint Submission | Passed |
| Complaint ID Generation | Passed |
| Status Update | Passed |
| Priority Update | Passed |
| Resolution Addition | Passed |
| Feedback Submission | Passed |
| File Storage | Passed |


---

# 🌍 Industry Relevance

Complaint management systems are widely used in:

- Customer support platforms
- Universities and colleges
- Housing societies
- Government grievance systems
- Banking support systems
- Telecom companies
- IT help desks
- Employee HR portals

The project represents a simplified version of real enterprise workflow management applications.

---

# 🔮 Future Enhancements

Future improvements:

- JDBC integration with MySQL
- REST API using Spring Boot
- Web-based frontend
- JavaFX/Swing GUI
- Email notifications
- Complaint analytics dashboard
- AI-based complaint categorization
- Chatbot integration
- SLA monitoring
- Role-based permissions


---

# 🎓 Learning Outcomes

Through this project, I learned:

- Designing Java applications using OOP
- Creating modular software architecture
- Managing application workflows
- Implementing file persistence
- Building service and repository layers
- Handling user authentication
- Designing real-world business logic


---

# 👨‍💻 Author

Yashika Aggarwal

Java Developer | Backend Development Enthusiast

---

# ⭐ Project Highlights

✅ Complete Java OOP Application  
✅ Enterprise-style Architecture  
✅ File-Based Data Persistence  
✅ Role-Based Access Control  
✅ Complaint Workflow Management  
✅ GitHub Portfolio Project  

---

If you like this project, consider giving it a ⭐ on GitHub.