# Unit IV: JDBC (Java Database Connectivity)

**Topics in this note:** Ways to connect to a database, JDBC, JDBC driver Types 1 to 4, setting up MySQL, running SQL commands (create database, use database, create table, insert, select, update, delete) from Java, and complete Java programs.

------

## 1. Why do we need to connect Java to a database?

Think about a college. It has thousands of student records: name, roll number, marks.

1. If we keep this data inside a Java program (in variables or arrays), it disappears when the program stops.
2. If we keep it in a text file, searching and changing it becomes slow and difficult.
3. A **database** stores data safely in tables. It can search, sort, and change data very fast, and many users can use it at the same time.

So real applications (college software, banking, shopping websites) keep their data in a database. The Java program only **asks** the database for data, and **gives** data to it.

The question is: **how does a Java program talk to a database?** The answer is JDBC.

------

## 2. Different ways to connect to a database

Many technologies exist to connect a program to a database. Each one is mainly used in a different language or platform.

| Technology        | Full name                             | Used with                                              | Short note                                           |
| ----------------- | ------------------------------------- | ------------------------------------------------------ | ---------------------------------------------------- |
| **JDBC**          | Java Database Connectivity            | Java                                                   | The Java standard. This is our topic.                |
| **ODBC**          | Open Database Connectivity            | Mostly C/C++ programs, Windows tools (Excel, Power BI) | A general standard, started by Microsoft and others. |
| **OLE DB**        | Object Linking and Embedding Database | Microsoft (Windows) programs                           | Older Microsoft technology. Mostly outdated now.     |
| **ADO.NET**       | ActiveX Data Objects for .NET         | C#, VB.NET (.NET)                                      | The .NET version of JDBC.                            |
| **Python DB-API** | Database API for Python               | Python                                                 | Libraries such as `sqlite3` follow this.             |
| **PDO**           | PHP Data Objects                      | PHP                                                    | Standard database layer in PHP.                      |

**How to remember:** The idea is the same everywhere. Each language has its own "standard way" to talk to databases. For Java, it is JDBC. For C and Windows tools, it is ODBC. For .NET, it is ADO.NET.

**ODBC and JDBC are related.** In the early days of Java, there were very few JDBC drivers but many ODBC drivers. So Java created a special driver (the Type 1 driver, explained later) that converts JDBC calls into ODBC calls. This way Java could use all the existing ODBC drivers.

**Technologies built on top of JDBC:** Hibernate, JPA and Spring JdbcTemplate use JDBC inside. They help you work with Java objects instead of writing SQL. You will learn them later; JDBC is the base.

------

## 3. What is JDBC?

**JDBC** means **Java Database Connectivity**. It is a standard Java API (a set of classes and interfaces) that lets a Java program:

1. Connect to a database,
2. Send SQL commands to it,
3. Receive and use the results.

### Real-life example: the USB-C port

1. Every modern phone has a USB-C port. It is a **standard**.
2. Any charger or cable that follows this standard will fit.
3. JDBC is like that standard port. We write our Java code once, following the JDBC standard.
4. The **driver** is like the cable that connects this standard port to one particular database (MySQL, Oracle, and so on).
5. If we change the database, we change the driver (and the URL). Most of our Java code stays the same.

### Important points

1. JDBC classes are in the packages `java.sql` and `javax.sql`.
2. Most JDBC items (`Connection`, `Statement`, `ResultSet`) are **interfaces**. They only define the rules. The **driver** provides the real classes that follow these rules. This is why we always need a driver.

------

## 4. JDBC architecture and main components

The flow of a JDBC program is:

```
Java Application  -->  JDBC API  -->  DriverManager  -->  JDBC Driver  -->  Database
```

1. Our application talks only to the JDBC API.
2. `DriverManager` finds the correct driver for the URL we give.
3. The driver talks to the database.

### Main components

