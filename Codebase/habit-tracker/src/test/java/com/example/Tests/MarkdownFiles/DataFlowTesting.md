# Data Flow Testing
## Section of Code Being Tested
- The calculateStreak() method in StatisticsController.java

<br>

## Def-Use Control Flow Diagram
< ------------ Link to image ------------ >
<br>
<br>
<br>
<br>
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

## Test Requirements 
## DU Pairs
| Variable | DU Pairs |
| :--- | :---: |
| today | (1, 4) |
| earliestStartDate | (1, (2, 3)) , (1, (2, 4)) , (1, (5, 6)) , (1, (5, 7)) |
| scheduledTasksByDate | (1, 7) |
| completedTasksByDate | (1, (8, 10)) , (1, (8, 11)) |
| streak | (4, 6) , (4, 11) , (11, 6) , (11, 11) |
| date | (4, 7) , (4, 12) , (4, (5, 6)) , (4, (5, 7)) , (4, (8, 10)) , (4, (8, 11)) , (12, 7) , (12, 12) , (12, (5, 6)) , (12, (5, 7)) , (12, (8, 10)) , (12, (8, 11)) |
| scheduledTasks | (7, (7, 8)) , (7, (7, 9)) , (7, (8, 10)) , (7, (8, 11)) |

<br>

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
1) [1, 2, 4, 5, 7, 8, 11, 12, 5, 7, 8, 11, 12, 5, 7, 8, 10, 6]
2) [1, 2, 4, 5, 7, 9, 12, 5, 7, 9, 12, 5, 7, 8, 11, 12, 5, 6]
3) [1, 2, 4, 5, 7, 8, 10, 6]
4) [1, 2, 4, 5, 6]
5) [1, 2, 3]


<br>


## Tests and Test cases
| Test Path | Expected Output | Location of Test | 
| :--- | :---: | :---: | 
| 1 | 2 | [StatisticsControllerTests.java: CalculateStreak_ThreeDaysTwoMostRecentComplete_2()](../../StatisticsControllerTests.java#void-CalculateStreak_ThreeDaysTwoMostRecentComplete_2) |
| 2 | 1 | [StatisticsControllerTests.java: CalculateStreak_TwoRecentDaysNoTasksThirdDayComplete_1()](../../StatisticsControllerTests.java#void-CalculateStreak_TwoRecentDaysNoTasksThirdDayComplete_1) | 
| 3 | 0 | [StatisticsControllerTests.java: CalculateStreak_FailedToCompleteAllTasksForQueryDay_0()](../../StatisticsControllerTests.java#void-CalculateStreak_FailedToCompleteAllTasksForQueryDay_0) |
| 4 | 0 | [StatisticsControllerTests.java: CalculateStreak_NoTasksBeforeQueryDate_0()](../../StatisticsControllerTests.java#void-CalculateStreak_NoTasksBeforeQueryDate_0) | 
| 5 | 0 | [StatisticsControllerTests.java: CalculateStreak_EarliestStartDateIsNull_0()](../../StatisticsControllerTests.java#void-CalculateStreak_EarliestStartDateIsNull_0) |
