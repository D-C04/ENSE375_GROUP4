# Testing Documentation

The application test suite is located in the [test source folder](Codebase/habit-tracker/src/test/java/com/example).

```text
src/test/java/com/example/
├── CalendarControllerTests.java
├── DatabaseSetupTests.java
├── NoteTableTests.java
├── ProfileControllerTests.java
├── StatisticsControllerTests.java
├── TaskInfoTableTests.java
├── TaskLogTableTests.java
├── UserTableTests.java
└── Tests/
    ├── MarkdownFiles/
    │   ├── DiagramsAndTables/
    │   │   ├── PathTesting.png
    │   │   ├── data-flow-CFG.jpg
    │   │   ├── decision-table.jpg
    |   |   ├── StateTransition.png
    │   │   └── descision-table.jpg
    │   ├── BoundaryValueAnalysis.md
    │   ├── DataFlowTesting.md
    │   ├── DecisionTableTesting.md
    │   ├── EquivalenceClassCoverage.md
    │   ├── IntegrationCoverage.md
    │   ├── PathTesting.md
    │   ├── UseCaseCoverage.md
    │   ├── StateTransitionTest.md
    └── TestFiles/
        ├── BoundaryValueTest.java
        ├── EquivalenceClassTests.java
        ├── IntegrationTests.java
        └── UseCaseTests.java
```

## Test Sources

- [CalendarControllerTests.java](Codebase/habit-tracker/src/test/java/com/example/CalendarControllerTests.java) — tests calendar task, completion, and note operations.
- [DatabaseSetupTests.java](Codebase/habit-tracker/src/test/java/com/example/DatabaseSetupTests.java) — tests database connections and application table setup.
- [NoteTableTests.java](Codebase/habit-tracker/src/test/java/com/example/NoteTableTests.java) — tests note creation, lookup, updates, deletion, and uniqueness.
- [ProfileControllerTests.java](Codebase/habit-tracker/src/test/java/com/example/ProfileControllerTests.java) — tests profile viewing and account update behavior.
- [StatisticsControllerTests.java](Codebase/habit-tracker/src/test/java/com/example/StatisticsControllerTests.java) — tests statistics and habit-completion calculations.
- [TaskInfoTableTests.java](Codebase/habit-tracker/src/test/java/com/example/TaskInfoTableTests.java) — tests task persistence and retrieval.
- [TaskLogTableTests.java](Codebase/habit-tracker/src/test/java/com/example/TaskLogTableTests.java) — tests task completion logging and queries.
- [UserTableTests.java](Codebase/habit-tracker/src/test/java/com/example/UserTableTests.java) — tests user persistence, lookup, updates, and deletion.

## Testing Techniques

The [Tests folder](Codebase/habit-tracker/src/test/java/com/example/Tests) contains focused technique-based suites and their documentation:

- [BoundaryValueTest.java](Codebase/habit-tracker/src/test/java/com/example/Tests/TestFiles/BoundaryValueTest.java) — exercises minimum, nominal, maximum, and out-of-range boundary values.
- [EquivalenceClassTests.java](Codebase/habit-tracker/src/test/java/com/example/Tests/TestFiles/EquivalenceClassTests.java) — verifies valid and invalid equivalence partitions.
- [IntegrationTests.java](Codebase/habit-tracker/src/test/java/com/example/Tests/TestFiles/IntegrationTests.java) — verifies interactions among controllers, services, and the SQLite database.
- [UseCaseTests.java](Codebase/habit-tracker/src/test/java/com/example/Tests/TestFiles/UseCaseTests.java) — verifies complete account, profile, calendar, and statistics use cases.
- [BoundaryValueAnalysis.md](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/BoundaryValueAnalysis.md) — documents boundary requirements, cases, and results.
- [EquivalenceClassCoverage.md](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/EquivalenceClassCoverage.md) — documents equivalence partitions and coverage.
- [IntegrationCoverage.md](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/IntegrationCoverage.md) — documents integrated components and workflows.
- [DataFlowTesting.md](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DataFlowTesting.md) — documents all-definition-all-use coverage for the statistics streak calculation.
- [DecisionTableTesting.md](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DecisionTableTesting.md) — documents decision-table rules and manual validation cases for calendar notes.
- [UseCaseCoverage.md](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/UseCaseCoverage.md) — documents end-to-end account, profile, calendar, and statistics use cases.
- [PathTesting.md](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/PathTesting.md) — documents signup control-flow paths and prime paths.
- [PathTesting.png](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DiagramsAndTables/PathTesting.png) — shows the signup function control-flow graph.
- [StateTransitionTest.md](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/StateTransitionTest.md) — documents login state transitions in terms of user input and system response.
- [StateTransition.png](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DiagramsAndTables/StateTransition.png) — shows the state transition graph for login method.
- [PathTesting.png](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DiagramsAndTables/PathTesting.png) — shows the signup function control-flow graph.
- [data-flow-CFG.jpg](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DiagramsAndTables/data-flow-CFG.jpg) — shows the control-flow graph for the statistics streak calculation.
- [descision-table.jpg](Codebase/habit-tracker/src/test/java/com/example/Tests/MarkdownFiles/DiagramsAndTables/descision-table.jpg) — shows the conditions and actions for calendar note decision-table testing.
