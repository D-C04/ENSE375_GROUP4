<img width="975" height="166" alt="image" src="https://github.com/user-attachments/assets/137b543c-9729-4cad-b8b8-7d2b15c4f9e2" />

# ENSE 375 – Software Testing and Validation

<div align="center">
<h1> <b> HABIT TRACKER </b> </h1>
</div>  

## Team Members
#### Abrianna Primavera (200504635)
#### Bushra Alkhateeb (200525581)
####  Deran Cross (200513336)

## Table of Contents

### [1 ... Introduction](#1-introduction)

### [2 ... Design Problem](#2-design-problem)
- [2.1 Problem Definition](#21-problem-definition)
- [2.2 Design Requirements](#22-design-requirements)
  - [2.2.1 Functions](#221-functions)
  - [2.2.2 Objectives](#222-objectives-5-ws)
  - [2.2.3 Constraints](#223-constraints)
 
### [3 ... Solution](#3-solution)
- [3.1 Solution 1](#31--solution-1)
- [3.2 Solution 2](#32--solution-2)
- [3.3 Final Solution](#33--final-solution)
  - [3.3.1 Components](#331-components)
  - [3.3.2 Environmental, Societal, Safety, and Economic Considerations](#332-environmental-societal-safety-and-economic-considerations)
  - [3.3.3 Test Cases and Results](#333-test-cases-and-results)
  - [3.3.4 Limitations](#334-limitations)

### [4 ... Team Work](#4-team-work)
- [4.1 Meeting 1 : Brainstorming](#41---meeting-1)
- [4.2 Meeting 2 : Problem Definition](#42---meeting-2)
- [4.3 Meeting 3 : Project Functions, Objectives and Constraints](#43---meeting-3)
- [4.4 Meeting 4 : Discuss Possible Project Solutions](#44---meeting-4)
- [4.5 Meeting 5 : Outline and Finalize Solutions](#45---meeting-5)
- [4.6 Meeting 6 : Complete MVCs, Discuss Implementation and GitHub Update](#46---meeting-6)
- [4.7 Meeting 7 : Allocate Implementation and Testing Tasks](#46---meeting-7)
- [4.8 Meeting 8 : Discuss Application Front-End and Back-End Integration](#47---meeting-8)
- [4.9 Meeting 9 : Complete Final Designs Using TDD](#47---meeting-9)
- [4.10 Meeting 10 : Discuss and Assign Specific Tests](#48---meeting-10)
- [4.11 Meeting 11 : Discuss and Complete Specific Tests](#49---meeting-11)
- [4.12 Meeting 12 : Final GitHub Update](#410---meeting-12)

### [5 ... Project Management](#5-project-management)

### [6 ... Conclusion and Future Work](#6-conclusion-and-future-work)
 
### [7 ... Appendix](#7-appendix)
- [A. Project Management Documents](#a-project-management-documents)
- [B. Design Solutions](#b-design-solutions)
- [C. Testing Documentation](#c-testing-documentation)
- [D. Testing Diagrams](#d-testing-diagrams)

# 1. Introduction

The Habit Tracker is a web application that helps users adopt and maintain habits by organizing tasks, recording daily completions, and presenting progress through statistics and dashboards. The design addresses the difficulty of balancing hobbies and everyday responsibilities by combining account management, calendar-based habit scheduling, notes, and completion tracking in one accessible interface.

The project compares several design options and uses an MVC architecture with a database-backed implementation to improve modularity and testability. The remaining sections describe the design problem and requirements, evaluate the candidate solutions, explain the team's work and project management, and summarize the final implementation and future opportunities.


# 2.	Design Problem  
## 2.1	Problem Definition    

Balancing hobbies and everyday necessities is a difficult task for many individuals due to several factors, including being unable to measure growth, maintain focus or manage resources.   

This application will allow users to have an instinctive way to track the hours spent on a hobby, have visual representation of their progress as well as provide hobby specific milestones and resources.  

## 2.2 Design Requirements  

### 2.2.1 Functions  

#### User authentication and account:  
- The project/system shall allow users to sign up and login with the required credentials  
- The system will allow a user into their account only if their credentials match  
- The system shall allow for user managed data deletion  

#### Manage habits/tasks:  
- The program shall allow users to add, remove, and edit habits  
- The program shall allow users to track habits and progress via KPIs, diagrams, and graphs  
- The program shall allow users to update daily habits/ tasks   
- The program will not limit what the user can set as their goal/task  

#### Dashboard:  
- The program shall allow the user to enter to a dashboard that showcases their new habits/tasks, old tasks, completed tasks, and uncompleted tasks  
- The program shall show the user a calendar which includes upcoming due dates, uncompleted tasks and more.  
- The program will allow users to log daily notes related to their goal progress and experience  
- The program will allow users to view their habit history  

#### Notification and reminders:  
- The program will notify users when they have reached a target  
- The program will remind users when deadlines are near or missed  
 
#### Streaks:  
- The program will retain data of consecutive logged habits and allow users to view it  

#### User Profile  
- The program will allow users to create and modify a user profile with personal information such as name, age, etc.  

### 2.2.2 Objectives (5 Ws)  

The main objective of this program is to provide users with a complete interface/program which aids them to consistently track daily tasks and habits, and measure their progress.  

Other objectives include giving users a space that motivates them to complete tasks and commit to completing daily habits they wish to change and incorporate in their daily life.
  #### Who?
  -  The application’s primary users will be those who wish to monitor their progress towards adopting a new habit or completing a goal.
           
  #### What?   
  - The aim of this application is to allow users to build and maintain their habits through tracking tools, reminders and analytics.
        The simple and intuitive interface will encourage consistent usage and support long-term behavioral change.
          
  #### Why?  
  -  To create an informative platform for users to balance everyday responsibilities with their hobbies and completing related tasks.
    The main purpose is to motivate and encourage users to start new hobbies, stay organized and complete tasks that are pending to be completed. 
      
  #### Where?   
  - The technology stack will consist of front-end technologies including: Java, JavaScript, HTML, CSS and more.
  - The application will be deployed on localhost  
     
  #### When?   
  - The team will have a time frame of four months to complete this project; between September 2026 until the end of November 2026

### 2.2.3 Constraints  

### (a) Design Constraints:  

#### Economic factors
- We will not spend any money on the creation of this project.
- We will not make any money off of this project  
- The full application must be free to all users

#### Regulatory compliance (Security and Access)  
- Users must not be able to access the accounts or information of other users    
- Passwords must be stored securely    
- User information must be stored securely    

#### Reliability
- The application must work as intended  
- Application navigation paths must be correct, consistent, and intuitive  
- The application must allow actions must be completed within a certain amount of time  
- Habit tracking information must always be accurate and consistent. Incorrect or corrupted data must not be shown to the user.    

#### Sustainability and Environmental Factors  
- AI use must be limited to lessen the project’s environmental impact    
- Coding must be optimized to improve efficiency and minimize resource usage   

##### Ethics
- User information must not be shared publicly or privately  
- User information must not be accessible by the developers of the application  
- The type of goal/habit the user wants to track will not be limited or censored by the application

### (b) General Constraints:  

#### Technical constraints (technology stack)
We are constricted to using a specific type of technology stack which includes front end technologies (HTML, CSS, JavaScript) and backend technologies (MongoDB, NodeJs, ect)

#### Time 
Due to tight schedules of team members, and a tight time frame between the months of September through November, we have to come up with a team-work strategy that should allow us to complete the deliverables on time, and within the deadlines.   

#### Knowledge
Our knowledge regarding software and use of technology stacks will be a great constraint here, because we are constricted to using our previous knowledge and programming abilities we attained from previous classes and experience to build our project.

# 3. Solution
### 3.1 ... Solution 1   
<img width="1728" height="2304" alt="ense375_group-project_UML-class-diagram-sol1" src="https://github.com/user-attachments/assets/171c6b56-f2f9-4153-a473-52cd0e4ee843" />

Solution 1 is a task tracker built with minimal features: users can add hobbies, mark daily completion, and view daily
achievements. The layout relies on basic input validation and data storage. This prototype is simple and meets some feature requirements, but it is not very robust.  
  
The reasons for not selecting this solution include the following : 

#### - Boundary Value Testing  
The design was not made with the idea of restricting input on time or hobbies  

#### - Unit testing is difficult  
Due to the design simplicity, multiple sections, such as achievements, make unit testing difficult as their behaviours were too tightly depended on other sections of the design  

#### -  Limited error handling paths  
The prototype lacked a structure that would allow for multiple user errors to be tested. Error paths mainly arose through user validation and not data input.  

#### - State Transition Testing  
Undefined state transitions make this type of testing difficult. The status of hobbies is simplified to ‘Not Started’ and ‘Completed’ with no real design outlining transition rules  

#### - Equivalence Class Testing  
Difficulties arise due to input classes not being properly defined

This solution was functional but not test friendly enough to be used as a final solution.  

### 3.2 ... Solution 2  
<img width="1728" height="2304" alt="ense375_group-project_UML-class-diagram-sol2" src="https://github.com/user-attachments/assets/6ce794ac-6759-4fcc-bd31-07df6166cae2" />

Solution 2 is an enhanced task tracker design that allows for user validation, status and statistics tracking, an analytical dashboard and achievement tracking. Other functionalities include an edit and delete functionality.   

Solution 2 addresses the issues outlined in Solution one in various one.

#### - More Modular Features
The difficulties in unit and equivalence class testing are addressed due to Solution 2 being able to be separated in different modules. For example: Hobby Management, Activity Logging. Progress Tracking, etc. This design allows for better boundary value testing for areas such as user account creation and login, as well as activity logging.   

#### - Clearer Data Flow  
The design allows for better integration testing and error handling in comparison to Solution 1 because the path of data flow is outlined and designed more comprehensively.  

#### - More Consistent State Transitions  
Solution 2 allows for dedicated modules dedicated to the status of user activities or tasks with defined transitions

Solution 2, however, still has deficiencies. Some dependiencies still exist between modules, such as logging activites, tracking progress and analytics.


### 3.3 ... Final Solution 
<img width="1728" height="2304" alt="umlDiagram_3" src="https://github.com/user-attachments/assets/55e1a637-692b-4ae2-a355-14b7bdd68e48" />

<img width="958" height="721" alt="IMG_4785" src="https://github.com/user-attachments/assets/7098b792-552d-4edc-bc4c-0b5e475b65cb" />

The final solution is outlined with MVC architecture and sufficiently addresses the deficiencies in both Solutions 1 and 2.  
Solution three allows for well defined units, reducing dependencies and therefore supports more comprehensive testing.

#### - Shared Data Layer  
With the idea of a supporting database and the MVC architecture, Solution 3 decouples modules and allows for activity logging, achievements and analytics to be tested without involving each other.  

### 3.3.1 Components

The final Habit Tracker implementation is divided into the following components:

| Component | Purpose | Testing method |
|---|---|---|
| Views and static resources | HTML, CSS, JavaScript, and Thymeleaf templates present sign-up, login, dashboard, calendar, profile, logout, and statistics interfaces. | Manual use-case and decision-table testing, together with controller and integration tests. |
| Controllers | `AuthController`, `ProfileController`, `CalendarController`, and `StatisticsController` handle HTTP requests, validate input, manage sessions, and coordinate application behavior. | JUnit controller tests, boundary-value testing, equivalence-class testing, integration testing, and use-case testing. |
| Authentication and account logic | `UserAuth` validates credentials and account requirements such as username, password, and email rules. | Boundary-value, equivalence-class, path, use-case, and controller tests. |
| Models and table classes | `UserTable`, `TaskInfoTable`, `TaskLogTable`, and `NoteTable` provide database-backed create, read, update, and delete operations. | JUnit table tests, integration testing, decision-table testing, and database setup tests. |
| Database layer | `DatabaseConfig`, `DatabaseSetup`, and SQLite store accounts, habits, completions, and notes while enforcing the application schema and relationships. | Database setup tests, integration tests, and cascaded-deletion tests. |
| Statistics and logging | `StatisticsController` calculates streaks and completion statistics from habit and task-log data. | JUnit statistics tests, data-flow testing, equivalence-class testing, and integration testing. |

```mermaid
flowchart LR
    U[User]
    V[HTML, CSS, JavaScript, and Thymeleaf Views]
    C[Spring MVC Controllers]
    A[Authentication and Validation Logic]
    P[Data and Persistence Table Classes]
    D[(SQLite Database)]
    S[Statistics and Task-Log Processing]

    U -->|Browser requests and input| V
    V -->|HTTP requests| C
    C --> A
    C --> P
    C --> S
    P --> D
    S --> D
    D -->|Stored data| P
    D -->|Task and completion records| S
    S -->|Calculated statistics| C
    P -->|Models and responses| C
    A -->|Validation and session results| C
    C -->|Views and responses| V
    V -->|Displayed result| U
```

**Fig. 1. Component connectivity and interaction of the Habit Tracker.**

### 3.3.2 Environmental, Societal, Safety, and Economic Considerations

The application is implemented as a free, locally deployable web service, avoiding mandatory paid infrastructure or subscriptions. Open-source libraries and SQLite reduce initial and operational costs, while efficient Java queries and small database records limit unnecessary resource use. The project uses optimized data processing and does not require continuous external AI or cloud services.

The Habit Tracker supports society by helping users organize goals, track progress, and develop consistent habits. It is intended to be accessible, and it does not publicly share or sell user information.

The design accounts for reliability and safety through server-side input validation, session checks, authentication, database constraints, uniqueness rules and deletion. Passwords and account information are not intended to be exposed to other users or other accounts. Security can be improved in future deployments through stronger session controls and protection against additional web vulnerabilities.

### 3.3.3 Test Cases and Results

The test suite includes JUnit unit, controller, database-table, integration, use-case, boundary-value, equivalence-class, path, data-flow, state-transition, and manual decision-table testing. Boundary-value tests cover minimum, nominal, maximum, and out-of-range inputs. Equivalence-class tests cover valid and invalid partitions for account, date, duration, and habit information. Integration and use-case tests execute workflows across controllers, services, and SQLite. Path and data-flow testing analyze control paths and definition-use relationships, while state-transition and decision-table techniques document login and calendar-note behavior.

The tests are executed with Maven from the `habit-tracker` project directory using:

```bash
mvn test
```

The latest complete execution ran 194 tests: By design, 192 tests passed and 2 Boundary Value tests failed. The test suite produced individual Surefire XML and text reports under `target/surefire-reports`, and the individual Markdown documents record test requirements, cases, expected behavior, and available actual results.

### 3.3.4 Limitations

The artifact is currently intended for localhost deployment and does not provide a production hosting. SQLite is suitable for small-scale use but is less appropriate than a production database for large concurrent workloads. The application depends on the user's local environment and does not include a fully tested deployment or recovery process.

Automated coverage is concentrated in Java JUnit tests, while browser presentation and some manual workflows require further cross-browser and user-interface testing. 

Additional limitations include the absence of notifications,and potential for stronger security features such as HTTPS in production. Future work should address these issues and improve error handling.

# 4.	Team Work
## 4.1	- Meeting 1  

Time: September 10, 2026,  3:00 pm to 3:45 pm  
Agenda: Project Brainstorming
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   | NA  | NA  | Create a suitable problem definition |
| Bushra Alkhateeb | NA  | NA  | Create a suitable problem definition |
|  Deran Cross        |   NA       |  NA        |    Create a suitable problem definition      |

## 4.2	- Meeting 2  

Time: September 15, 2026, 3:45 pm to 4:20 pm  
Agenda: Problem Defintion
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   | Create a suitable problem definition | Complete  | Define project functions  |
| Bushra Alkhateeb | Create a suitable problem definition | Complete  | Define project objectives |
|  Deran Cross        |    Create a suitable problem definition      | Complete         |  Define project constraints       |

## 4.3	- Meeting 3  

Time: September 23, 2026, 3:45 pm to 4:20 pm  
Agenda: Discuss project functions, objectives and constraints
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   | Define project functions | Complete  | Brainstorm solutions |
| Bushra Alkhateeb | Define project objectives | Complete  | Brainstorm solutions |
|  Deran Cross        |    Define project constraints       | Complete         | Brainstorm solutions |

## 4.4	- Meeting 4  

Time: October 2, 2026, 3:30 pm to 4:30 pm  
Agenda: Discuss possible project solutions
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   | Brainstorm solutions | Complete  | Create UML Class Diagrams for Solutions |
| Bushra Alkhateeb | Brainstorm solutions | Complete  | Create UML Class Diagrams for Solutions |
|  Deran Cross        |    Brainstorm solutions       | Complete         | Define Solution Testing Deficiencies |

## 4.5	- Meeting 5  

Time: October 7, 2026, 1:00 pm to 2:15 pm  
Agenda: Outline and Finalize Solutions
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   | Create UML Class Diagrams for Solutions | Complete  | Create MVC Diagram |
| Bushra Alkhateeb | Create UML Class Diagrams for Solutions | Complete  | Create MVC Diagram |
|  Deran Cross        |    Define Solution Testing Deficiencies      | Complete        | Create MVC Diagram |  

## 4.6	- Meeting 6    

Time: October 8, 2026 10:30 am to 11: 15 am  
Agenda:  Complete MVCs, Discuss Implementation and GitHub Update
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   | Create MVC Diagram | Complete  | Final Design Implementation and Testing |
| Bushra Alkhateeb | Create MVC Diagram  | Complete  | Final Design Implementation and Testing |
|  Deran Cross        |    Create MVC Diagram       | Complete         | Final Design Implementation and Testing | 

## 4.6	- Meeting 7    

Time: October 16, 2026 10:30 am to 11: 15 am  
Agenda:  Allocate Implementation and Testing Tasks
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   | Final Design Implementation and Testing | In Progress  | Complete Hi-Fi Prototype  |
| Bushra Alkhateeb | Final Design Implementation and Testing | In Progress  | Recreate Views, Controllers and Respective Tests  |
|  Deran Cross        |    Final Design Implementation and Testing      | In Progress         | Recreate Views, Controllers and Respective Tests   | 

## 4.7	- Meeting 8    

Time: November 8, 2026 6:30 pm to 6:45 pmm  
Agenda:  Discuss Application Front-End and Back-End Integration
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   | Complete Hi-Fi Prototype |Complete | Code Application Models and Respective Tests |
| Bushra Alkhateeb | Recreate Views, Controllers and Respective Tests | In Progress  | Recreate Views, Controllers and Respective Tests |
|  Deran Cross        | Recreate Views, Controllers and Respective Tests | In Progress| Recreate Views, Controllers and Respective Tests | 

## 4.7	- Meeting 9    

Time: November 16, 2026 10:00 am to 11: 15 am  
Agenda:  Complete Final Design Using TDD
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   | Code Application Models and Respective Tests | In Progress  |Code Application Models and Respective Tests  |
| Bushra Alkhateeb | Recreate Views, Controllers and Respective Tests  | In Progress  | Recreate Views, Controllers and Respective Tests |
|  Deran Cross        | Recreate Views, Controllers and Respective Tests | In Progress| Recreate Views, Controllers and Respective Tests |

## 4.8	- Meeting 10    

Time: November 27, 2026 2:00 pm to 2:30 pm  
Agenda:  Discuss and Assign Specific Tests
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   |Code Application Models and Respective Tests | Complete  | Implement Data Flow, Decisions Table Testing |
| Bushra Alkhateeb |Recreate Views, Controllers and Respective Tests | Complete  |Implement Path, Boundary Value, State Transition Testing |
|  Deran Cross        |   Recreate Views, Controllers and Respective Tests      | Complete         | Implement Use Case, Integration and Equivalence Class Testing | 

## 4.9	- Meeting 11   

Time: November 29, 2026 2:00 pm to 2:30 pm  
Agenda:  Discuss and Complete Specific Tests
| Team Member | Previous Task | Completion State | Next Task |
|----------|----------|----------|----------|
| Abrianna Primavera   | Implement Data Flow, Decisions Table Testing | In Progress | Final Design Implementation and Testing |
| Bushra Alkhateeb | Implement Path, Boundary Value, State Transition Testing | In Progress  | Final Design Implementation and Testing |
|  Deran Cross        |    Implement Use Case, Integration and Equivalence Class Testing    | In Progress  | Final Design Implementation and Testing | 

## 4.10	- Meeting 12    

Time: December 3, 2026 10:30 am to 11: 15 am  
Agenda:  Final GitHub Update
| Team Member | Previous Task | Completion State |
|----------|----------|----------|
| Abrianna Primavera   | Final Design Implementation and Testing | Complete  |
| Bushra Alkhateeb | Final Design Implementation and Testing  | Complete  |
|  Deran Cross        |    Final Design Implementation and Testing      | Complete  | 

# 5.	Project Management

Here is a link to our Gantt Chart which showcases the progress of our work:([Group 4 Gantt Chart](https://1drv.ms/x/c/59e03bc1fa7603a2/IQAmLRpqLH-jRZigBvyOISodAQIENSjJgxLMX-ImLaEf1ew?e=3y24NP))

# 6. Conclusion and Future Work

The project achieved the main design function of providing a complete habit-tracking workflow: users can register and authenticate, manage profile information, create and edit habits, track completions and notes on a calendar, and view progress statistics. The MVC architecture and the use of SQLite provide an implementation that separates application behavior from database operations and user interfaces. Testing requirements were addressed through JUnit unit, integration, and use-case tests, as well as boundary-value, equivalence-class, path, data-flow, state transition and decision-table coverage.

The solution is limited by its localhost deployment, SQLite-based local storage, and the current scope of automated and manual testing. Future improvements should include deployment with  secure remote hosting, stronger security and recovery mechanisms, notifications and accessibility improvements. Additional automated testing for larger datasets could also further validate reliability and usability.

# 7. Appendix

## A. Project Management Documents

- [Business Case (PDF)](Project%20Documents/Business%20Case.pdf) - summarizes the project rationale, benefits, stakeholders, and management context.
- [Business Case (DOCX)](Project%20Documents/Business%20Case.docx) - editable version of the business case.
- [Gantt Chart](https://1drv.ms/x/c/2547ef4451b03ad2/IQB8uDNAQz0YT7Q_k9PeiQKWARacsVqA9pwwGyO-VtNzUmY?e=3EBakP) - shows the project schedule and progress of the team's work.

## B. Design Solutions

- Solution 1 and Solution 2 provide the earlier task-tracker concepts and testing deficiencies described in Section 3.
- The final MVC solution shown in Section 3.3 separates the application's views, controllers, and database-backed models.

## C. Testing Documentation

- [Testing overview](TESTING.md) - lists the JUnit test sources and testing technique documentation.
- [Boundary-value analysis](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/BoundaryValueAnalysis.md) - documents boundary requirements and test cases.
- [Equivalence-class coverage](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/EquivalenceClassCoverage.md) - documents valid and invalid input partitions.
- [Integration coverage](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/IntegrationCoverage.md) - documents interactions among application components and the database.
- [Use-case coverage](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/UseCaseCoverage.md) - documents complete user workflows.
- [Path testing](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/PathTesting.md) - documents signup control-flow paths.
- [Data-flow testing](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DataFlowTesting.md) - documents definition-use coverage for streak calculation.
- [Decision-table testing](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DecisionTableTesting.md) - documents calendar note rules and validation cases.

## D. Testing Diagrams

- [Path-testing control-flow diagram](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DiagramsAndTables/PathTesting.png)
- [Data-flow control-flow diagram](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DiagramsAndTables/data-flow-CFG.jpg)
- [Decision-table diagram](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DiagramsAndTables/descision-table.jpg)
- [State-transition diagram](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DiagramsAndTables/StateTransition.png)
