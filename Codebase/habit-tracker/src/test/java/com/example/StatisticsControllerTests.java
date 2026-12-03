package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.web.server.ResponseStatusException;

class StatisticsControllerTests {
    private static final DateTimeFormatter DATABASE_DATE =
            DateTimeFormatter.ofPattern("MM-dd-uuuu", Locale.ROOT);

    @TempDir
    Path tempDir;

    private DatabaseSetup databaseSetup;
    private StatisticsController controller;
    private int userId;
    private MockHttpSession session;

    @BeforeEach
    void setUp() throws Exception {
        databaseSetup = new DatabaseSetup(tempDir, "statistics.db");
        databaseSetup.createTables();
        UserTable userTable = new UserTable(databaseSetup);
        userTable.addUser(new UserModel("statistics-user", "password-hash", "statistics@example.com"));
        userId = userTable.getUserId("statistics-user");
        controller = new StatisticsController(userTable, databaseSetup);
        session = new MockHttpSession();
        session.setAttribute("user", "statistics-user");
    }

    @Test
    void calculatesDailyAverageStreakAndCurrentTaskFrequencies() throws Exception {
        LocalDate today = LocalDate.now();
        TaskInfoTable taskInfoTable = new TaskInfoTable(databaseSetup);
        TaskLogTable taskLogTable = new TaskLogTable(databaseSetup);

        taskInfoTable.addTask(new TaskModel(
                userId, "Read", 1, "time", "morning",
                databaseDate(today.minusDays(2)), databaseDate(today)));
        taskInfoTable.addTask(new TaskModel(
                userId, "Walk", 1, "time", "all day",
                databaseDate(today.minusDays(1)), databaseDate(today)));
        int readId = taskInfoTable.getTaskId(userId, "Read");
        int walkId = taskInfoTable.getTaskId(userId, "Walk");

        taskLogTable.addLog(new TaskLogModel(userId, readId, databaseDate(today.minusDays(2)), false));
        taskLogTable.addLog(new TaskLogModel(userId, readId, databaseDate(today.minusDays(1)), true));
        taskLogTable.addLog(new TaskLogModel(userId, readId, databaseDate(today), true));
        taskLogTable.addLog(new TaskLogModel(userId, walkId, databaseDate(today.minusDays(1)), true));
        taskLogTable.addLog(new TaskLogModel(userId, walkId, databaseDate(today), true));

        StatisticsController.Statistics statistics = controller.getStatistics(session);

        assertEquals(2, statistics.completedAllTasksStreak());
        assertEquals(67, statistics.averageDailyCompletion());
        assertEquals(2, statistics.activeTasks().size());
        assertEquals("all day", statistics.activeTasks().get(0).timeOfDay());
        assertEquals(100, statistics.activeTasks().get(0).completionFrequency());
        assertEquals("morning", statistics.activeTasks().get(1).timeOfDay());
        assertEquals(67, statistics.activeTasks().get(1).completionFrequency());
    }


    // Data Flow Test: Path - [1, 2, 4, 5, 7, 8, 11, 12, 5, 7, 8, 11, 12, 5, 7, 8, 10, 6].
    // Three days worth of tasks exist with only the two most recent days being fully complete.
    // So, the loop body is accessed three times with 2 repeats, streak increments twice, and the 
    // break statement is executed. A streak of 2 is returned.
    @Test
    void CalculateStreak_ThreeDaysTwoMostRecentComplete_2() throws Exception {
        LocalDate queryDate = LocalDate.of(2026, 1, 20);
        LocalDate queryDateMinus1 = LocalDate.of(2026, 1, 19);
        LocalDate queryDateMinus2 = LocalDate.of(2026, 1, 18);

        Map<LocalDate, Integer> scheduledTasksByDate = new HashMap<>();
        Map<LocalDate, Integer> completedTasksByDate = new HashMap<>();

        scheduledTasksByDate.put(queryDate, 4);
        completedTasksByDate.put(queryDate, 4);

        scheduledTasksByDate.put(queryDateMinus1, 4);
        completedTasksByDate.put(queryDateMinus1, 4);

        scheduledTasksByDate.put(queryDateMinus2, 4);
        completedTasksByDate.put(queryDateMinus2, 2);

        int streak = StatisticsController.calculateStreak(queryDate, queryDateMinus2, scheduledTasksByDate, completedTasksByDate);

        assertEquals(2, streak);
    }

