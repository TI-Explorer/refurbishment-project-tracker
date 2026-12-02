# Refurbishment Project Tracker

A JavaFX desktop app for furniture flippers and other refurbishers to track each project's purchase price, material costs, labor hours, and expected sale price, all stored in a PostgreSQL database.

Built for **CSIS 643** at Liberty University.

## Features

- **Create projects** with a name, status, initial cost, and optional potential sell price
- **Log material costs** against a project (description and cost)
- **Log labor hours** against a project (hours worked and hourly rate)
- **View all projects** in a list; double-click a project to see its details and calculated profit
- **Input validation** in the controller layer, with clear error messages for empty, non-numeric, or negative values
- **Transactional inserts**: each save runs in a transaction and rolls back if anything fails
- **Parameterized SQL** (`PreparedStatement`) for every query to prevent SQL injection
- **Credentials kept out of source control**: database settings are read from a local `.env` file or environment variables

## Tech Stack

| Area | Technology |
|---|---|
| Language | Java (compiled for Java 11) |
| UI | JavaFX 21 |
| Database | PostgreSQL, accessed with JDBC (PostgreSQL driver 42.7.3) |
| Build | Maven |

## Architecture

The app follows a layered MVC + DAO structure under `src/main/java/com/ethanharainc/refurbishment_project_tracker/`:

```
App.java          Entry point; sidebar menu that swaps views into the main window
views/            JavaFX screens (create project, add material, add labor, view projects)
controllers/      Validate user input and pass clean data to the DAOs
database/         DAOs that run SQL, plus the connection and .env config loader
models/           Project, MaterialCost, and LaborLog classes, including cost and profit calculations
```

- `database/EnvConfig.java` loads `KEY=VALUE` settings from `.env`. Real environment variables take priority over the file.
- `database/databaseConnection.java` opens the JDBC connection using those settings and reports a clear error if any are missing.

## Setup & Installation

### 1. Prerequisites

- JDK 11 or newer
- Maven, or an IDE with Maven support such as NetBeans
- PostgreSQL, installed and running

### 2. Create the database and tables

Create a database (for example, `refurb_tracker`), then run:

```sql
CREATE TABLE project (
    project_id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    status VARCHAR(100),
    initial_cost NUMERIC(10, 2) NOT NULL DEFAULT 0.00,
    potential_sell_price NUMERIC(10, 2) DEFAULT 0.00
);

CREATE TABLE material_cost (
    material_id SERIAL PRIMARY KEY,
    project_id INTEGER REFERENCES project(project_id) ON DELETE CASCADE,
    description VARCHAR(255) NOT NULL,
    cost NUMERIC(10, 2) NOT NULL
);

CREATE TABLE labor_log (
    log_id SERIAL PRIMARY KEY,
    project_id INTEGER REFERENCES project(project_id) ON DELETE CASCADE,
    hours_worked NUMERIC(10, 2) NOT NULL,
    hourly_rate NUMERIC(10, 2) NOT NULL
);
```

Deleting a project automatically deletes its material costs and labor logs (`ON DELETE CASCADE`).

### 3. Add your database credentials

Create a file named `.env` inside the `Refurbishment_Project_Tracker/` folder (the folder containing `pom.xml`):

```
DB_URL=jdbc:postgresql://localhost:5432/refurb_tracker
DB_USER=postgres
DB_PASSWORD=your_password_here
```

`.env` is listed in `.gitignore`, so your password is never committed. You can also set `DB_URL`, `DB_USER`, and `DB_PASSWORD` as environment variables instead; those override the file.

### 4. Run the app

- **NetBeans:** open the `Refurbishment_Project_Tracker` project and click Run.
- **Command line:** from the `Refurbishment_Project_Tracker/` folder, run:

  ```
  mvn clean javafx:run
  ```

The app reads `.env` from the folder it's run from, so run it from `Refurbishment_Project_Tracker/`.

## Using the App

1. **Create New Project** to add an item you're refurbishing. Note the project ID shown in the success message.
2. **Add Material Cost** and **Add Labor Log** using that project ID.
3. **View All Projects** to see every project. Double-click one to open its details.

## Known Limitations

- Material costs and labor logs are saved to the database, but the project list doesn't load them yet, so the profit shown in the details popup is based on the initial cost and sell price only.
- Projects are referenced by typing their ID; there is no project picker yet.
