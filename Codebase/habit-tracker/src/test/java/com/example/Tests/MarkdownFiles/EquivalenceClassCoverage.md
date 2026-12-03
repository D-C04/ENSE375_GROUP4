# Equivalence Class Test Coverage

The equivalence class suite partitions input data into valid and invalid groups and verifies boundary values.

| Equivalence classes | Application lines | Test lines |
|---|---|---|
| Null, blank, and short vs exactly eight-character usernames | [Sign-up validation](../../../../../../../src/main/java/com/example/UserAuth.java#L17-L38) | [Username classes](../TestFiles/EquivalenceClassTests.java#L45-L55) |
| Valid-looking vs malformed email addresses | [Email validation](../../../../../../../src/main/java/com/example/UserAuth.java#L21-L34) | [Email classes](../TestFiles/EquivalenceClassTests.java#L57-L61) |
| Null, blank, and passwords below eight characters vs eight-character passwords | [Password validation](../../../../../../../src/main/java/com/example/UserAuth.java#L21-L33) | [Password classes](../TestFiles/EquivalenceClassTests.java#L63-L68) |
| Profile username and password boundary values | [Profile boundary checks](../../../../../../../src/main/java/com/example/ProfileController.java#L102-L115) | [Profile boundaries](../TestFiles/EquivalenceClassTests.java#L70-L82) |
| Invalid duration formats and positive valid duration | [Task duration parsing](../../../../../../../src/main/java/com/example/CalendarController.java#L238-L262) | [Duration classes](../TestFiles/EquivalenceClassTests.java#L84-L94) |
| Reversed dates and impossible calendar dates | [Date and range validation](../../../../../../../src/main/java/com/example/CalendarController.java#L230-L275) | [Date classes](../TestFiles/EquivalenceClassTests.java#L96-L106) |

## Existing tests that also demonstrate equivalence classes

The existing suite has useful representative invalid/valid input cases and database-key partitions. These are examples rather than a complete equivalence-class analysis.

| Example classes | Application code | Existing test |
|---|---|---|
| Too-short username vs accepted username; malformed vs valid email; available vs already-taken username | [Profile validation and uniqueness](../../../../../../../src/main/java/com/example/ProfileController.java#L102-L136) | [Profile input classes](../../../../../../../src/test/java/com/example/ProfileControllerTests.java#L77-L142) |
| Valid calendar date vs impossible date; authenticated vs unauthenticated session | [Calendar date parsing and session checks](../../../../../../../src/main/java/com/example/CalendarController.java#L230-L275) | [Calendar input classes](../../../../../../../src/test/java/com/example/CalendarControllerTests.java#L113-L128) |
| Duplicate task name for the same user vs same task name for different users | [Task insert and uniqueness](../../../../../../../src/main/java/com/example/TaskInfoTable.java#L42-L62) | [Task key classes](../../../../../../../src/test/java/com/example/TaskInfoTableTests.java#L92-L125) |
| Existing vs absent note for a day; same user/date replacement vs different user/date records | [Note insert and lookup](../../../../../../../src/main/java/com/example/NoteTable.java#L36-L94) | [Note key and lookup classes](../../../../../../../src/test/java/com/example/NoteTableTests.java#L82-L149) and [lookup results](../../../../../../../src/test/java/com/example/NoteTableTests.java#L248-L337) |
| Existing vs absent task-log key; same user/task/date replacement vs distinct dates or users | [Task-log insert](../../../../../../../src/main/java/com/example/TaskLogTable.java#L38-L60) | [Task-log key classes](../../../../../../../src/test/java/com/example/TaskLogTableTests.java#L98-L173) |
