package com.example.Tests.TestFiles;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.web.server.ResponseStatusException;

import com.example.CalendarController;
import com.example.DatabaseSetup;
import com.example.ProfileController;
import com.example.UserAuth;
import com.example.UserTable;

class EquivalenceClassTests {
    @TempDir
    Path tempDir;

    private DatabaseSetup databaseSetup;
    private UserTable userTable;
    private UserAuth userAuth;
    private CalendarController calendar;
    private ProfileController profile;

    @BeforeEach
    void setUp() throws Exception {
        databaseSetup = new DatabaseSetup(tempDir, "equivalence.db");
        databaseSetup.createTables();
        userTable = new UserTable(databaseSetup);
        userAuth = new UserAuth(userTable);
        calendar = new CalendarController(userTable, databaseSetup);
        profile = new ProfileController(userTable);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"", "   ", "short"})
    void signUpRejectsNullEmptyOrShortUsernames(String username) {
        assertFalse(userAuth.signUp(username, "valid@example.com", "password"));
    }

    @Test
    void signUpUsernameBoundaryAcceptsExactlyEightCharacters() {
        assertTrue(userAuth.signUp("eightxxx", "boundary@example.com", "password"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"plainaddress", "missing@domain", "@domain.com", "a b@domain.com"})
    void signUpRejectsInvalidEmailClasses(String email) {
        assertFalse(userAuth.signUp("validname", email, "password"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "1234567"})
    void signUpRejectsNullEmptyOrShortPasswords(String password) {
        assertFalse(userAuth.signUp("validname", "valid@example.com", password));
    }

    @Test
    void profileUsernameBoundaryAndPasswordBoundaryAreValidated() throws Exception {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", "validname");
        userTable.addUser(new com.example.UserModel("validname", "oldhash", "valid@example.com"));

        assertTrue(profile.updateProfileDetails(
                session, "sevenxx", "valid@example.com", "").startsWith("redirect:/editDetails"));
        assertTrue(profile.updateProfileDetails(
                session, "validname", "valid@example.com", "1234567").startsWith("redirect:/editDetails"));
        assertEquals("redirect:/profile",
                profile.updateProfileDetails(session, "validname", "valid@example.com", "12345678"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0 min", "-1 min", "abc min", "30 sec", "30"})
    void calendarRejectsInvalidDurationEquivalenceClasses(String duration) {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", "nobody");

        assertThrows(ResponseStatusException.class, () -> calendar.createTask(
                new CalendarController.CreateTaskRequest(
                        "Read", null, "2026-02-01", "2026-02-02", duration, "Morning"),
                session));
    }

    @Test
    void calendarRejectsEndBeforeStartAndInvalidDateClasses() {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", "nobody");

        assertThrows(ResponseStatusException.class, () -> calendar.createTask(
                new CalendarController.CreateTaskRequest(
                        "Read", null, "2026-02-03", "2026-02-02", "30 min", "Morning"),
                session));
        assertThrows(ResponseStatusException.class, () -> calendar.getDay("2026-02-30", session));
    }
}
