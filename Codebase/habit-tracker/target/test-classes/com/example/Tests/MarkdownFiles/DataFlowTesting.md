# Data Flow Testing
## Section of Code Being Tested
- The [calculateStreak()](../../../../../../main/java/com/example/StatisticsController.java#L120-L141) method in StatisticsController.java.
- This method takes in a day to query the streak of, the earliest start date of all the scheduled tasks, a hash map of dates to the number of scheduled tasks on said date, and a hash map of dates to the number of tasks completed on said date. It then counts backwards from the query day, calculating the user's overall total streak. 

<br>

## Def-Use Control Flow Diagram
![Data Flow Testing Control Flow Graph](DiagramsAndTables/data-flow-CFG.jpg)
Figure 1: Control Flow Graph of calculateStreak() function

<br>



## Variables, Definitions, and Uses
| Variable | Defined at Node | Used at Node | Used at Edge |
| :--- | :---: | :---: | :---: |
| today | 1 | 4 | None |
| earliestStartDate | 1 | None | (2, 3), (2, 4), (5, 6), (5, 7) |
| scheduledTasksByDate | 1 | 7 | None |
| completedTasksByDate | 1 | None | (8, 10), (8, 11) |
| streak | 4, 11 | 6, 11 | None |
| date | 4, 12 | 7, 12 | (5, 6), (5, 7), (8, 10), (8, 11) |
| scheduledTasks | 7 | None | (7, 8), (7, 9), (8, 10), (8, 11) |

<br>

## Test Requirements for All-DU-Paths Coverage
The tests must traverse every possible way to get from each variable's definitions to each of its uses.\
Each required path below begins at a def and ends at a use without any redefinitions in between.


## Required Paths for All-DU-Paths Coverage
| Variable | All-du-paths |
| :--- | :---: |
| today | [1, 2, 4] |
| earliestStartDate | [1, 2, 3], [1, 2, 4], [1, 2, 4, 5, 6], [1, 2, 4, 5, 7] |
| scheduledTasksByDate | [1, 2, 4, 5, 7] |
| completedTasksByDate | [1, 2, 4, 5, 7, 8, 10], [1, 2, 4, 5, 7, 8, 11] |
| streak | [4, 5, 6], [4, 5, 7, 8, 10, 6], [4, 5, 7, 8, 11], [11, 12, 5, 6], [11, 12, 5, 7, 8, 10, 6], [11, 12, 5, 7, 8, 11] |
| date | [4, 5, 7], [4, 5, 7, 8, 11, 12], [4, 5, 7, 9, 12], [4, 5, 6], [4, 5, 7, 8, 10], [4, 5, 7, 8, 11], [12, 5, 7], [12, 5, 7, 9, 12], [12, 5, 7, 8, 11, 12], [12, 5, 6], [12, 5, 7, 8, 10], [12, 5, 7, 8, 11] |
| scheduledTasks | [7, 8], [7, 9], [7, 8, 10], [7, 8, 11] |

<br>

## Test Paths
The test paths below traverse every single required path.
1) [1, 2, 4, 5, 7, 8, 11, 12, 5, 7, 8, 11, 12, 5, 7, 8, 10, 6]
2) [1, 2, 4, 5, 7, 9, 12, 5, 7, 9, 12, 5, 7, 8, 11, 12, 5, 6]
3) [1, 2, 4, 5, 7, 8, 10, 6]
4) [1, 2, 4, 5, 6]
5) [1, 2, 3]


<br>


## Tests and Test cases
The tests are placed inside StatisticsControllerTests.java and not a separate data flow testing file because the method being tested is package private to java/com/example and inaccessible from the MarkdownFiles directory.

| Test Path | Input | Expected Output | Actual Output |Location of Test | 
| :---: | :---: | :---: | :---: | :---: | 
| 1 | today = 2026-01-20, <br> earliestStartDate = 2026-01-18, <br> scheduledTasksByDate = {Jan 20: 4, Jan 19: 4, Jan 18: 4}, <br> completedTasksByDate = {Jan 20: 4, Jan 19: 4, Jan 18: 2} | 2 | 2 | [StatisticsControllerTests.java: CalculateStreak_ThreeDaysTwoMostRecentComplete_2()](../../StatisticsControllerTests.java#L76-L101) |
| 2 | today = 2026-01-20, <br> earliestStartDate = 2026-01-18, <br> scheduledTasksByDate = {Jan 18: 4}, <br> completedTasksByDate = {Jan 18: 4} | 1 | 1 | [StatisticsControllerTests.java: CalculateStreak_TwoRecentDaysNoTasksThirdDayComplete_1()](../../StatisticsControllerTests.java#L103-L121) | 
| 3 | today = 2026-01-20, <br> earliestStartDate = 2026-01-20, <br> scheduledTasksByDate = {Jan 20: 4}, <br> completedTasksByDate = {Jan 20: 2} | 0 | 0 |[StatisticsControllerTests.java: CalculateStreak_FailedToCompleteAllTasksForQueryDay_0()](../../StatisticsControllerTests.java#L123-L141) |
| 4 | today = 2026-01-20, <br> earliestStartDate = 2026-02-22, <br> scheduledTasksByDate = {Feb 22: 2}, <br> completedTasksByDate = empty hash map | 0 | 0 |[StatisticsControllerTests.java: CalculateStreak_NoTasksBeforeQueryDate_0()](../../StatisticsControllerTests.java#L143-L158) | 
| 5 | today = 2026-01-20, <br> earliestStartDate = null, <br> scheduledTasksByDate = empty hash map, <br> completedTasksByDate = empty hash map <br> | 0 | 0 |[StatisticsControllerTests.java: CalculateStreak_EarliestStartDateIsNull_0()](../../StatisticsControllerTests.java#L160-L173) |
