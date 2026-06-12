# 📚 Library Management System

## Project Overview

Library Management System is a Java-based console application developed to automate and simplify library operations such as managing books, registering members, issuing books, returning books, and tracking library inventory.

The system follows Object-Oriented Programming (OOP) principles including Inheritance, Abstraction, Encapsulation, and Polymorphism to ensure a clean and scalable design.

This project demonstrates strong understanding of Core Java concepts, Collections Framework, Method Overriding, Abstract Classes, Package Management, and Real-world Business Logic Implementation.

---

## Developed By

**Indira Priyadarshini Nayak**

---

## Technology Stack

* Java
* Object-Oriented Programming (OOP)
* Collections Framework (ArrayList)
* VS Code
* Command Line Interface (CLI)

---

## Project Structure

src/

├── main/

│ └── LibraryManagementSystem.java

├── model/

│ ├── Book.java

│ ├── Person.java

│ ├── StudentMember.java

│ └── FacultyMember.java

├── service/

│ └── LibraryService.java

├── util/

│ └── InputUtil.java

└── README.md

---

## Features

### Book Management

* Add new books to the library.
* Prevent duplicate Book IDs.
* Search books using Book ID.
* Display all books.
* Display only available books.

### Member Management

* Register Student Members.
* Register Faculty Members.
* Prevent duplicate Member IDs.
* Store member information efficiently.

### Book Issue Management

* Issue books to registered members.
* Verify member existence before issuing.
* Verify book availability.
* Prevent issuing already issued books.

### Book Return Management

* Return previously issued books.
* Validate book status before return.
* Update availability automatically.

---

## Object-Oriented Concepts Used

### Abstraction

Implemented using the abstract class:

* Person

### Inheritance

* StudentMember extends Person
* FacultyMember extends Person

### Polymorphism

Different member types implement their own borrowing rules through overridden methods.

### Encapsulation

Private fields with controlled access using Getter and Setter methods.

---

## Classes Description

### Book.java

Represents a book in the library.

Attributes:

* Book ID
* Title
* Author Name
* Issue Status

Responsibilities:

* Store book information
* Track availability

---

### Person.java

Abstract parent class for all library members.

Attributes:

* ID
* Name

Methods:

* getBorrowLimit()

---

### StudentMember.java

Represents student users.

Borrow Limit:

* 3 Books

---

### FacultyMember.java

Represents faculty users.

Borrow Limit:

* 5 Books

---

### LibraryService.java

Core business logic class.

Responsibilities:

* Add Books
* Register Members
* Search Books
* Search Members
* Issue Books
* Return Books
* View Books
* View Members

---

### LibraryManagementSystem.java

Application entry point.

Responsibilities:

* Display menu
* Handle user input
* Call service methods
* Manage application flow

---

## Menu Options

1. Add Book
2. Register Member
3. Search Book
4. Issue Book
5. Return Book
6. View All Books
7. View Available Books
8. View All Members

---

## Sample Workflow

Step 1:
Register a Student Member.

Step 2:
Add Books to the Library.

Step 3:
Search Books using Book ID.

Step 4:
Issue a Book to a Registered Member.

Step 5:
Return the Issued Book.

Step 6:
View Available Books and Library Inventory.

---

## Key Learning Outcomes

* Core Java Programming
* Package Management
* Collections Framework
* Object-Oriented Design
* Business Logic Development
* Real-world Project Structuring
* Console Application Development

---

## Future Enhancements

* Database Integration (MySQL)
* File Handling
* Fine Calculation System
* Book Reservation System
* Admin Authentication
* GUI using Java Swing / JavaFX
* Spring Boot REST API Integration

---

## Conclusion

The Library Management System is a robust Java console application designed to demonstrate practical implementation of Object-Oriented Programming concepts and library operations. The project provides a strong foundation for transitioning into advanced Java technologies such as JDBC, Spring Boot, REST APIs, and Enterprise Application Development.

© 2026 Indira Priyadarshini Nayak. All Rights Reserved.