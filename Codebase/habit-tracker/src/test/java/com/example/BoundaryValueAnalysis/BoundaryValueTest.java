package com.example.BoundaryValueAnalysis;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.sql.PreparedStatement;
import java.util.List;

import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.Connection;

import org.junit.jupiter.api.io.TempDir;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.web.server.ResponseStatusException;

import com.example.CalendarController;
import com.example.DatabaseSetup;
import com.example.TaskInfoTable;
import com.example.TaskLogModel;
import com.example.TaskModel;
import com.example.UserModel;
import com.example.UserTable;

public class BoundaryValueTest {

    private static final String USERNAME = "testuser";

    @TempDir
    Path tempDir;

    private TaskInfoTable taskInfoTable;
    private CalendarController controller;
    private MockHttpSession session;
    private int userId;

    @BeforeEach
    void setUp() throws Exception {
        DatabaseSetup db = new DatabaseSetup(tempDir, "test.db");
        db.createTables();

        try (Connection conn = db.openConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO userTable (username, passwordHash, email) VALUES (?, ?, ?)")) {
            ps.setString(1, USERNAME);
            ps.setString(2, "hash");
            ps.setString(3, "test@example.com");
            ps.executeUpdate();
        }

        UserTable userTable = new UserTable(db);   
        userId = userTable.getUserId(USERNAME);
        taskInfoTable = new TaskInfoTable(db);
        controller = new CalendarController(userTable, db);

        session = new MockHttpSession();
        session.setAttribute("user", USERNAME);
    }

    /**
     * Creates a task through the controller and returns it as saved in the database.
     * Throws ResponseStatusException if the controller rejects the input.
     */
    private TaskModel make(String name, String start, String end) throws Exception {
        controller.createTask(
                new CalendarController.CreateTaskRequest(name, null, start, end, null, null), session);
        return taskInfoTable.getSingleTask(userId, name.trim());
    }


    
@Test
void TestID1() throws Exception{
    assertEquals("a", make("a", "2026-11-01", "2026-11-01").getTaskName());
}

@Test 
void TestID2() throws Exception {
    assertEquals("ab", make("ab", "2026-11-01", "2026-11-01").getTaskName());
}

@Test
void TestID3(){
    assertThrows(ResponseStatusException.class, () -> make("", "2026-11-01", "2026-11-01"));
}

@Test 
void TestID4()throws Exception{
    String name = "a".repeat(30);
    assertEquals(name, make(name, "2026-11-01", "2026-11-01").getTaskName());
}

@Test 
void TestID5() throws Exception{
    String name = "a".repeat(60);
    assertEquals(name, make(name, "2026-11-01", "2026-11-01").getTaskName());
}

@Test 
void TestID6() throws Exception{
    String name = "a".repeat(59);
    assertEquals(name, make(name, "2026-11-01", "2026-11-01").getTaskName());
}

@Test
void TestID7(){
    assertThrows(ResponseStatusException.class, () -> make("a".repeat(61), "2026-11-01", "2026-11-01"));
}

//Dates Tests

@Test
void TestID8() throws Exception{
    assertEquals("09-01-2026", make("a".repeat(30), "2026-09-01", "2026-11-01").getStartDate());
}

@Test 
void TestID9()throws Exception{
    assertEquals("09-02-2026", make("a".repeat(30), "2026-09-02", "2026-11-01").getStartDate());
}

@Test 
void TestID10() throws Exception{ //calendar accepts all types of dates and this start date and end date is a valid parameters for the browser 
    assertThrows(ResponseStatusException.class, () -> make("a".repeat(30), "2026-08-31", "2026-11-01"));
    assertTrue(taskInfoTable.getTasksByUserId(userId).isEmpty(), "Nothing should be saved");
    }

@Test
void TestID11() throws Exception{
    assertEquals("11-01-2026", make("a".repeat(30), "2026-11-01", "2026-11-01").getStartDate());
}

@Test
void testID12() throws Exception{
    ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> make("a".repeat(30), "2026-12-01", "2026-11-01"));
    assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
    assertTrue(taskInfoTable.getTasksByUserId(userId).isEmpty(), "Nothing should be saved");

}

@Test 
void TestID13() throws Exception{
    ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> make("a".repeat(30), "2026-11-31", "2026-11-01"));
    assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
    assertTrue(taskInfoTable.getTasksByUserId(userId).isEmpty(), "Nothing should be saved");
}

@Test 
void TestID14() throws Exception{
    ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> make("a".repeat(30), "2026-12-02", "2026-11-01"));
    assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
    assertTrue(taskInfoTable.getTasksByUserId(userId).isEmpty(), "Nothing should be saved");
}

@Test 
void TestID15() throws Exception{
    ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> make("a".repeat(30), "2026-11-01", "2026-09-01"));
    assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
    assertTrue(taskInfoTable.getTasksByUserId(userId).isEmpty(), "Nothing should be saved");
}

@Test 
void TestID16() throws Exception{
    ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> make("a".repeat(30), "2026-11-01", "2026-09-02"));
    assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
    assertTrue(taskInfoTable.getTasksByUserId(userId).isEmpty(), "Nothing should be saved");
}

@Test 
void TestID17() throws Exception{
    ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> make("a".repeat(30), "2026-11-01", "2026-08-31"));
    assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
    assertTrue(taskInfoTable.getTasksByUserId(userId).isEmpty(), "Nothing should be saved");
}

@Test 
void TestID18() throws Exception{
    assertEquals("11-01-2026", make("a".repeat(30), "2026-11-01", "2026-11-01").getEndDate());
}

@Test 
void TestID19() throws Exception{
    assertEquals("12-01-2026", make("a".repeat(30), "2026-11-01", "2026-12-01").getEndDate());
}

@Test 
void TestID20() throws Exception{
    assertEquals("11-30-2026", make("a".repeat(30), "2026-11-01", "2026-11-30").getEndDate());
}

@Test 
void TestID21() throws Exception{ //this is where the case where the calendar accepts any input of date beyond what was in the example
    ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> make("a".repeat(30), "2026-11-01", "2026-12-02"));
    assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
    assertTrue(taskInfoTable.getTasksByUserId(userId).isEmpty(), "Nothing should be saved");
}

}






