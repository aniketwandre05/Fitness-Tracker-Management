# Fitness Tracker Management System

A standalone Java desktop application developed using Java Swing to help users manage and monitor their fitness activities. The project demonstrates important Object-Oriented Programming (OOP) concepts along with file handling and exception handling.

## Project Overview

The Fitness Tracker Management System provides a simple platform for users to maintain their fitness information. It allows users to register their details, calculate BMI, track daily calorie intake, record workouts, receive diet suggestions, and view weekly progress.

## Features

* User Registration

  * Store user name, age, weight, and height.
* BMI Calculator

  * Calculate BMI using the user's height and weight.
  * Display a suitable diet suggestion.
* Daily Calorie Tracker

  * Record daily calorie intake.
* Workout Log

  * Store workout activities and duration.
* Diet Plan Suggestion

  * Provide suggestions based on BMI.
* Weekly Progress Report

  * Calculate and display total recorded calories.
* File-Based Data Storage

  * Store user, calorie, and workout data in text files.

## Technologies Used

* Programming Language: Java
* GUI: Java Swing
* Data Storage: Text Files
* Database: Not Used
* Application Type: Standalone Desktop Application

## OOP Concepts Used

The project demonstrates the following concepts:

* Classes and Objects
* Encapsulation
* Constructors
* Abstraction
* Access Modifiers
* Exception Handling
* Event Handling

## Project Structure

```text
Fitness-Tracker-Management-System/
│
├── FitnessTrackerGUI.java
├── users.txt
├── calories.txt
├── workouts.txt
└── README.md
```

The text files are created automatically when data is stored by the application.

## Requirements

Before running the project, make sure you have:

* Java JDK 8 or higher
* Any Java IDE such as:

  * IntelliJ IDEA
  * Eclipse
  * NetBeans
  * VS Code

## How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/fitness-tracker-management-system.git
```

### 2. Open the Project

Open the project folder in your preferred Java IDE.

### 3. Compile the Program

Using the terminal:

```bash
javac FitnessTrackerGUI.java
```

### 4. Run the Application

```bash
java FitnessTrackerGUI
```

The Fitness Tracker GUI will open.

## File Handling

The application uses Java file handling instead of a database.

| File           | Purpose                        |
| -------------- | ------------------------------ |
| `users.txt`    | Stores registered user details |
| `calories.txt` | Stores daily calorie records   |
| `workouts.txt` | Stores workout records         |

## BMI Calculation

The system calculates BMI using:

```text
BMI = Weight (kg) / Height² (m)
```

The BMI value is then used to provide a basic diet suggestion.

## Project Objectives

* To develop a simple fitness management application using Java.
* To understand and implement OOP concepts.
* To learn Java Swing GUI development.
* To implement file handling for data persistence.
* To practice exception handling and event-driven programming.

## Future Enhancements

The project can be extended with:

* User Login and Authentication
* MySQL Database Integration
* Graphical Fitness Progress Charts
* Workout Timer
* Fitness Reminders
* Mobile or Web Version
* Detailed Daily and Monthly Reports
* Multiple User Profiles

## Academic Project

This project was developed as a Java Mini Project for B.Tech 2nd Year to demonstrate practical implementation of Java programming, OOP, GUI development, and file handling.

## License

This project is created for educational purposes.
