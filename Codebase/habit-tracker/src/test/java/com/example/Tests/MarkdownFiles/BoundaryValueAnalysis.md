<h1>Boundary Value Analysis</h1>
<line>

**<h3>Defined variables:</h3>**

TaskName, TaskStartDate, TaskEndDate,

**<h3> Test requirements: </h3>**

+ TaskName is between 1 to 60 characters 

+ taskStartDate must be a valid date in the calendar 

+ TaskEndDate must be a valid date in the calendar

+ TaskStartDate must not come after TaskEndDate and TaskEndDate must not come before TaskStartDate
Invalid inputs show an error message 



**<h3>Test Cases:</h3>**
I will perform Robust Boundary Value Analysis, the test cases are:
min, min+, min-, nom, max, max-, max+

**<h4> TaskName test cases:<h4>**
+ min= 1
+ min+= 2
+ min-= 0
+ nom= 30
+ max= 60
+ max-= 59
+ max+= 61

**<h4> TaskStartDate and TaskEndDate: <h4>**
Lets take for example, that the user wants to enter values for start date and end date between September 1, 2026 and December 1, 2026. A user can complete a task on the same day of creating it.

**<h4> TaskStartDate and TaskEndDate cases:<h4>**
+ min= September 1, 2026
+ min+= September 2, 2026
+ min-= August 31, 2026
+ nom= November 1, 2026
+ max= December 1,2026
+ max-= November 30, 2026
+ max+= December 2, 2026


***


**<h3>Table(s):<h3>**

<line></line>


| Test ID | Task Name | TaskStartDate | TaskEndDate | Expected Output | Actual Output |
|---------|-----------|---------------|-------------|-----------------|---------------|
| 1  | min  | nom  | nom  | Task Created  |  |
| 2  | min+ | nom  | nom  | Task Created  |  |
| 3  | min- | nom  | nom  | Error message |  |
| 4  | nom  | nom  | nom  | Task Created  |  |
| 5  | max  | nom  | nom  | Task Created  |  |
| 6  | max- | nom  | nom  | Task Created  |  |
| 7  | max+ | nom  | nom  | Error message |  |
| 8  | nom  | min  | nom  | Task Created  |  |
| 9  | nom  | min+ | nom  | Task Created  |  |
| 10 | nom  | min- | nom  | Error message |  |
| 11 | nom  | nom  | nom  | Task Created  |  |
| 12 | nom  | max  | nom  | Error message |  |
| 13 | nom  | max- | nom  | Error message |  |
| 14 | nom  | max+ | nom  | Error message |  |
| 15 | nom  | nom  | min  | Error message |  |
| 16 | nom  | nom  | min+ | Error message |  |
| 17 | nom  | nom  | min- | Error message |  |
| 18 | nom  | nom  | nom  | Task Created  |  |
| 19 | nom  | nom  | max  | Task Created  |  |
| 20 | nom  | nom  | max- | Task Created  |  |
| 21 | nom  | nom  | max+ | Error message |  |


**<h3>Test Suite</h3>**

| Test ID | TaskNameChar | TaskStartDate | TaskEndDate  | Expected Output | Actual Output |
|---------|--------------|---------------|--------------|-----------------|---------------|
| 1  | 1  | Nov 1, 2026  | Nov 1, 2026  | Task Created  | Task Created  |
| 2  | 2  | Nov 1, 2026  | Nov 1, 2026  | Task Created  | Task Created  |
| 3  | 0  | Nov 1, 2026  | Nov 1, 2026  | Error message | Error message |
| 4  | 30 | Nov 1, 2026  | Nov 1, 2026  | Task Created  | Task Created  |
| 5  | 60 | Nov 1, 2026  | Nov 1, 2026  | Task Created  | Task Created  |
| 6  | 59 | Nov 1, 2026  | Nov 1, 2026  | Task Created  | Task Created  |
| 7  | 61 | Nov 1, 2026  | Nov 1, 2026  | Error message | Error message |
| 8  | 30 | Sep 1, 2026  | Nov 1, 2026  | Task Created  | Task Created  |
| 9  | 30 | Sep 2, 2026  | Nov 1, 2026  | Task Created  | Task Created  |
| 10 | 30 | Aug 31, 2026 | Nov 1, 2026  | Error message | Error message |
| 11 | 30 | Nov 1, 2026  | Nov 1, 2026  | Task Created  | Task Created  |
| 12 | 30 | Dec 1, 2026  | Nov 1, 2026  | Error message | Error message |
| 13 | 30 | Nov 30, 2026 | Nov 1, 2026  | Error message | Error message |
| 14 | 30 | Dec 2, 2026  | Nov 1, 2026  | Error message | Error message |
| 15 | 30 | Nov 1, 2026  | Sep 1, 2026  | Error message | Error message |
| 16 | 30 | Nov 1, 2026  | Sep 2, 2026  | Error message | Error message |
| 17 | 30 | Nov 1, 2026  | Aug 31, 2026 | Error message | Error message |
| 18 | 30 | Nov 1, 2026  | Nov 1, 2026  | Task Created  | Task Created  |
| 19 | 30 | Nov 1, 2026  | Dec 1, 2026  | Task Created  | Task Created  |
| 20 | 30 | Nov 1, 2026  | Nov 30, 2026 | Task Created  | Task Created  |
| 21 | 30 | Nov 1, 2026  | Dec 2, 2026  | Error message | Error message |


***


[Use the link to view the first test, followed by the rest of the tests](../TestFiles/BoundaryValueTest.java#78). I named my tests in accordance to the TestIDs highlighted in the table above.

To view the full testing file, please refer to: [Boundary Value Analysis](../TestFiles/BoundaryValueTest.java) 













