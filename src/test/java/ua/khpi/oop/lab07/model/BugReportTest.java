package ua.khpi.oop.lab07.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BugReportTest {
    @Test
    void bugReportKeepsBugSpecificState() {
        BugReport bug = new BugReport("BUG-17", "critical", true);

        assertEquals("triage", bug.currentAssignee());
        assertTrue(bug.triageLabel().contains("reproducible"));
        assertEquals("Bug BUG-17 assigned to Olena", bug.assignTo("Olena"));
        assertEquals("Olena", bug.currentAssignee());
    }
}
