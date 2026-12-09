# Library Management System (Java)

A console-based Library Management System built in core Java using object-oriented programming.

## Features
- Add, remove, view and search books (by title or author)
- Add and view library members
- Issue and return books
- Borrow limit of 3 books per member
- Input validation and custom exception handling

## Concepts Used
- OOP: classes, encapsulation, constructors, `toString()` overriding
- Collections: `HashMap`, `ArrayList`
- Custom checked exception (`LibraryException`)
- Java Streams and lambdas (sorting and printing)
- Switch expressions (Java 14+)
- Separation of concerns: model classes (`Book`, `Member`), business logic (`Library`), UI (`Main`)

## Project Structure
```
LibraryManagementSystem/
├── src/
│   ├── Book.java
│   ├── Member.java
│   ├── Library.java
│   ├── LibraryException.java
│   └── Main.java
├── README.md
└── .gitignore
```

## How to Run
Requires JDK 14 or higher.

```bash
cd LibraryManagementSystem
mkdir out
javac -d out src/*.java
java -cp out Main
```

## Sample Menu
```
1. Add book
2. View all books
3. Search books
4. Add member
5. View members
6. Issue book
7. Return book
8. Remove book
0. Exit
```

## Possible Future Improvements
- Store data in a database using JDBC and MySQL
- Add due dates and fine calculation
- Convert to a REST API using Spring Boot
- Add unit tests with JUnit

## Author
Bhuvaneshwaran A
