# AddressBook-App-SpringBoot

## Overview
This project is a Spring Boot based Address Book backend application.
It is developed step-by-step using Use Cases (UCs) with proper Git branching strategy.
Each UC is implemented in a separate feature branch and pushed to GitHub for version tracking and code review.

## Project Approach
- Each Use Case (UC) is implemented in its own branch
- After completion, changes are merged to main
- Git history is maintained for evaluation
- REST APIs are tested using CURL commands

## Use Cases Implemented

### UC1 - AddressBook Spring Boot Setup
- Created Spring Boot project
- Configured basic REST controller
- Application runs on port 8080
- Tested initial API using browser/CURL

### UC2 - AddressBook Controller CRUD
- Implemented REST Controller
- Supported HTTP Methods: GET, GET by ID, POST, PUT, DELETE
- Ensured API connectivity and data flow

### UC3 - AddressBook Service Layer
- Introduced Service Layer
- Moved business logic from Controller to Service
- Used Dependency Injection (@Autowired)
- Service stores data in-memory (List)

## Tech Stack
- Java 17
- Spring Boot
- Spring Web
- Maven

## API Endpoints
Base URL: http://localhost:8080/addressbook

| Method | Endpoint            | Description      |
|--------|---------------------|------------------|
| GET    | /addressbook        | Get all contacts |
| GET    | /addressbook/{id}   | Get by ID        |
| POST   | /addressbook        | Add new contact  |
| PUT    | /addressbook/{id}   | Update by ID     |
| DELETE | /addressbook/{id}   | Delete by ID     |

## Branch Structure
- main → README only
- dev → basic setup (Main.java only)
- feature/UC1-AddressBookSetup
- feature/UC2-AddressBookControllerCRUD
- feature/UC3-AddressBookServiceLayer