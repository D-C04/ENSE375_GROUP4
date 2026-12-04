# Use Case Test Coverage

The use case suite exercises complete user workflows through the application's controllers and database-backed services.

**Contents**

- [Account registration, login, dashboard, and logout](#account-registration-login-dashboard-and-logout)
- [Profile view, update, and account deletion](#profile-view-update-and-account-deletion)
- [Calendar habit creation, completion, note, and deletion](#calendar-habit-creation-completion-note-and-deletion)
- [Statistics reporting after a habit is logged](#statistics-reporting-after-a-habit-is-logged)
- [Existing controller use-case coverage](#existing-controller-use-case-coverage)

## Account registration, login, dashboard, and logout

**Use case test:** [accountUseCaseRegistersLogsInAndLogsOut](../TestFiles/UseCaseTests.java#L46-L59)  
**Application:** [sign up and login](../../../../../../../src/main/java/com/example/AuthController.java#L34-L71), [dashboard](../../../../../../../src/main/java/com/example/AuthController.java#L62-L71), [logout](../../../../../../../src/main/java/com/example/AuthController.java#L78-L82)

| Steps | Description |
|---|---|
| **Main Success Scenario** | |
| 1. | **A:** The user submits a unique username, email, and password. |
| | **S:** The application registers the account and redirects to login. |
| 2. | **A:** The user enters the registered username and password. |
| | **S:** The application validates the credentials and opens the dashboard. |
| 3. | **A:** The user requests logout. |
| | **S:** The application invalidates the session and returns to login. |
| **Extensions** | |
| 1a. | Registration fails: the application displays the sign-up error and does not create an account. |
| 2a. | Credentials are invalid: the application redirects to login with an error. |

## Profile view, update, and account deletion

**Use case test:** [profileUseCaseViewsUpdatesAndDeletesAnAccount](../TestFiles/UseCaseTests.java#L61-L76)  
**Application:** [profile loading](../../../../../../../src/main/java/com/example/ProfileController.java#L29-L50), [profile update validation and persistence](../../../../../../../src/main/java/com/example/ProfileController.java#L92-L145), [logout](../../../../../../../src/main/java/com/example/ProfileController.java#L155-L169)

| Steps | Description |
|---|---|
| **Main Success Scenario** | |
| 1. | **A:** The logged-in user opens the profile page. |
| | **S:** The application loads and displays the current account details. |
| 2. | **A:** The user submits updated account details. |
| | **S:** The application validates and saves the changes, then returns to the profile. |
| 3. | **A:** The user requests account deletion. |
| | **S:** The application deletes the account, invalidates the session, and redirects to login. |
| **Extensions** | |
| 2a. | The username is shorter than eight characters: the application rejects the update with an invalid-username error. |
| 2b. | The email is invalid or already in use: the application rejects the update with the corresponding error. |
| 2c. | The password is shorter than eight characters: the application rejects the update with an invalid-password error. |
| 3a. | The user is not logged in: the application redirects to login without deleting an account. |

## Calendar habit creation, completion, note, and deletion

**Use case test:** [calendarUseCaseCreatesEditsCompletesAndDeletesHabit](../TestFiles/UseCaseTests.java#L78-L103)  
**Application:** [day and note retrieval](../../../../../../../src/main/java/com/example/CalendarController.java#L84-L117), [habit creation](../../../../../../../src/main/java/com/example/CalendarController.java#L119-L150), [habit update](../../../../../../../src/main/java/com/example/CalendarController.java#L152-L184), [habit deletion](../../../../../../../src/main/java/com/example/CalendarController.java#L186-L197), [completion](../../../../../../../src/main/java/com/example/CalendarController.java#L199-L224)

| Steps | Description |
|---|---|
| **Main Success Scenario** | |
| 1. | **A:** The logged-in user creates a habit for a selected date range. |
| | **S:** The application stores the habit and makes it available on scheduled dates. |
| 2. | **A:** The user marks the habit complete for a date and adds a note. |
| | **S:** The application saves the completion status and note, then displays them in the selected day. |
| 3. | **A:** The user deletes the habit. |
| | **S:** The application removes the habit and its scheduled-day entry. |
| **Extensions** | |
| 1a. | A habit with the same name already exists: the application rejects creation. |
| 1b. | The selected date is invalid: the application rejects the date and does not save the habit. |
| 2a. | The habit is not scheduled for the selected date: the application rejects the completion update. |
| 2b. | The user is not authenticated: the application returns an unauthorized response. |

## Statistics reporting after a habit is logged

**Use case test:** [statisticsUseCaseReportsCompletionAfterHabitsAreLogged](../TestFiles/UseCaseTests.java#L105-L128)  
**Application:** [statistics aggregation](../../../../../../../src/main/java/com/example/StatisticsController.java#L35-L99)

| Steps | Description |
|---|---|
| **Main Success Scenario** | |
| 1. | **A:** The logged-in user creates and schedules one or more habits. |
| | **S:** The application records the habits and their scheduled date ranges. |
| 2. | **A:** The user logs a completion for a scheduled habit. |
| | **S:** The application stores the completion log. |
| 3. | **A:** The user opens the statistics page. |
| | **S:** The application calculates the streak, average completion, and active-task frequencies. |
| **Extensions** | |
| 1a. | No habits are scheduled: the application reports zero completion statistics. |
| 2a. | A completion is logged outside the habit date range: the application does not include it in statistics. |
| 3a. | The user is not authenticated: the application returns an unauthorized response. |

## Existing controller use-case coverage

These controller tests cover individual user interactions against the test database and complement the multi-step workflows above.

| Example | Application code | Existing test |
|---|---|---|
| View/edit a profile, validate and update details, delete an account, and log out | [Profile controller actions](../../../../../../../src/main/java/com/example/ProfileController.java#L29-L169) | [Profile controller use cases](../../../../../../../src/test/java/com/example/ProfileControllerTests.java#L36-L160) |
| Add, complete, and view a habit with its note; manage its date range and deletion | [Calendar day and task actions](../../../../../../../src/main/java/com/example/CalendarController.java#L84-L224) | [Calendar controller use cases](../../../../../../../src/test/java/com/example/CalendarControllerTests.java#L38-L112) |
| Review daily completion, streak, and active-task frequencies | [Statistics calculation](../../../../../../../src/main/java/com/example/StatisticsController.java#L35-L99) | [Statistics calculation use case](../../../../../../../src/test/java/com/example/StatisticsControllerTests.java#L42-L72) |

## Expected and actual execution results

| Test case | Expected result | Actual result | Status |
|---|---|---|---|
| `accountUseCaseRegistersLogsInAndLogsOut` | Sign-up redirects to the login registration state, login opens the dashboard and sets the session user, and logout invalidates the session. | Registration returned `redirect:/login?registered`; login returned `redirect:/dashboard`; the session contained `usecaser`; logout returned `redirect:/login?logout` and invalidated the session. | Passed |
| `profileUseCaseViewsUpdatesAndDeletesAnAccount` | The profile loads, valid details update the user record, account deletion removes the account, and the session is invalidated. | The profile returned `Profile`; the email changed to `updated@example.com`; deletion returned `redirect:/login?deleted`; the account was deleted and the session was invalidated. | Passed |
| `calendarUseCaseCreatesEditsCompletesAndDeletesHabit` | Creating a habit succeeds, completion and note values are stored and retrieved, and deleting the habit removes it from the selected day. | A task named `Read` was created; the day showed the task as completed with the note `Finished a chapter.`; deletion left the selected day without tasks. | Passed |
| `statisticsUseCaseReportsCompletionAfterHabitsAreLogged` | After one logged completion, statistics report a streak of 1 and include the active task. | Statistics returned `completedAllTasksStreak() == 1` and one active task. | Passed |
