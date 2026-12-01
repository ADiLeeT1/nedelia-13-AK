# Student Management (Java Swing)

CRUD application for students with a sidebar menu, a Components page and one common style.

## Classes (`src/main/java`)
| Class | Task |
|---|---|
| `Main` | starts the application |
| `DBConnection` | connection to MySQL |
| `Student` | model: one student |
| `DAO` | SQL queries |
| `Controller` | CRUD logic: `load()`, `add()`, `edit()`, `delete()` |
| `Dashboard` | window, sidebar, Students page, button handlers |
| `ComponentsPanel` | page with Swing components and the Submit button |
| `AppStyle` | colors, fonts and style methods |

## How to run
1. Start MySQL and run `schema.sql` (for example, in phpMyAdmin: Import).
2. Set your MySQL user and password in `DBConnection.java`.
3. Open the project folder in IntelliJ IDEA, load Maven, run `Main`.
