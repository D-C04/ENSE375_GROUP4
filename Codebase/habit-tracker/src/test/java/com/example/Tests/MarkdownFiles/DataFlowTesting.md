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
| Variable | Def Node | Use Node | Use Edge |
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
