# Restaurant-App
<img width="1054" height="709" alt="image" src="https://github.com/user-attachments/assets/3275c7fa-7594-4f5e-b7a9-3a36fb2dc2bb" />


# Restaurant Management Information System (Java, Hibernate ORM & PostgreSQL)

A desktop Restaurant Management System developed in **Java** using **Hibernate ORM (Jakarta Persistence)**, **PostgreSQL**, and **Java Swing (FlatLaf)**. Built for the *Database Technology* course at the Department of Information and Electronic Engineering, International Hellenic University (IHU).

## Key Features

* **Normalized Relational Schema (3NF):** 7 tables (`customers`, `restaurant_tables`, `menu_items`, `reservations`, `orders`, `order_items`, `audit_log`) with primary/foreign keys, `UNIQUE`, `CHECK`, and `ON DELETE CASCADE` constraints.
* **Hibernate ORM & Dynamic HQL:** Entity mapping via JPA annotations (including `@EmbeddedId` composite keys and `JOIN FETCH` strategies to prevent `LazyInitializationException`), explicit session/transaction management, and parameterized HQL queries.
* **PL/pgSQL Stored Functions & Triggers:**
  * `order_an_item`: Validates stock availability, updates inventory, calculates subtotals, and updates order totals atomically.
  * `cancel_a_reservation`: Validates and deletes reservations with cascading order cleanup.
  * `database_log` Trigger Function: Automatically logs `INSERT`, `UPDATE`, and `DELETE` operations on `reservations` and `orders` into `audit_log`.
* **Concurrency & Isolation Levels Demo:** Multi-threaded simulation (`ConcurrencyDemo`) demonstrating **Lost Updates** under `READ_COMMITTED` (`isolation = 2`) versus conflict detection and rollback under `REPEATABLE_READ` (`isolation = 4`) / `SERIALIZABLE` (`isolation = 8`).
* **Modern Desktop UI:** 7-tabbed Swing interface styled with FlatLaf.

## Tech Stack

* **Language:** Java (JDK 17+)
* **ORM:** Hibernate ORM 6+ (Jakarta Persistence)
* **Database:** PostgreSQL
* **GUI:** Java Swing + FlatLaf (`FlatLightLaf`)
* **Build Tool:** Maven / IntelliJ IDEA

## How to Clone and Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com<your-username>/<your-repo-name>.git
   cd <your-repo-name>
   ```

2. **Set up the PostgreSQL Database:**
   * Create a schema named `"Restaurant-App"` in your PostgreSQL instance.
   * Execute the provided SQL script (`Restaurant-db.sql`) to create the tables, constraints, PL/pgSQL functions, and triggers, and insert initial sample data.

3. **Configure Hibernate Connection:**
   * Open `src/main/resources/hibernate.cfg.xml` and update the database URL, username, and password:
     ```xml
     <property name="hibernate.connection.url">jdbc:postgresql://<host>:5432/<database></property>
     <property name="hibernate.connection.username"><your_username></property>
     <property name="hibernate.connection.password"><your_password></property>
     <property name="hibernate.default_schema">Restaurant-App</property>
     <property name="hibernate.connection.isolation">2</property>
     ```
   *(Tip: Change `hibernate.connection.isolation` from `2` (`READ_COMMITTED`) to `4` (`REPEATABLE_READ`) or `8` (`SERIALIZABLE`) to test concurrency rollback behavior).*

4. **Build and Run:**
   * Open the project in **IntelliJ IDEA** (ensure Maven dependencies including `hibernate-core`, `postgresql`, and `flatlaf` are downloaded).
   * Run the `main` method in `gr.ihu.restaurant.gui.MainForm`.
