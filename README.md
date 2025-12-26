# Mini_Project_SE

Java Swing + MySQL desktop application (NetBeans/Ant project) for a simple stock/sales management workflow.

## Tech

- Java (project is configured for Java 21)
- Swing (GUI)
- MySQL (JDBC)
- NetBeans + Ant (`build.xml`)

## Requirements

- JDK 21 (or adjust `nbproject/project.properties` `javac.source`/`javac.target`)
- MySQL Server running locally
- MySQL Connector/J (JDBC driver)

## Database setup

The application expects a MySQL database named `inventory` on `localhost:3306`.

Current connection settings are in [src/mini_project_se/MyConnection.java](src/mini_project_se/MyConnection.java):

- URL: `jdbc:mysql://localhost:3306/inventory`
- Username: `root`
- Password: empty

Create the database:

```sql
CREATE DATABASE inventory;
```

Note: a schema/seed `.sql` file is not included in this repository, so you will need to create/import the required tables yourself.

## MySQL JDBC driver

Download MySQL Connector/J and place the JAR at:

- `lib/mysql-connector-j-9.1.0.jar`

This repo is configured to reference the driver from `lib/` (relative path) so it works on any machine.

## Build & run (Ant)

From the project root:

- Build JAR: `ant clean jar`
- Run: `ant run`

The default entry point launches the login screen.

## Open in NetBeans

1. Open NetBeans
2. **File → Open Project…**
3. Select the project folder
4. Ensure the MySQL Connector/J is available at `lib/mysql-connector-j-9.1.0.jar`

## Notes for GitHub

- `build/`, `dist/`, and `nbproject/private/` are ignored via `.gitignore`.
- If you change DB credentials, avoid committing secrets.