| Component           | What it does                                      | Real-life comparison                       |
| ------------------- | ------------------------------------------------- | ------------------------------------------ |
| `DriverManager`     | Manages drivers and creates connections           | The operator who connects your phone call  |
| `Driver`            | Translates between Java and the database          | The translator                             |
| `Connection`        | The open line between Java and the database       | A phone call that is connected             |
| `Statement`         | Sends one SQL command to the database             | A message you speak on the call            |
| `PreparedStatement` | A safer and faster Statement, with `?` for values | A form with blank spaces to fill           |
| `CallableStatement` | Calls a stored procedure in the database          | Asking the database to run a saved routine |
| `ResultSet`         | The table of rows that comes back from SELECT     | The answer sheet you receive               |
| `SQLException`      | The error object when something goes wrong        | The error message                          |

------

## 5. JDBC driver types (Type 1 to Type 4)

A **driver** is the translator between JDBC (Java) and the database. There are four ways to build this translator. They are called Type 1, Type 2, Type 3 and Type 4.

**One example for all four:** You (the Java program) want to talk to a Japanese person (the database).

### Type 1: JDBC-ODBC Bridge driver

**Analogy:** You tell your message to a general agency. The agency translates it into a common language. A second translator then converts it into Japanese. Two translators, so it is slow.

**How it works:**

```
Java  -->  JDBC  -->  JDBC-ODBC Bridge  -->  ODBC driver  -->  Database
```

1. The bridge converts JDBC calls into ODBC calls.
2. ODBC must be installed on every client computer.
3. It is slow and depends on the platform (mostly Windows).
4. **Java removed this driver in Java 8.** Today it is only studied for theory.

### Type 2: Native-API driver

**Analogy:** You have a Japanese phrasebook app on your phone. It works only on phones where the app is installed.

**How it works:**

```
Java  -->  JDBC  -->  Type 2 driver  -->  Database's native library (C/C++)  -->  Database
```

1. The driver converts JDBC calls into calls of the database's own client library (written in C or C++). Example: Oracle OCI.
2. It is faster than Type 1.
3. The database's native library must be installed on every client computer, and it is platform dependent.

### Type 3: Network Protocol driver (Middleware driver)

**Analogy:** You send your message to a translation office in your city. The office knows many languages and passes your message to the right person.

**How it works:**

```
Java  -->  JDBC  -->  Type 3 driver  -->  Middleware server  -->  Database
```

1. The Java client sends JDBC calls over the network to a **middleware server**.
2. The middleware server converts them into the database's language.
3. The client side is pure Java, so nothing needs to be installed on the client.
4. One middleware server can work with many different databases.
5. Disadvantage: an extra server must be set up and maintained, and the extra step makes it a bit slower.

### Type 4: Thin driver (Pure Java driver)

**Analogy:** You have learned Japanese yourself. You talk to the person directly, with no middle person.

**How it works:**

```
Java  -->  JDBC  -->  Type 4 driver  -->  Database
```

1. The driver is fully written in Java.
2. It converts JDBC calls directly into the database's own network protocol.
3. It is the **fastest** and the **most used** driver today.
4. It is platform independent. You only add the driver JAR file to your project.
5. Disadvantage: you need a separate driver for each database. Examples: MySQL Connector/J, Oracle thin driver.

### Comparison table

| Point                   | Type 1            | Type 2                | Type 3                    | Type 4             |
| ----------------------- | ----------------- | --------------------- | ------------------------- | ------------------ |
| Name                    | JDBC-ODBC Bridge  | Native-API            | Network Protocol          | Thin / Pure Java   |
| Written in              | Java + ODBC (C)   | Java + native (C/C++) | Pure Java client + server | Pure Java          |
| Needs install on client | ODBC driver       | Native library        | Nothing                   | Nothing (only JAR) |
| Speed                   | Slowest           | Faster than Type 1    | Medium                    | Fastest            |
| Platform independent    | No                | No                    | Yes (client)              | Yes                |
| Extra server needed     | No                | No                    | Yes                       | No                 |
| Status today            | Removed in Java 8 | Rarely used           | Rarely used               | **Most used**      |

**Which one should we use?** Type 4. In this note, MySQL Connector/J is a Type 4 driver.

------

