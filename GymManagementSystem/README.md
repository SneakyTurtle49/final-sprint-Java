# Gym Management System (Console, Java, PostgreSQL)

## Quick Start
1. Create a PostgreSQL database and run the SQL in `src/main/resources/schema.sql`.
2. Update DB settings in `src/main/resources/application.properties`.
3. `mvn clean package`
4. `java -jar target/GymManagementSystem-1.0-SNAPSHOT.jar`

## Features
- User registration/login (Admin, Trainer, Member) with BCrypt.
- CRUD for memberships, workout classes, and merch.
- Role-based menus in console UI.
- Simple file logger (`gym-log.txt`).

## Tech
- Java 17, Maven, PostgreSQL JDBC, jBCrypt, JUnit 5.
