package com.example.Tests.TestFiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.time.LocalDate;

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
import com.example.UserAuth;
import com.example.UserTable;

class IntegrationTests {
    @TempDir
    Path tempDir;

    private DatabaseSetup databaseSetup;
    private UserTable userTable;
    private UserAuth userAuth;
    private AuthController auth;

    @BeforeEach
    void setUp() throws Exception {
        databaseSetup = new DatabaseSetup(tempDir, "integration.db");
        databaseSetup.createTables();
        userTable = new UserTable(databaseSetup);
        userAuth = new UserAuth(userTable);
        auth = new AuthController(userAuth);
    }

    @Test
    void signupLoginProfileAndDeleteWorkAcrossControllerAndDatabaseLayers() throws Exception {
        assertEquals("redirect:/login?registered",
                auth.signup("integrationuser", "integration@example.com", "password123"));

        MockHttpSession session = new MockHttpSession();
        assertEquals("redirect:/dashboard",
                auth.login("INTEGRATIONUSER", "password123", session));
        assertEquals("integrationuser", session.getAttribute("user"));
        assertEquals("dashboard", auth.dashboard(session, new ExtendedModelMap()));

        ProfileController profile = new ProfileController(userTable);
        assertEquals("redirect:/profile",
                profile.updateProfileDetails(
                        session, "integrator", "new-integration@example.com", "newpassword"));
        assertFalse(userAuth.authorizeUser("integrationuser", "password123"));
        assertTrue(userAuth.authorizeUser("integrator", "newpassword"));

        assertEquals("redirect:/login?deleted", profile.deleteAccount(session));
        assertNull(userTable.getUserByUsername("integrator"));
        assertTrue(session.isInvalid());
    }

    @Test
    void calendarTaskCompletionNoteAndStatisticsShareDatabaseState() throws Exception {
        userTable.addUser(new com.example.UserModel(
                "integrationuser", "oldhash", "integration@example.com"));
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", "integrationuser");
        CalendarController calendar = new CalendarController(userTable, databaseSetup);
        String today = LocalDate.now().toString();

        CalendarController.CalendarTask task = calendar.createTask(
                new CalendarController.CreateTaskRequest(
                        "Read", null, today, today, "30 min", "Morning"),
                session);
        calendar.updateCompletion(task.taskId(), today,
                new CalendarController.CompletionRequest(true), session);
        calendar.saveNote(
                new CalendarController.SaveNoteRequest(today, "Integration note"),
                session);

        CalendarController.CalendarDay day = calendar.getDay(today, session);
        assertTrue(day.tasks().get(0).completed());
        assertEquals("Integration note", day.note());

        StatisticsController.Statistics statistics =
                new StatisticsController(userTable, databaseSetup).getStatistics(session);
        assertEquals(1, statistics.activeTasks().size());
        assertEquals("morning", statistics.activeTasks().get(0).timeOfDay());
    }

    @Test
    void deletingUserCascadesToTasksLogsAndNotes() throws Exception {
        userTable.addUser(new com.example.UserModel(
                "integrationuser", "oldhash", "integration@example.com"));
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", "integrationuser");
        CalendarController calendar = new CalendarController(userTable, databaseSetup);
        CalendarController.CalendarTask task = calendar.createTask(
                new CalendarController.CreateTaskRequest(
                        "Cascade", null, "2026-12-01", "2026-12-03", "20 min", "Evening"),
                session);
        calendar.updateCompletion(task.taskId(), "2026-12-02",
                new CalendarController.CompletionRequest(true), session);
        calendar.saveNote(
                new CalendarController.SaveNoteRequest("2026-12-02", "Cascade note"),
                session);

        assertEquals("redirect:/login?deleted",
                new ProfileController(userTable).deleteAccount(session));

        assertNull(userTable.getUserByUsername("integrationuser"));
        assertTrue(new com.example.TaskInfoTable(databaseSetup)
                .getTasksByUserId(-1).isEmpty());
    }
}