    // Data Flow Test: Path - [1, 2, 4, 5, 7, 9, 12, 5, 7, 9, 12, 5, 7, 8, 11, 12, 5, 6]
    // The two most recent days do not have any sheduled tasks, the third does and is complete.
    // So, the loop body is accessed three times, the continue statement is run twice, 
    // streak increments once, and the loop condition turns false. A streak of one is returned.
    @Test
    void CalculateStreak_TwoRecentDaysNoTasksThirdDayComplete_1() throws Exception {
        LocalDate queryDate = LocalDate.of(2026, 1, 20);
        LocalDate queryDateMinus2 = LocalDate.of(2026, 1, 18);

        Map<LocalDate, Integer> scheduledTasksByDate = new HashMap<>();
        Map<LocalDate, Integer> completedTasksByDate = new HashMap<>();

        scheduledTasksByDate.put(queryDateMinus2, 4);
        completedTasksByDate.put(queryDateMinus2, 4);

        int streak = StatisticsController.calculateStreak(queryDate, queryDateMinus2, scheduledTasksByDate, completedTasksByDate);

        assertEquals(1, streak);
    }

    // Data Flow Test: Path - [1, 2, 4, 5, 7, 8, 10, 6].
    // The number of completed tasks for the query day does not equal the
    // number of scheduled tasks for that day. So, the loop body is 
    // accessed once with no repeats, streak does not increment, and the 
    // break statement is executed. A streak of zero is returned.
    @Test
    void CalculateStreak_FailedToCompleteAllTasksForQueryDay_0() throws Exception {
        LocalDate queryDate = LocalDate.of(2026, 1, 20);
        LocalDate earliestStartDate = LocalDate.of(2026, 1, 20);
        Map<LocalDate, Integer> scheduledTasksByDate = new HashMap<>();
        Map<LocalDate, Integer> completedTasksByDate = new HashMap<>();

        scheduledTasksByDate.put(earliestStartDate, 4);
        completedTasksByDate.put(earliestStartDate, 2);

        int streak = StatisticsController.calculateStreak(queryDate, earliestStartDate, scheduledTasksByDate, completedTasksByDate);

        assertEquals(0, streak);
    }

    // Data Flow Test: Path - [1, 2, 4, 5, 6].
    // There exists no active tasks before the query date, so the loop 
    // condition is immediately false and a streak of zero is returned.
    @Test
    void CalculateStreak_NoTasksBeforeQueryDate_0() throws Exception {
        LocalDate queryDate = LocalDate.of(2026, 1, 20);
        LocalDate earliestStartDate = LocalDate.of(2026, 2, 22);
        Map<LocalDate, Integer> scheduledTasksByDate = new HashMap<>();
        Map<LocalDate, Integer> completedTasksByDate = new HashMap<>();

        scheduledTasksByDate.put(earliestStartDate, 2);

        int streak = StatisticsController.calculateStreak(queryDate, earliestStartDate, scheduledTasksByDate, completedTasksByDate);

        assertEquals(0, streak);
    }

    // Data Flow Test: Path - [1, 2, 3].
    // earliestStartDate = null, so the method immediately 
    // returns zero and does not reach the loop.
    @Test
    void CalculateStreak_EarliestStartDateIsNull_0() throws Exception {
        LocalDate queryDate = LocalDate.of(2026, 1, 20);
        LocalDate earliestStartDate = null;
        Map<LocalDate, Integer> scheduledTasksByDate = new HashMap<>();
        Map<LocalDate, Integer> completedTasksByDate = new HashMap<>();

        int streak = StatisticsController.calculateStreak(queryDate, earliestStartDate, scheduledTasksByDate, completedTasksByDate);

        assertEquals(0, streak);
    }


    @Test
    void statisticsRequireAnAuthenticatedSession() {
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.getStatistics(new MockHttpSession()));

        assertEquals(401, exception.getStatusCode().value());
    }

    private static String databaseDate(LocalDate date) {
        return DATABASE_DATE.format(date);
    }
}