## 6. Setting up MySQL so that Java can connect

Our Java program connects to MySQL over the **network**, even when both are on the same computer. MySQL must be **running** and **listening on a port**. The default port of MySQL is **3306**.

**Analogy:** MySQL is a shop. The port number is the shop's door number. The shop must be open (service running), and the door must be unlocked (port listening), otherwise no customer (Java program) can enter.

### Step 1: Install MySQL Server

1. Install MySQL Server (MySQL Community Server).
2. During installation you set a password for the user `root`. **Remember this password.** We use it in our Java programs.

### Step 2: Make sure the MySQL service is running

1. **Windows:** Open the Services app and check that the service named `MySQL80` (or similar) is **Running**. You can also use the command `net start MySQL80` in a command prompt run as administrator.
2. **Linux:** `sudo systemctl start mysql` (the service name may be `mysqld` on some systems). To check, use `sudo systemctl status mysql`.

### Step 3: Check that MySQL is listening on port 3306

1. **Windows:** `netstat -an | findstr 3306`
2. **Linux:** `ss -ltn | grep 3306`
3. Inside MySQL: `SHOW VARIABLES LIKE 'port';`

If you see port 3306 in the list with the word `LISTEN` (or `LISTENING`), MySQL is ready.

### Step 4: Check the MySQL configuration file (only if there is a problem)

The settings are in a file called `my.ini` (Windows) or `my.cnf` / `mysqld.cnf` (Linux). In the `[mysqld]` section, check these:

```ini
[mysqld]
port=3306
bind-address=127.0.0.1
```

1. `port=3306` is the port number MySQL listens on.
2. `bind-address=127.0.0.1` means MySQL accepts connections **only from the same computer**. This is fine when Java and MySQL are on the same computer.
3. If you want other computers (for example, a lab server and student PCs) to connect, set `bind-address=0.0.0.0`, and also allow port 3306 in the firewall.
4. Make sure the line `skip-networking` is **not** present. This setting turns off the network, so Java cannot connect.
5. After changing the file, **restart** the MySQL service.

### Step 5: (Good practice) Create a separate user

In real projects we do not use `root` in programs. We create a separate user. Log in to MySQL as root and run:

```sql
CREATE USER 'student'@'localhost' IDENTIFIED BY 'student123';
GRANT ALL PRIVILEGES ON college.* TO 'student'@'localhost';
FLUSH PRIVILEGES;
```

This user can create and use only the database named `college`. For simple lab work, using `root` is also fine.

### Step 6: Add the driver JAR to your Java project

1. Download **MySQL Connector/J** (the Type 4 driver) from the MySQL website. You get a file like `mysql-connector-j-x.x.x.jar`.
2. Keep the JAR in the same folder as your programs, or in a known place.
3. **Command line:** put the JAR on the classpath when you run.
   - Windows: `java -cp .;mysql-connector-j-x.x.x.jar ConnectTest`
   - Linux/Mac: `java -cp .:mysql-connector-j-x.x.x.jar ConnectTest`
4. **IDE (Eclipse, NetBeans, IntelliJ):** add the JAR as a library in the project settings.

Compiling needs no JAR (`javac ConnectTest.java`), because our code only uses the `java.sql` classes. The JAR is needed only when **running**.

------

## 7. The connection URL

```
jdbc:mysql://localhost:3306/college
```

| Part        | Meaning                                                      |
| ----------- | ------------------------------------------------------------ |
| `jdbc`      | This is a JDBC connection                                    |
| `mysql`     | The database type (this also tells which driver to use)      |
| `localhost` | The computer where MySQL runs (`localhost` means this same computer) |
| `3306`      | The port number                                              |
| `college`   | The name of the database                                     |

1. If the database does not exist yet, write the URL **without** the database name: `jdbc:mysql://localhost:3306/`
2. In our programs we also need a user name and a password: `DriverManager.getConnection(url, user, password)`

------

## 8. Steps of a JDBC program

**Analogy:** Calling your bank.

