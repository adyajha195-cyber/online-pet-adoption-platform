# Online Pet Adoption Platform

A Java Swing desktop application developed to simplify and manage the pet adoption process using Java, JDBC, and MySQL.

## Table of Contents
1. Overview
2. Features
3. Technology Stack
4. Project Structure
5. Database Design
6. Setup and Installation
7. Database Configuration
8. Compile and Run
9. Testing
10. Business Rules
11. Security
12. Team Contributions

## 1. Overview

The Online Pet Adoption Platform is a desktop-based application developed using Java Swing for its graphical user interface and MySQL for database storage.

The application follows a layered architecture that separates the frontend, backend services, database access objects (DAOs), and data models.

JDBC is used to establish communication between the Java application and the MySQL database.

The project aims to provide a platform for managing pet listings, adoption applications, and administrative operations.

## 2. Features

### Adopter
- Browse available pets.
- View pet information.
- Submit adoption applications.
- View adoption application status where supported by the current implementation.

### Shelter
- Manage pet listings where supported by the current implementation.
- Participate in the pet adoption workflow through available dashboard functionality.

### Administrator
- Access the Admin Dashboard.
- Manage pet listings.
- Review adoption applications.
- Approve or reject pet listings and adoption requests.

*Note: Feature availability depends on the current implementation and integration status.*

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java (JDK 17+) | Application development |
| Java Swing | Graphical user interface |
| JDBC | Database connectivity |
| MySQL | Database management |
| MySQL Connector/J | JDBC driver |
| Git & GitHub | Version control and collaboration |

## 4. Project Structure

```text
online-pet-adoption-platform/
│
├── src/
│   ├── frontend/
│   │   ├── MainFrame.java
│   │   ├── views/
│   │   │   ├── LoginView.java
│   │   │   ├── UserDashboardView.java
│   │   │   ├── AdminDashboardView.java
│   │   │   └── ApplicationFormDialog.java
│   │   ├── components/
│   │   │   └── PetCard.java
│   │   └── utils/
│   │       └── UITheme.java
│   │
│   ├── backend/
│   │   └── Service interfaces and implementations
│   │
│   ├── database/
│   │   └── DatabaseConnection, DAO classes and tests
│   │
│   └── model/
│       └── Application models and shared definitions
│
├── sql/
│   └── pet_online_adoption.sql
│
├── lib/
│   └── mysql-connector-j JAR
│
├── db.properties.example
├── .gitignore
└── README.md
```

## 5. Database Design

The SQL database setup script is located at:

`sql/pet_online_adoption.sql`

Database name: `pet_adoption`

The database includes the following tables:

| Table | Purpose |
|---|---|
| Users | Stores user account information and roles |
| Pets | Stores pet details and listing information |
| AdoptionApplications | Stores adoption applications and their statuses |
| Messages | Stores communication between users |
| Settings | Stores application settings |

**Important:** The SQL script drops and recreates the `pet_adoption` database. Running it again may delete existing data. Back up important data before executing the script.

## 6. Setup and Installation

### Prerequisites

Install or prepare the following:

- JDK 17 or later
- MySQL Server
- MySQL Workbench or another MySQL client
- MySQL Connector/J
- Git (if cloning the repository)

### Clone the Repository

Open a terminal and run:

```bash
git clone https://github.com/adyajha195-cyber/online-pet-adoption-platform.git
cd online-pet-adoption-platform
```

### Set Up the Database

1. Open MySQL Workbench.
2. Open `sql/pet_online_adoption.sql`.
3. Execute the SQL script.
4. Confirm that the `pet_adoption` database and its tables have been created.

Remember that the script recreates the database, so do not run it against data you need to preserve.

## 7. Database Configuration

Database credentials are not hardcoded in the Java source code.

The application reads database configuration from a local `db.properties` file or environment variables.

### Option A: Using db.properties (Recommended)

1. Locate `db.properties.example` in the project root.
2. Create a copy of the file.
3. Rename the copied file to `db.properties`.
4. Open `db.properties` and enter your local MySQL credentials.

Example:

```properties
db.url=jdbc:mysql://localhost:3306/pet_adoption
db.user=root
db.password=your_local_mysql_password
```

Replace the example password with your own local MySQL password.

**Important:**
- `db.properties` is included in `.gitignore`.
- Never commit or upload your actual `db.properties` file to GitHub.
- Only `db.properties.example` should be shared in the repository.

### Option B: Using Environment Variables

Windows PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/pet_adoption"
$env:DB_USER = "root"
$env:DB_PASSWORD = "your_local_mysql_password"
```

macOS / Linux:

```bash
export DB_URL="jdbc:mysql://localhost:3306/pet_adoption"
export DB_USER="root"
export DB_PASSWORD="your_local_mysql_password"
```

Environment variables take priority over values in `db.properties`.

If the required database password is not configured, the application should report a configuration error instead of using a hardcoded default password.

## 8. Compile and Run

Run the following commands from the project's root directory.

### Compile the Java Files

**Windows PowerShell:**

```powershell
javac -d out -cp "lib/*" (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

**macOS / Linux:**

```bash
javac -d out -cp "lib/*" $(find src -name '*.java')
```

### Launch the Application

**Windows:**

```powershell
java -cp "out;lib/*" frontend.MainFrame
```

**macOS / Linux:**

```bash
java -cp "out:lib/*" frontend.MainFrame
```

Before launching, make sure:

- MySQL Server is running.
- The `pet_adoption` database has been created.
- Database credentials are configured correctly.
- The MySQL Connector/J JAR is present in `lib/`.

## 9. Testing

The project includes DAO-level tests and database integration tests.

To compile the project, use the compilation command in Section 8.

Then run the database integration test:

**Windows:**

```powershell
java -cp "out;lib/*" database.DaoIntegrationTest
```

**macOS / Linux:**

```bash
java -cp "out:lib/*" database.DaoIntegrationTest
```

The integration test requires:
- A working MySQL connection.
- Correct database credentials.
- An initialized database schema.

Review the test output for successful and failed checks. Test results should be recorded based on the actual execution environment.

## 10. Business Rules

The application uses the following roles and status values:

- User roles: Admin, Shelter, Adopter
- Listing statuses: Pending, Approved, Rejected
- Pet statuses: Available, Adopted
- Adoption application statuses: Pending, Approved, Rejected
- Message statuses: Sent, Delivered, Read

The intended adoption workflow allows adopters to apply for approved and available pets. Duplicate applications for the same pet should be prevented.

The exact enforcement of these rules depends on the current service and DAO implementations.

## 11. Security

The project follows these security practices:

- Database credentials are stored outside the Java source code.
- Local database configuration is excluded from Git tracking.
- Parameterized SQL statements are used to help prevent SQL injection.
- Database resources should be properly managed and closed.
- Real database passwords must never be committed to GitHub.
- Demo credentials, if used, should only be used in local testing.

## 12. Team Contributions

| Team Member | Responsibility |

| Adya Jha | Database configuration, SQL queries, JDBC connectivity, DAO layer, login and adoption workflow integration, |
| Eshani | Backend development, service implementation, OOP concepts, business logic and exception handling |
| Rashi | Java Swing GUI, frontend development and user interface integration |
| Anuskha | Project presentation (PPT)  and integration testing,README and GitHub management|

## Academic Project

Developed as part of third-semester Computer Science coursework.

**Repository:** https://github.com/adyajha195-cyber/online-pet-adoption-platform
