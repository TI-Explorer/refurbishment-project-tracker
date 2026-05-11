# Refurbishment Project Tracker

##Setup & Installation
1. Clone the repository
2. Ensure that PostgreSQL is installed and running on your local machine
3. Execute the SQL table creation scripts
4. Update the 'databaseConnection.java' variables with your local PostgreSQL credentials
5. Build and run the project via NetBeans or your preferred IDE


##SQL table creation scripts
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
);```