| Step | Bank call              | JDBC                                                         |
| ---- | ---------------------- | ------------------------------------------------------------ |
| 1    | Get your phone ready   | Load the driver (automatic since JDBC 4.0 if the JAR is on the classpath) |
| 2    | Dial and connect       | Create a `Connection` using `DriverManager.getConnection(...)` |
| 3    | Think of your question | Create a `Statement` (or `PreparedStatement`)                |
| 4    | Ask the question       | Execute the SQL command                                      |
| 5    | Listen to the answer   | Read the `ResultSet` (for SELECT) or the row count (for others) |
| 6    | Hang up                | Close the resources                                          |

**Note:** Older books write `Class.forName("com.mysql.cj.jdbc.Driver");` for step 1. With a new driver this line is not required, but it does no harm.

**try-with-resources:** In our programs we write `try ( ... )` and create the Connection, Statement and ResultSet inside the brackets. Java then closes them **automatically**, even if there is an error. This is like the phone call hanging up by itself.

------

## 9. Running SQL commands from Java

We use the same SQL commands we would type in MySQL. In Java, we put them inside a **String** and send them with `executeUpdate()` or `executeQuery()`.

| SQL work        | SQL command                         | Java method       |
| --------------- | ----------------------------------- | ----------------- |
| Create database | `CREATE DATABASE college`           | `executeUpdate()` |
| Use database    | `USE college`                       | `executeUpdate()` |
| Create table    | `CREATE TABLE students (...)`       | `executeUpdate()` |
| Insert values   | `INSERT INTO students VALUES (...)` | `executeUpdate()` |
| Read data       | `SELECT ... FROM students`          | `executeQuery()`  |
| Update values   | `UPDATE students SET ... WHERE ...` | `executeUpdate()` |
| Delete values   | `DELETE FROM students WHERE ...`    | `executeUpdate()` |

Points to remember:

1. `executeUpdate()` returns the **number of rows changed**. For commands like CREATE and USE it returns 0.
2. `executeQuery()` returns a **ResultSet**.
3. `execute()` can run any command. It returns `true` if the result is a ResultSet.
4. Do **not** put a semicolon `;` at the end of the SQL inside the Java string. It is not needed.
5. Send **one SQL command at a time**.

**Three ways to "use" a database:**

1. Write the database name in the URL (`.../college`). This is the most common way.
2. Run the command `USE college` using `executeUpdate()`.
3. Call `con.setCatalog("college");`

### The table we will use

The `students` table:

| id (INT, primary key) | name (VARCHAR 50) | marks (INT) |
| --------------------- | ----------------- | ----------- |
| 1                     | Asha              | 85          |
| 2                     | Ravi              | 72          |
| 3                     | Meena             | 91          |

------

## 10. Java programs

Change `your_password` in each program to your own MySQL password. Run the programs **in this order**.

### Program 1: Test the connection

**Purpose:** Check that Java, the driver and MySQL are all working. Do this first.

```java
import java.sql.*;

public class ConnectTest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/";   // only the server, no database yet
        String user = "root";
        String password = "your_password";

        try (Connection con = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected successfully!");
            System.out.println("Database product: " + con.getMetaData().getDatabaseProductName());
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}
```

**Expected output:**

```
Connected successfully!
Database product: MySQL
```

### Program 2: Create database, use it, and create a table

**Purpose:** Run `CREATE DATABASE`, `USE` and `CREATE TABLE` from Java.

```java
import java.sql.*;

public class CreateDatabaseAndTable {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/";   // no database name yet
        String user = "root";
        String password = "your_password";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement()) {

            // 1. Create the database
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS college");
            System.out.println("Database 'college' is ready.");

            // 2. Use the database (same as typing USE college; in MySQL)
            st.executeUpdate("USE college");
            System.out.println("Now using database 'college'.");

            // 3. Create the table
            String createTable = "CREATE TABLE IF NOT EXISTS students ("
                    + "id INT PRIMARY KEY, "
                    + "name VARCHAR(50) NOT NULL, "
                    + "marks INT)";
            st.executeUpdate(createTable);
            System.out.println("Table 'students' is ready.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

**Points:**

1. The URL has **no database name**, because the database does not exist yet.
2. `IF NOT EXISTS` stops an error if you run the program again.
3. `USE college` tells MySQL which database to work in for this connection.

**Expected output:**

```
Database 'college' is ready.
Now using database 'college'.
Table 'students' is ready.
```

### Program 3: Insert values

**Purpose:** Add rows to the table, in two ways.

```java
import java.sql.*;

