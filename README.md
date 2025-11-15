# Student Management Program

## Overview

The **Student Management Program** is a simple Java console-based application that demonstrates the **Layered Architecture Style**.  
It is designed to manage basic student information such as name, ID, and major through a clean separation of concerns between three layers:

- **User Interface Layer**
- **Management Layer**
- **Data Layer**

## Architecture

The system follows a strict layered communication structure:

- The **User Interface Layer** interacts only with the **Management Layer**.
- The **Management Layer** interacts only with the **Data Layer**.
- The **Data Layer** stores and manages the student data.

### Layer Details

#### 1. User Interface Layer

- Handles all user interactions through the console.
- Provides menu options to:
  - Add a student
  - View a student
  - Search for a student
  - View all students
- Calls methods from the Management Layer to perform these operations.
- Implemented in the package: `UserInterface`
- Class: `Main.java` (contains the `main` method)

#### 2. Management Layer

- Acts as a bridge between the User Interface and Data Layer.
- Contains all main business logic and manages operations like:
  - Adding new students
  - Retrieving student information
  - Searching by ID
  - Returning all student records
- Implemented in the package: `ManagementLayer`
- Class: `Operations.java`

#### 3. Data Layer

- Responsible for data storage and retrieval.
- Uses a list or array of `Student` objects to store data.
- Classes:
  - `Student.java`: Represents a student entity with fields (id, name, major).
  - `Repository.java`: Handles storing, fetching, and managing student objects.
- Implemented in the package: `DataLayer`

## Features

- Console-based interaction
- Add, view, and search students
- Clean separation of responsibilities
- Easy to maintain and extend

## Technologies Used

- **Language:** Java
- **IDE:** Any (Eclipse, IntelliJ IDEA, NetBeans)
- **Data Storage:** In-memory list/array

## How to Run

1. Open the project in your preferred Java IDE.
2. Ensure all three packages (`UserInterface`, `ManagementLayer`, `DataLayer`) are properly created.
3. Run the `Main.java` file from the `UserInterface` package.
   First Navigate to `src` folder than run this command:

```bash
java UserInterface.Main
```

4. Follow the on-screen menu instructions to interact with the program.

## Example Console Interaction

![alt text](images/image.png)

## Developer

Developed by **Arslan Ahmed**

Email: arslanahmednaseem@gmail.com
