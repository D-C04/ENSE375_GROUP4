# Habit Tracker
This repository contains all files related to the ENSE 375 Fall 2026 group project

## REPORT.md
The [technical project report](REPORT.md) documents the Habit Tracker design problem, proposed solutions, implementation, and project management process.
It provides the project context and describes the selected solution and development activities.

## TESTING.md
The [testing documentation](TESTING.md) describes the application's test sources and the testing techniques used to validate it.
It includes coverage for boundary values, equivalence classes, integration, use cases, paths, data flow, state transition and decision-table testing.

## Project Presentation:
To access the project recorded presentation view the following video:[![Project Presentation](https://youtube.com)](https://youtu.be/637Ny9dhGBg?si=UPBuA5ghAcAgLGUw)

## Project Documents
This folder contains pdf and docx versions of the following project management documents: 
  - Business Case

## High Fidelity Prototype
The Figma High Fidelity prototype of the application can be accessed at the following link: 
[High Fidelity Prototype](https://www.figma.com/proto/O9YYC3B85oW6fJSNDea9H4/ense375_group-project-hifi_2026?node-id=0-1&t=OCAvxBFNsCLLZs8J-1)

## Deployment

Follow these steps to deploy the project.

### 1. Clone the repository

Clone the repository into your `DockerImage` folder.

### 2. Navigate to the project folder

```bash
cd Codebase/habit-tracker
```

### 3. Run the application

```bash
mvn spring-boot:run
```

Then open your browser and go to [localhost:8080/signup](http://localhost:8080/signup) to begin the sign-up process.

### 4. Run the tests

```bash
mvn test
```

> **Note:** Make sure [Maven](https://maven.apache.org/) and a compatible JDK are installed before running these commands.
