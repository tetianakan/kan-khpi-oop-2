package ua.khpi.oop.lab07.contracts;

import org.junit.jupiter.api.Test;
import ua.khpi.oop.lab07.model.BugReport;
import ua.khpi.oop.lab07.model.TaskCard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AssignableContractTest {
    @Test
    void shouldAssignDifferentObjectsThroughInterface() {
        Assignable[] assignables = {
                new TaskCard("TASK-101", "Prepare release notes", "high"),
                new BugReport("BUG-17", "critical", true)
        };

        for (Assignable assignable : assignables) {
            String message = assignable.assignTo("Olena");
            assertTrue(message.contains("Olena"));
            assertEquals("Olena", assignable.currentAssignee());
        }
    }
}
