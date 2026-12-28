
# Java Task Manager – CodeAlpha Internship

## Overview
A console-based Task Manager application developed using Java and Gradle as part of the CodeAlpha DevOps Internship.

## Features
- Add new tasks
- View all tasks
- Mark tasks as completed
- Delete tasks
- Input validation
- Automated unit testing

## Technologies Used
- Java 17
- Gradle 9.9.4
- JUnit 5
- Git & GitHub
- GitHub Actions

## Project Structure
```text
CodeAlpha_JavaGradle/
├── .github/workflows/
│   └── gradle.yml
├── app/
│   ├── build.gradle
│   └── src/
│       ├── main/java/com/codealpha/app/
│       │   ├── App.java
│       │   └── Task.java
│       └── test/java/com/codealpha/app/
│           └── AppTest.java
├── gradle/
├── gradlew
├── settings.gradle
└── README.md
```

## Prerequisites
- Java JDK 17 or later
- Git

## Run the Application
```bash
./gradlew :app:run
```

## Run Tests
```bash
./gradlew test
```

## Build the Project
```bash
./gradlew clean build
```

## Run the JAR
```bash
java -jar app/build/libs/app.jar
```

## CI Pipeline
A GitHub Actions workflow automatically:
1. Checks out the repository.
2. Sets up JDK 17.
3. Configures Gradle Wrapper permissions.
4. Builds the application.
5. Runs automated tests.

The pipeline runs on pushes and pull requests targeting the main branch.

## Author
Syed Abdul Kaif

## Internship
CodeAlpha DevOps Internship

