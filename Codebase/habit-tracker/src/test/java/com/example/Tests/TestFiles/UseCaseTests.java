package com.example.Tests.TestFiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ExtendedModelMap;

import com.example.AuthController;
import com.example.CalendarController;
import com.example.DatabaseSetup;
import com.example.ProfileController;
import com.example.StatisticsController;
import com.example.TaskInfoTable;
import com.example.TaskLogTable;
import com.example.UserAuth;
import com.example.UserModel;
import com.example.UserTable;

class UseCaseTests {
    @TempDir
    Path tempDir;

    private DatabaseSetup databaseSetup;
    private UserTable userTable;
    private UserAuth userAuth;

    @BeforeEach
    void setUp() throws Exception {
        databaseSetup = new DatabaseSetup(tempDir, "use-case.db");
        databaseSetup.createTables();
        userTable = new UserTable(databaseSetup);
        userAuth = new UserAuth(userTable);
    }

    @Test
    void accountUseCaseRegistersLogsInAndLogsOut() {
        AuthController auth = new AuthController(userAuth);
        MockHttpSession session = new MockHttpSession();

        assertEquals("redirect:/login?registered",
                auth.signup("usecaser", "usecase@example.com", "password123"));
        assertEquals("redirect:/dashboard",
                auth.login("usecaser", "password123", session));
        assertEquals("usecaser", session.getAttribute("user"));
        assertEquals("dashboard", auth.dashboard(session, new ExtendedModelMap()));
        assertEquals("redirect:/login?logout", auth.logout(session));
        assertTrue(session.isInvalid());
    }

    @Test
    void profileUseCaseViewsUpdatesAndDeletesAnAccount() throws SQLException {
        userTable.addUser(new UserModel("usecaser", "oldhash", "usecase@example.com"));
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", "usecaser");
        ProfileController profile = new ProfileController(userTable);
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("Profile", profile.getProfile(session, model));
        assertEquals("redirect:/profile",
                profile.updateProfileDetails(session, "usecaser", "updated@example.com", "newpassword"));
        assertNotNull(userTable.getUserByUsername("usecaser"));
        assertEquals("updated@example.com", userTable.getUserByUsername("usecaser").getUserEmail());
        assertEquals("redirect:/login?deleted", profile.deleteAccount(session));
        assertTrue(session.isInvalid());
    }

    @Test
    void calendarUseCaseCreatesEditsCompletesAndDeletesHabit() throws SQLException {
        userTable.addUser(new UserModel("usecaser", "oldhash", "usecase@example.com"));
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", "usecaser");
        CalendarController calendar = new CalendarController(userTable, databaseSetup);

        CalendarController.CalendarTask task = calendar.createTask(
                new CalendarController.CreateTaskRequest(
                        "Read", null, "2026-02-01", "2026-02-03", "30 min", "Morning"),
                session);
        assertEquals("Read", task.taskName());

        calendar.updateCompletion(task.taskId(), "2026-02-02",
                new CalendarController.CompletionRequest(true), session);
        calendar.saveNote(
                new CalendarController.SaveNoteRequest("2026-02-02", "Finished a chapter."),
                session);

        CalendarController.CalendarDay day = calendar.getDay("2026-02-02", session);
        assertTrue(day.tasks().get(0).completed());
        assertEquals("Finished a chapter.", day.note());

        calendar.deleteTask(task.taskId(), session);
        assertTrue(calendar.getDay("2026-02-02", session).tasks().isEmpty());
    }

    @Test
    void statisticsUseCaseReportsCompletionAfterHabitsAreLogged() throws Exception {
        userTable.addUser(new UserModel("usecaser", "oldhash", "usecase@example.com"));
        int userId = userTable.getUserId("usecaser");
        TaskInfoTable taskTable = new TaskInfoTable(databaseSetup);
        TaskLogTable logTable = new TaskLogTable(databaseSetup);
        LocalDate todayDate = LocalDate.now();
        DateTimeFormatter databaseDate =
                DateTimeFormatter.ofPattern("MM-dd-uuuu", Locale.ROOT);
        String today = databaseDate.format(todayDate);
        String start = databaseDate.format(todayDate.minusDays(2));
        taskTable.addTask(new com.example.TaskModel(
                userId, "Read", 1, "time", "morning", start, today));
        int taskId = taskTable.getTaskId(userId, "Read");
        logTable.addLog(new com.example.TaskLogModel(userId, taskId, today, true));

        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", "usecaser");
        StatisticsController.Statistics statistics =
                new StatisticsController(userTable, databaseSetup).getStatistics(session);

        assertEquals(1, statistics.completedAllTasksStreak());
        assertEquals(1, statistics.activeTasks().size());
    }
}
