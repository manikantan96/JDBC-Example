# 📘 JDBCExample – Java MySQL CRUD Demo

This project demonstrates basic **CRUD operations** (Create, Read, Update, Delete) using **Java JDBC** with a MySQL database. It connects to a local MySQL instance, creates a `users` table, inserts sample data, retrieves records, updates a user’s email, and deletes a user.

---

## 🚀 Features

- Connects to MySQL using JDBC
- Creates a table if it doesn't exist
- Inserts sample user data using `PreparedStatement`
- Retrieves and displays all users
- Updates a user's email
- Deletes a user by name
- Graceful error handling and resource cleanup

---

## 🛠 Requirements

- Java 8 or higher
- MySQL Server running locally
- MySQL JDBC Driver (Connector/J)
- IDE or terminal to run the program

---

## ⚙️ Setup Instructions

1. **Clone or copy the project files**

2. **Create a MySQL database**  
   Example:
   ```sql
   CREATE DATABASE testdb;
   ```

3. **Update DB credentials in the code**
   ```java
   private static final String JDBC_URL = "jdbc:mysql://localhost:3306/testdb";
   private static final String JDBC_USER = "root";
   private static final String JDBC_PASSWORD = "your_password";
   ```

4. **Add MySQL JDBC Driver to your project**  
   - If using Maven:
     ```xml
     <dependency>
       <groupId>mysql</groupId>
       <artifactId>mysql-connector-java</artifactId>
       <version>8.0.33</version>
     </dependency>
     ```
   - Or download the JAR manually and add it to your classpath.

5. **Run the program**  
   Compile and execute `JDBCExample.java` from your IDE or terminal.

---

## 📂 File Structure

```
JDBCExample/
├── JDBCExample.java
└── README.md
```

---

## 📋 Sample Output

```
✅ Connected to database!
✅ Inserted sample users!

📌 Users in DB:
1 | Alice | alice@example.com
2 | Bob   | bob@example.com

🔄 Rows updated: 1
❌ Rows deleted: 1

🔒 Connection closed.
```
---
