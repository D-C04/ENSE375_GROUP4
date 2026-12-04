# Equivalence Class Test Coverage

The tables below model each input as partitions of valid and invalid values, following the example. Representative inputs link to the tests that exercise those classes.

## Sign-up inputs

| Input | Valid equivalence class | Invalid equivalence classes | Representative tests |
|---|---|---|---|
| Username | `x.trim().length >= 8` | `x == null`; blank after trimming; fewer than 8 characters | [Reject null, blank, and short usernames](../TestFiles/EquivalenceClassTests.java#L45-L50); [accept exactly 8 characters](../TestFiles/EquivalenceClassTests.java#L52-L55); [sign-up validation](../../../../../../../src/main/java/com/example/UserAuth.java#L17-L38) |
| Email | Matches `^[^@\s]+@[^@\s]+\.[^@\s]+$` | `x == null`; malformed address, missing `@` or domain, or containing whitespace | [Reject malformed email classes](../TestFiles/EquivalenceClassTests.java#L57-L61); [successful sign-up with valid email](../TestFiles/EquivalenceClassTests.java#L52-L55); [email validation](../../../../../../../src/main/java/com/example/UserAuth.java#L21-L34) |
| Password | Nonblank and at least 8 characters | `x == null`; blank; fewer than 8 characters | [Reject null, blank, and short passwords](../TestFiles/EquivalenceClassTests.java#L63-L68); [accept exactly 8 characters](../TestFiles/EquivalenceClassTests.java#L52-L55); [password validation](../../../../../../../src/main/java/com/example/UserAuth.java#L21-L33) |

## Profile update inputs

| Input | Valid equivalence class | Invalid equivalence classes | Representative tests |
|---|---|---|---|
| Username | At least 8 characters (or omitted/blank to keep the current username) | Fewer than 8 characters | [Profile username boundary tests](../TestFiles/EquivalenceClassTests.java#L70-L82); [profile validation](../../../../../../../src/main/java/com/example/ProfileController.java#L102-L115) |
| Email | Omitted/blank to keep current email, or matches the email pattern | Non-empty malformed address | [Reject malformed profile email](../../../../../../../src/test/java/com/example/ProfileControllerTests.java#L84-L93); [profile email validation](../../../../../../../src/main/java/com/example/ProfileController.java#L102-L115) |
| Password | Omitted/blank to keep the current password, or at least 8 characters | Non-empty value shorter than 8 characters | [Profile password boundary tests](../TestFiles/EquivalenceClassTests.java#L70-L82); [profile password validation](../../../../../../../src/main/java/com/example/ProfileController.java#L102-L115) |

## Calendar habit inputs

| Input | Valid equivalence class | Invalid equivalence classes | Representative tests |
|---|---|---|---|
| Duration | Positive number with a supported unit | Zero or negative number; nonnumeric amount; unsupported unit; missing unit | [Reject invalid duration classes](../TestFiles/EquivalenceClassTests.java#L84-L94); [valid duration examples](../../../../../../../src/test/java/com/example/CalendarControllerTests.java#L68-L73); [duration parsing](../../../../../../../src/main/java/com/example/CalendarController.java#L238-L262) |
| Date range | Valid calendar dates with end date on or after start date | End date before start date; impossible calendar date | [Reject reversed range and impossible date](../TestFiles/EquivalenceClassTests.java#L96-L106); [valid date-range examples](../../../../../../../src/test/java/com/example/CalendarControllerTests.java#L68-L73); [date and range validation](../../../../../../../src/main/java/com/example/CalendarController.java#L230-L275) |

## Equivalence-class test cases

| Test case | Input class represented | Expected result | Test link |
|---|---|---|---|
| Username: null, blank, or below minimum length | Invalid username | Sign-up is rejected | [Username invalid classes](../TestFiles/EquivalenceClassTests.java#L45-L50) |
| Username: exactly 8 characters | Valid boundary value | Sign-up succeeds | [Username valid boundary](../TestFiles/EquivalenceClassTests.java#L52-L55) |
| Email: missing `@`, missing domain, or contains whitespace | Invalid email | Sign-up is rejected | [Email invalid classes](../TestFiles/EquivalenceClassTests.java#L57-L61) |
| Password: null, blank, or below minimum length | Invalid password | Sign-up is rejected | [Password invalid classes](../TestFiles/EquivalenceClassTests.java#L63-L68) |
| Profile username/password: below minimum vs exactly 8 characters | Invalid and valid boundaries | Invalid values redirect with an error; valid password update succeeds | [Profile boundaries](../TestFiles/EquivalenceClassTests.java#L70-L82) |
| Duration: `0 min`, `-1 min`, `abc min`, `30 sec`, or `30` | Invalid duration partitions | Habit creation is rejected | [Duration cases](../TestFiles/EquivalenceClassTests.java#L84-L94) |
| Date range reversed or date impossible | Invalid date partitions | Habit creation or day lookup is rejected | [Date cases](../TestFiles/EquivalenceClassTests.java#L96-L106) |

## Additional tests with related equivalence classes

These related tests exercise validation and database-backed partitions outside the dedicated equivalence-class suite.

| Input or state partitions | Application code | Existing tests |
|---|---|---|
| Too-short vs accepted username; malformed vs valid email; available vs already-taken username | [Profile validation and uniqueness](../../../../../../../src/main/java/com/example/ProfileController.java#L102-L136) | [Profile input classes](../../../../../../../src/test/java/com/example/ProfileControllerTests.java#L77-L142) |
| Valid vs impossible calendar date; authenticated vs unauthenticated session | [Calendar date parsing and session checks](../../../../../../../src/main/java/com/example/CalendarController.java#L230-L275) | [Calendar input classes](../../../../../../../src/test/java/com/example/CalendarControllerTests.java#L113-L128) |
| Duplicate task name for the same user vs same task name for different users | [Task insert and uniqueness](../../../../../../../src/main/java/com/example/TaskInfoTable.java#L42-L62) | [Task key classes](../../../../../../../src/test/java/com/example/TaskInfoTableTests.java#L92-L125) |
| Existing vs absent note; same user/date replacement vs different user/date records | [Note insert and lookup](../../../../../../../src/main/java/com/example/NoteTable.java#L36-L94) | [Note key and lookup classes](../../../../../../../src/test/java/com/example/NoteTableTests.java#L82-L149), [lookup results](../../../../../../../src/test/java/com/example/NoteTableTests.java#L248-L337) |
| Existing vs absent task-log key; same user/task/date replacement vs distinct dates or users | [Task-log insert](../../../../../../../src/main/java/com/example/TaskLogTable.java#L38-L60) | [Task-log key classes](../../../../../../../src/test/java/com/example/TaskLogTableTests.java#L98-L173) |

## Expected and actual execution results

| Test case or parameterized group | Expected result | Actual result | Status |
|---|---|---|---|
| `signUpRejectsNullEmptyOrShortUsernames` | Null, empty, blank, and short usernames are rejected. | All parameterized username values were rejected by `UserAuth.signUp`. | Passed |
| `signUpUsernameBoundaryAcceptsExactlyEightCharacters` | An eight-character username is accepted when the remaining sign-up fields are valid. | Sign-up with `eightxxx` and valid email/password returned success. | Passed |
| `signUpRejectsInvalidEmailClasses` | Addresses missing required components or containing whitespace are rejected. | All four malformed email parameter values were rejected. | Passed |
| `signUpRejectsNullEmptyOrShortPasswords` | Null, blank, and passwords shorter than eight characters are rejected. | All parameterized password values were rejected. | Passed |
| `profileUsernameBoundaryAndPasswordBoundaryAreValidated` | Short usernames and passwords redirect with validation errors; valid eight-character values update successfully. | Short username and password updates redirected to an edit-details error; the valid update returned `redirect:/profile`. | Passed |
| `calendarRejectsInvalidDurationEquivalenceClasses` | Zero, negative, nonnumeric, unsupported-unit, and unitless durations throw a `ResponseStatusException`. | All five duration parameter values threw `ResponseStatusException`. | Passed |
| `calendarRejectsEndBeforeStartAndInvalidDateClasses` | A reversed range or impossible date throws a `ResponseStatusException`. | Both the reversed date range and `2026-02-30` threw `ResponseStatusException`. | Passed |
