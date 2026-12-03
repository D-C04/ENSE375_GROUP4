# Habit Tracker
This repository contains all files related to the ENSE 375 Fall 2026 group project

## REPORT.md
This file contains the details of the technical project report.


## Project Documents
This folder contains pdf and docx versions of the following project management documents: 
  - Business Case 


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