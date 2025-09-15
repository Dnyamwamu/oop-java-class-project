# Farmer Management System (Java Swing + SQLite)

This is a simple desktop application for managing farmers and users.  
It uses **Java Swing** for the GUI and **SQLite** as the database backend.

---

## Features

- User authentication (login & signup)
- Admin and normal user roles
- Admin dashboard for managing users
- Farmer data management (extensible)
- SQLite database (auto-initialized on first run)

---

## Project Structure

Project/
├── src/farmersystem/ # Java source code
│ ├── db/ # Database utilities (DBUtil.java)
│ ├── model/ # Entity models (User.java, etc.)
│ ├── service/ # Business logic (UserService.java)
│ └── ui/ # GUI (LoginFrame.java, SignupFrame.java, dashboards)
├── resources/ # Static resources
│ └── farmer.png # Login image
├── lib/ # External libraries (e.g., SQLite JDBC)
└── README.md # This file

---

## Requirements

- Java JDK 21+ (or 17+ should also work)
- SQLite JDBC driver (place in `lib/` folder)  
  Download: https://github.com/xerial/sqlite-jdbc/releases

---

## Compilation

From the `Project` directory:

```bash
# Compile all sources into the 'out' folder
javac -d out -cp "lib/*" src/farmersystem/**/*.java src/farmersystem/*.java

## From the Project directory:
java -cp "out:lib/*:resources" farmersystem.ui.LandingFrame
```

## Database

SQLite database file (farmers.db) is automatically created in the project folder.

- Default admin account:
  Username: admin
  Password: admin123