public class InsertData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";   // now the database name is in the URL
        String user = "root";
        String password = "your_password";

        try (Connection con = DriverManager.getConnection(url, user, password)) {

            // Way 1: Statement (values are written directly inside the SQL text)
            try (Statement st = con.createStatement()) {
                int rows = st.executeUpdate("INSERT INTO students VALUES (1, 'Asha', 85)");
                System.out.println(rows + " row inserted using Statement");
            }

            // Way 2: PreparedStatement (safer: values are filled in later using ?)
            String sql = "INSERT INTO students (id, name, marks) VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 2);
                ps.setString(2, "Ravi");
                ps.setInt(3, 72);
                ps.executeUpdate();

                ps.setInt(1, 3);
                ps.setString(2, "Meena");
                ps.setInt(3, 91);
                ps.executeUpdate();

                System.out.println("2 more rows inserted using PreparedStatement");
            }

        } catch (SQLException e) {
            // Running this program a second time gives "Duplicate entry" because id is the primary key
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

**Points:**

1. The URL now has the database name `college`.
2. Way 1 (`Statement`) writes the values directly in the SQL text. Text values go inside single quotes `'Asha'`.
3. Way 2 (`PreparedStatement`) uses `?` as blanks. `setInt(1, ...)` fills the first `?`, `setString(2, ...)` fills the second `?`, and so on. **Numbering starts at 1.**
4. One PreparedStatement can be used again and again with new values.
5. If you run this program a second time, you will get a "Duplicate entry" error. This is correct. The `id` is a primary key, so the same id cannot be inserted twice.

**Expected output:**

```
1 row inserted using Statement
2 more rows inserted using PreparedStatement
```

### Program 4: Read data with SELECT

**Purpose:** Get rows from the table and print them.

```java
import java.sql.*;

public class SelectData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "your_password";

        try (Connection con = DriverManager.getConnection(url, user, password)) {

            // 1. Get all rows
            System.out.println("--- All students ---");
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT id, name, marks FROM students")) {

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    int marks = rs.getInt("marks");
                    System.out.println(id + "  " + name + "  " + marks);
                }
            }

            // 2. Get only some rows (marks above 80) using PreparedStatement
            System.out.println("--- Students with marks above 80 ---");
            String sql = "SELECT id, name, marks FROM students WHERE marks > ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 80);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getInt(3));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

**Points:**

1. `executeQuery()` gives a `ResultSet`.
2. The ResultSet cursor starts **before** the first row. Each `rs.next()` moves to the next row. It returns `false` when there are no more rows. That is why we use `while (rs.next())`.
3. We read a column by **name** (`rs.getString("name")`) or by **position** (`rs.getString(2)`). Positions start at 1.
4. Use the correct getter for the data type: `getInt()` for INT, `getString()` for text, `getDouble()` for decimals.

**Expected output:**

```
--- All students ---
1  Asha  85
2  Ravi  72
3  Meena  91
--- Students with marks above 80 ---
1  Asha  85
3  Meena  91
```

### Program 5: Update values

**Purpose:** Change the marks of one student.

```java
import java.sql.*;

public class UpdateData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "your_password";

        String sql = "UPDATE students SET marks = ? WHERE id = ?";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 95);   // new marks
            ps.setInt(2, 2);    // for the student with id 2

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println(rows + " row updated");
            } else {
                System.out.println("No student found with that id");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

**Points:**

1. **Never forget the `WHERE` part.** Without it, the UPDATE changes **every** row.
2. `executeUpdate()` returns the number of rows changed. If it returns 0, no student with that id was found.

**Expected output:**

```
1 row updated
```

### Program 6: Delete values

**Purpose:** Remove one student from the table.

```java
import java.sql.*;

public class DeleteData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "your_password";

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 3);   // delete the student with id 3

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println(rows + " row deleted");
            } else {
                System.out.println("No student found with that id");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

**Points:**

1. **Never forget the `WHERE` part.** Without it, DELETE removes **every** row.
2. To remove the whole table, the SQL is `DROP TABLE students`. To remove the whole database, it is `DROP DATABASE college`. Both are sent with `executeUpdate()`. Use them carefully. They cannot be undone.

**Expected output:**

```
1 row deleted
```

------

## 11. Statement vs PreparedStatement vs CallableStatement

| Point                   | Statement                | PreparedStatement             | CallableStatement           |
| ----------------------- | ------------------------ | ----------------------------- | --------------------------- |
| Use                     | Simple fixed SQL         | SQL with changing values      | Calling stored procedures   |
| Values                  | Joined into the SQL text | Set with `?` and `setXxx()`   | Set with `?` and `setXxx()` |
| Safe from SQL injection | **No**                   | **Yes**                       | Yes                         |
| Speed when repeated     | Slower                   | Faster (SQL is prepared once) | Fast                        |

### What is SQL injection?

Suppose a login program writes:

```java
String sql = "SELECT * FROM users WHERE name='" + name + "' AND pass='" + pass + "'";
```

If a user types `' OR '1'='1` as the password, the condition becomes always true, and the user can log in **without knowing the password**.

With a PreparedStatement we write `... WHERE name=? AND pass=?`. The typed text is treated only as data, never as SQL, so the trick does not work.

**Rule:** If a value comes from the user, always use `PreparedStatement`.

------

## 12. ResultSet in short

1. The default ResultSet is **forward-only** and **read-only**. We can only move forward using `next()`.
2. A **scrollable** ResultSet can also move backward (`previous()`) or jump to a row (`absolute()`).
3. An **updatable** ResultSet lets us change data through the ResultSet itself.
4. For most programs the default ResultSet is enough.

------

## 13. Transactions (short)

**Analogy:** You transfer Rs. 500 from account A to account B. There are two steps: subtract from A, then add to B. If the first step works but the second fails, the money disappears. So **both steps must happen together, or neither.**

1. By default, JDBC saves every command at once (auto-commit).
2. For a transaction, turn auto-commit off, run the commands, then `commit()`. If anything fails, `rollback()` cancels all the steps.

```java
con.setAutoCommit(false);
try {
    st.executeUpdate("UPDATE accounts SET balance = balance - 500 WHERE id = 1");
    st.executeUpdate("UPDATE accounts SET balance = balance + 500 WHERE id = 2");
    con.commit();      // save both changes
} catch (SQLException e) {
    con.rollback();    // cancel both changes
}
```

(Transactions need a table engine that supports them. MySQL's default engine, InnoDB, does.)

------

## 14. Common errors and how to fix them

| Error message                                   | Reason                                             | Fix                                                          |
| ----------------------------------------------- | -------------------------------------------------- | ------------------------------------------------------------ |
| `No suitable driver found for jdbc:mysql://...` | The driver JAR is not on the classpath             | Add the JAR (see Step 6 in section 6)                        |
| `Communications link failure`                   | MySQL is not running, or the port or host is wrong | Start the MySQL service, and check port 3306                 |
| `Access denied for user 'root'@'localhost'`     | Wrong user name or password                        | Check the user name and password                             |
| `Unknown database 'college'`                    | The database is not created yet                    | Run Program 2 first                                          |
| `Table 'college.students' doesn't exist`        | The table is not created yet                       | Run Program 2 first                                          |
| `Duplicate entry '1' for key 'PRIMARY'`         | That id is already in the table                    | Use a new id, or delete the old row                          |
| `Public Key Retrieval is not allowed`           | Some MySQL 8 setups need an extra URL option       | Use the URL `jdbc:mysql://localhost:3306/college?useSSL=false&allowPublicKeyRetrieval=true` (for lab use only) |

------

## 15. Quick revision points

1. JDBC is the Java standard to connect to databases. Its classes are in `java.sql`.
2. The driver is the translator between JDBC and the database.
3. Type 1: JDBC-ODBC bridge (slowest, removed). Type 2: native library (needs client install). Type 3: middleware server (extra server). **Type 4: pure Java, direct, fastest, most used.**
4. MySQL listens on port **3306** by default. The service must be running.
5. Steps: load driver, connect, create statement, execute, process result, close.
6. `executeQuery()` is for SELECT. `executeUpdate()` is for INSERT, UPDATE, DELETE and also CREATE, DROP, USE.
7. Use `PreparedStatement` when values come from the user. It stops SQL injection.
8. `rs.next()` moves to the next row. Column numbers start at 1.
9. Always use `WHERE` with UPDATE and DELETE.

------

## 16. Practice questions

**A. Theory**

1. What is JDBC? Why do we need a driver?
2. Name four technologies used to connect programs to databases.
3. Explain the four types of JDBC drivers with a diagram.
4. Compare Type 2 and Type 4 drivers.
5. Why was the Type 1 driver created, and why is it not used now?
6. Which port does MySQL use by default? What settings must be correct so that Java can connect to MySQL?
7. What is the difference between `Statement` and `PreparedStatement`? What is SQL injection?
8. What is the difference between `executeQuery()`, `executeUpdate()` and `execute()`?

**B. Find the output**

Use the `students` table from this note (after Programs 3, 5 and 6 are done: rows `1 Asha 85` and `2 Ravi 95`).

```java
ResultSet rs = st.executeQuery("SELECT name, marks FROM students WHERE marks > 90");
while (rs.next()) {
    System.out.println(rs.getString(1) + " " + rs.getInt(2));
}
```

1. What is printed? (Answer: `Ravi 95`)
2. What happens if we write `rs.getString(0)`? (Answer: an error, because column numbers start at 1)

**C. Lab exercises**

1. Create a table `books(id, title, price)`. Insert 4 books. Print all of them.
2. Print only the books with price above 300.
3. Increase the price of one book by 50. Print the table again.
4. Delete one book. Print the table again.
5. **Challenge:** Make a program with a menu (1. Insert, 2. Show all, 3. Update, 4. Delete, 5. Exit) using `Scanner` and `PreparedStatement`.

## Some More Exercises

Here are more exercises For the "find the output" and "find the error" questions, assume table starts with these 3 rows each time:

```
1   Asha    85
2   Ravi    72
3   Meena   91
```

SECTION A: SHORT QUESTIONS

1. Why is Class.forName() not needed in newer versions of JDBC?
2. What is the difference between executeQuery() and executeUpdate()?
3. Write the connection URL for a MySQL database named library, running on the same computer on port 3307.
4. What does the setting bind-address do in the MySQL configuration file?
5. What does it mean when rs.next() returns false?
6. Why should we close the Connection after the work is finished?
7. Which JDBC driver type needs an extra middleware server? Which type is pure Java and talks directly to the database?
8. Why is PreparedStatement safer than Statement?

SECTION B: FIND THE OUTPUT

Q1.
 ResultSet rs = st.executeQuery("SELECT name FROM students WHERE marks > 80");
 while (rs.next()) {
 System.out.println(rs.getString("name"));
 }

Q2.
 int n = st.executeUpdate("UPDATE students SET marks = 60 WHERE marks < 80");
 System.out.println(n);

Q3.
 int n = st.executeUpdate("DELETE FROM students");
 System.out.println(n);

Q4.
 ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM students");
 rs.next();
 System.out.println(rs.getInt(1));

Q5.
 PreparedStatement ps = con.prepareStatement("SELECT name FROM students WHERE id = ?");
 ps.setInt(1, 2);
 ResultSet rs = ps.executeQuery();
 rs.next();
 System.out.println(rs.getString(1));

Q6. What happens here?
 ResultSet rs = st.executeQuery("SELECT name FROM students");
 System.out.println(rs.getString("name"));

SECTION C: FIND THE ERROR

Each of these programs has one mistake. Find it and fix it.

E1.
 ps.setString(0, "Asha");

E2.
 st.executeUpdate("INSERT INTO students VALUES (4, Neha, 88)");

E3.
 st.executeQuery("INSERT INTO students VALUES (4, 'Neha', 88)");

E4. The program compiles without any problem, but when you run it you get "No suitable driver found for jdbc:mysql://localhost:3306/college". What did you forget?

E5. The program prints "Communications link failure". Write three different things you would check.

SECTION D: LAB EXERCISES

Use a new database called company with a table employees(empid, ename, salary, dept).

1. Write a program to create the database and the table.
2. Insert 5 employees using PreparedStatement.
3. Display all employees.
4. Display the employees with a salary above a value typed by the user. Use Scanner and PreparedStatement.
5. Give a 10 percent raise to all employees of one department. The department name is typed by the user. Print how many rows were changed.
6. Delete the employees whose salary is below an amount typed by the user. Print how many were deleted.
7. Print the total number of employees and the average salary. Use COUNT(*) and AVG(salary).
8. Display all employees sorted by salary from highest to lowest (ORDER BY salary DESC).
9. Search employees by the first letter of the name. If the user types A, show all names starting with A (use LIKE with the ? placeholder, and give the value "A%").
10. Insert employees in a loop. Keep asking the user for details until the user types 0 as the empid.
11. Print the table with column names as a heading row. Hint: use rs.getMetaData(), getColumnCount() and getColumnName().

SECTION E: HARDER EXERCISES

1. Menu program: make a menu with Insert, Show all, Update, Delete and Exit. Run it in a loop until the user chooses Exit. Use one method for each option.
2. Login check:
    a. Create a table users(username, password) and insert two users.
    b. Write a login program using PreparedStatement. Test it with a correct login, a wrong login, and the text ' OR '1'='1 as the password.
    c. Then write a second version that joins the text directly into the SQL using Statement. Test it with the same three inputs. What do you see? What is this problem called?
    d. Do part c only on your practice database, never on a real one.
3. Money transfer with a transaction:
    a. Create a table accounts(accid, balance) with 2 accounts.
    b. Write a transfer program that subtracts an amount from one account and adds it to the other.
    c. Turn auto-commit off. If either UPDATE changes 0 rows (for example, the account id does not exist), call rollback(). Otherwise call commit().
    d. Test it with a correct transfer and with a wrong account id. Check the balances after each test.

SECTION F: VIVA QUESTIONS (ask orally)

1. In one line, what is JDBC?
2. Why do we need a driver?
3. Which JDBC driver is used most today, and why?
4. What is the default port of MySQL?
5. Where do we write the name of the database in the URL?
6. What is a primary key, and what happened when we ran the insert program twice?
7. What can go wrong if we forget WHERE in a DELETE command?
8. What is SQL injection?
9. What is try-with-resources, and why do we use it?
10. What is the difference between commit() and rollback()?

ANSWER KEY (for Sections B and C)

B1. Asha and Meena, each on a new line.
 B2. 1 (only Ravi has marks below 80).
 B3. 3 (all three rows are deleted. This shows why WHERE is important).
 B4. 3.
 B5. Ravi.
 B6. It gives an SQLException, because the cursor is still before the first row. We must call rs.next() first.

E1. The parameter numbering starts at 1, not 0. Use ps.setString(1, "Asha").
 E2. The text value Neha is not inside single quotes. Write 'Neha'. Without quotes, MySQL thinks Neha is a column name.
 E3. executeQuery() is only for SELECT. For INSERT, use executeUpdate().
 E4. You did not add the MySQL driver JAR to the classpath when running. Run with -cp, for example: java -cp .;mysql-connector-j-x.x.x.jar ProgramName (on Linux or Mac use : instead of ;).
 E5. Check that the MySQL service is running, check that MySQL is listening on port 3306, and check that the host name and port in the URL are correct. Also check that skip-networking is not set in the configuration file.