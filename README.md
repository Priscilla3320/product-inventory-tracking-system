# Product Inventory Tracking System

A console-based inventory management application built using Java, JDBC, and MySQL to manage product records efficiently.

## Features

- Add new products
- View all available products
- Search for products
- Filter products based on available criteria
- Track low-stock products
- Update existing product details
- Delete product records
- Store and retrieve data using MySQL

## Technology Stack

- **Language:** Java
- **Database:** MySQL
- **Connectivity:** JDBC
- **Driver:** MySQL Connector/J
- **IDE:** Visual Studio Code

## Project Structure

```text
product-inventory-tracking-system/
├── Main.java
├── Product.java
├── ProductServices.java
├── DataBaseHelper.java
├── lib/
│ └── mysql-connector-j-9.7.0.jar
└── README.md
```

## Prerequisites

- Java Development Kit (JDK)
- MySQL Server
- MySQL Connector/J
- Visual Studio Code (optional)

## Database Setup

1. Start your MySQL server.
2. Create the database configured in `DataBaseHelper.java`.
3. Create the product table with the columns expected by the Java application.
4. Configure your database connection details.

Example:

```sql
CREATE DATABASE inventory;
```

Use your actual database name if it differs from `inventory`.

## Database Configuration

Configure the JDBC URL, username, and password in `DataBaseHelper.java`.

For better security, use environment variables instead of hardcoding your password.

```java
String url = "jdbc:mysql://localhost:3306/inventory";
String user = System.getenv("DB_USER");
String password = System.getenv("DB_PASSWORD");
```

Set `DB_USER` and `DB_PASSWORD` in your local environment before running the application.

**Never commit database passwords or other secrets to GitHub.**

## How to Run

1. Clone or download this repository.
2. Open the project folder in VS Code.
3. Start MySQL Server.
4. Create the database and required table.
5. Configure the MySQL Connector/J JAR in the Java classpath.
6. Set your database environment variables.
7. Compile and run the application.

Example commands for Windows, assuming the JAR is in the `lib` folder:

```bash
javac -cp ".;lib/mysql-connector-j-9.7.0.jar" Main.java Product.java ProductServices.java DataBaseHelper.java
```

```bash
java -cp ".;lib/mysql-connector-j-9.7.0.jar" Main
```

## Learning Outcomes

- Practiced Java object-oriented programming.
- Implemented JDBC connectivity with MySQL.
- Performed database CRUD operations.
- Practiced SQL-based data management.
- Organized Java code into multiple classes.
- Used Git and GitHub for version control.

## Future Enhancements

- Build REST APIs using Spring Boot.
- Improve input validation and exception handling.
- Add a graphical user interface.
- Enhance inventory reporting.

## Author

**Priscilla P**

GitHub: [Priscilla3320](https://github.com/Priscilla3320)

