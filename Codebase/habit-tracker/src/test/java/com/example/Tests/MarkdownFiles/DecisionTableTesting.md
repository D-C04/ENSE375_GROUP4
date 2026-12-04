# Decision Table Testing
## Section of Code Being Tested
- The note functionality of the application's calendar page.
- The notes are being tested to ensure that existing database note entries are visible when they should be and that notes are not saved when they should not be.

<br>

## Decision Table
![Decision Table](DiagramsAndTables/descision-table.jpg)
Figure 1: Decision Table - shows the condition and action stubs, combinations of relevant condition stubs, and the actions corresponding to each rule

<br>

## Test Requirements
The actions corresponding to each of the 9 rules must be validated for proper system behaviour.

<br>

## Setup
Before following the tests below, ensure that the database is empty. Locate the .habittracker folder likely location in your home directory. Then, delete or relocate any existing habittracker.db files and re-run the application. A new habittracker.db file will be created in the same location. Open up and view this newly created .db file. This should only be done once before testing the first rule below.

After ensuring the database is empty and running the application, locate the site's calendar page.

Follow the rule validation in the order below. Start at rule 1 and finish at rule 9.

<br>

## Tests and Test Cases

The actions described in the decision table involve UI and database changes, some of which would be difficult to create JUnit tests for. Most of the test cases were, therefore, validated manually with UI and database checks

| Rule | Steps | Expected Behaviour | Actual Behaviour| Relevant JUnit Tests | 
| :---: | :---: | :---: | :---: | :---: | 
| 1 | - Select the date: 2026-dec-3 <br> - Select the date: 2026-dec-2  | - Note box display for Dec 2: an empty note <br> - The db note table has zero entries | - Note box display for Dec 2: an empty note <br> - The db note table has zero entries| None | 
| 2 | - Select the date: 2026-dec-3 <br> - Type "Note 1" into the note box <br> - Select the date: 2026-dec-2 <br> - Select the date: 2026-dec-3 | - Note box display for Dec 3: empty note <br> - Zero db note table entries exist for Dec 3 | - Note box display for Dec 3: empty note <br> - Zero db note table entries exist for Dec 3 | None | 
| 3 | - Select the date: 2026-dec-3 | - Note box display for Dec 3: empty note | - Note box display for Dec 3: empty note | None | 
| 4 | - Select the date: 2026-dec-3 <br> - Type "Note 1" into the note box <br> - Click off of the note box | - Note box display for Dec 3: "Note 1" <br> - Zero db note table entries exist for Dec 3 |  - Note box display for Dec 3: "Note 1" <br> - Zero db note table entries exist for Dec 3 | None | 
| 5 | - Select the date: 2026-dec-4 <br> - Press the "Save Notes" button | - Note box display for Dec 4: an empty note <br> - There is now an empty entry in the db note table for Dec 4 with noteId = 1|  - Note box display for Dec 4: an empty note <br> - There is now an empty entry in the db note table for Dec 4 with noteId = 1| Test 1 | 
| 6 | - Select the date: 2026-dec-5 <br> - Write "Note 2" into the note box <br> - Press the "Save Notes" button | - Note box display for Dec 5: "Note 2" <br> - db note table contains a Dec 5 entry containing the text "Note 2" with a noteID = 2 | - Note box display for Dec 5: "Note 2" <br> - db note table contains a Dec 5 entry containing the text "Note 2" with a noteID = 2| Test 2 | 
| 7 | - Select the date: 2026-dec-6 <br> - Select the date: 2026-dec-5 | - Note box display for Dec 5: "Note 2" <br> - db note table contains a singular Dec 5 entry containing the text "Note 2" with a noteID = 2  | - Note box display for Dec 5: "Note 2" <br> - db note table contains a singular Dec 5 entry containing the text "Note 2" with a noteID = 2  | None | 
| 8 | - Select the date: 2026-dec-5 <br> - Replace the existing note box text with "Note 3" <br> - Click off of the note box | - Note box display for Dec 5: "Note 3" <br> - The note table db entry for Dec 5 is "Note 2" with noteID = 2 | - Note box display for Dec 5: "Note 3" <br> - The note table db entry for Dec 5 is "Note 2" with noteID = 2 | None | 
| 9 | - Select the date: 2026-dec-6 <br> - Select the date: 2026-dec-5 <br> - Press the "Save Notes" button | - Note box display for Dec 5: "Note 2" <br> - There exists only one database entry for Dec 5 <br> - The note ID for Dec 5 = 3 | - Note box display for Dec 5: "Note 2" <br> - There exists only one database entry for Dec 5 <br> - The note ID for Dec 5 = 3  | Test 3 | 

- Test 1: [AddNote_FirstNote_NoteInDbIsCorrect()](../../NoteTableTests.java#L60-L79)
    - Verifies that the first note entered into the note table is added correctly. Makes sure the userId, noteText, and noteDate are all correct.
- Test 2: [AddNote_DuplicateIdsDiffDay_BothNotesInTable()](../../NoteTableTests.java#L175-L206)
    - Verifies that the first and second notes entered into the note table are added correctly. Makes sure the userIds, noteTexts, and noteDates are all correct.
- Test 3: [AddNote_NoteAlreadyExistsForThatDay_DbIsUpdated()](../../NoteTableTests.java#L108-L148)
    - Verifies that a note gets replaced when being resaved.

