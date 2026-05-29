# CRM-Style Data Manager

A Java-based CRM tool for managing structured customer objects, validation rules, and user access control across mock databases.

## Tech Stack
- **Java 17** — OOP, data models, service layer
- **JUnit 5** — Unit testing
- **Maven** — Build & dependency management

## Features
- Customer object model with custom fields
- Email, phone, and role validation rules
- Role-based access control (admin / user / readonly)
- Mock in-memory repository (simulates a database)
- Full unit test coverage

## Project Structure
```
src/
  main/java/com/crm/
    model/       - Customer data model
    validation/  - Field validation rules
    access/      - User access configuration
    repository/  - Mock database layer
    service/     - Business logic layer
  test/java/com/crm/
    CRMTest.java - Unit tests
```

## Run Tests
```bash
mvn test
```

## Run the App
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.crm.service.CustomerService"
```
