# Integration Test Coverage

The integration suite verifies interactions between controllers, authentication services, table classes, and the SQLite database.

| Integration flow | Application lines | Integration test lines |
|---|---|---|
| Sign-up, login, profile update, password update, and account deletion across controllers and database tables | [Authentication](../../../../../../../src/main/java/com/example/AuthController.java#L34-L71), [profile update](../../../../../../../src/main/java/com/example/ProfileController.java#L92-L145), [profile deletion](../../../../../../../src/main/java/com/example/ProfileController.java#L155-L169), and [user table operations](../../../../../../../src/main/java/com/example/UserTable.java) | [Controller/database integration](../TestFiles/IntegrationTests.java#L42-L63) |
| Calendar task, completion log, note, and statistics aggregation sharing persisted state | [Calendar task/completion APIs](../../../../../../../src/main/java/com/example/CalendarController.java#L84-L150), [completion and notes](../../../../../../../src/main/java/com/example/CalendarController.java#L199-L224), [statistics](../../../../../../../src/main/java/com/example/StatisticsController.java#L35-L99), and [database table setup](../../../../../../../src/main/java/com/example/DatabaseSetup.java#L49-L91) | [Calendar/statistics integration](../TestFiles/IntegrationTests.java#L65-L91) |
| Cascading deletion of tasks, task logs, and notes when a user is deleted | [Foreign-key cascade schema](../../../../../../../src/main/java/com/example/DatabaseSetup.java#L49-L91) and [account deletion](../../../../../../../src/main/java/com/example/ProfileController.java#L155-L169) | [Cascade integration](../TestFiles/IntegrationTests.java#L93-L116) |

## Existing tests that also demonstrate integration

These tests exercise components together with the real SQLite test database, although most focus on one controller or table operation rather than a complete cross-feature workflow.

| Integration example | Application code | Existing test |
|---|---|---|
| Controller operations persist/read profile data and update the database | [Profile controller](../../../../../../../src/main/java/com/example/ProfileController.java#L29-L50) and [user table operations](../../../../../../../src/main/java/com/example/UserTable.java#L34-L109) | [Profile controller/database tests](../../../../../../../src/test/java/com/example/ProfileControllerTests.java#L44-L152) |
| Calendar actions persist tasks, logs, and notes and retrieve them together | [Calendar controller](../../../../../../../src/main/java/com/example/CalendarController.java#L84-L224) and [note persistence](../../../../../../../src/main/java/com/example/NoteTable.java#L36-L94) | [Calendar controller/database tests](../../../../../../../src/test/java/com/example/CalendarControllerTests.java#L38-L112) |
| Statistics aggregate task and task-log rows from SQLite | [Statistics aggregation](../../../../../../../src/main/java/com/example/StatisticsController.java#L35-L99), [task persistence](../../../../../../../src/main/java/com/example/TaskInfoTable.java#L42-L62), and [log persistence](../../../../../../../src/main/java/com/example/TaskLogTable.java#L38-L78) | [Statistics/database tests](../../../../../../../src/test/java/com/example/StatisticsControllerTests.java#L42-L72) |
| Database setup opens SQLite and creates the application tables | [Connection and schema setup](../../../../../../../src/main/java/com/example/DatabaseSetup.java#L57-L115) | [Database setup tests](../../../../../../../src/test/java/com/example/DatabaseSetupTests.java#L37-L109) |
| Note CRUD behavior and uniqueness are enforced by the database layer | [Note persistence and lookup](../../../../../../../src/main/java/com/example/NoteTable.java#L36-L94) | [Note table/database tests](../../../../../../../src/test/java/com/example/NoteTableTests.java#L39-L337) |
| Task creation, uniqueness, and user scoping work through the task table | [Task persistence](../../../../../../../src/main/java/com/example/TaskInfoTable.java#L42-L62) | [Task info table/database tests](../../../../../../../src/test/java/com/example/TaskInfoTableTests.java#L48-L168) |
| Task completion logs persist and are queried by task/date/user | [Task log persistence and queries](../../../../../../../src/main/java/com/example/TaskLogTable.java#L38-L205) | [Task log table/database tests](../../../../../../../src/test/java/com/example/TaskLogTableTests.java#L46-L337) |
| User CRUD and lookup methods persist and return database state | [User table operations](../../../../../../../src/main/java/com/example/UserTable.java#L34-L109) | [User table/database tests](../../../../../../../src/test/java/com/example/UserTableTests.java#L44-L395) |

## Expected and actual execution results

| Test case | Expected result | Actual result | Status |
|---|---|---|---|
| `signupLoginProfileAndDeleteWorkAcrossControllerAndDatabaseLayers` | Sign-up, login, profile update, password change, and account deletion work across controllers and the SQLite user table. | Registration and login redirects matched; login succeeded case-insensitively; old credentials were rejected and new credentials were accepted; profile deletion removed the user and invalidated the session. | Passed |
| `calendarTaskCompletionNoteAndStatisticsShareDatabaseState` | A calendar-created task, completion, and note are persisted and visible to calendar and statistics components. | The persisted day showed the task completed and the integration note; statistics showed one active task with `morning` as the time of day. | Passed |
| `deletingUserCascadesToTasksLogsAndNotes` | Deleting a user removes the associated user data and cascades through task, completion-log, and note records. | Account deletion returned `redirect:/login?deleted`, removed the user record, and the task query for the removed user found no task data. | Passed |
