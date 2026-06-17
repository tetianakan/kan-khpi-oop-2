package ua.khpi.oop.lab07.model;

import org.junit.jupiter.api.Test;
import ua.khpi.oop.lab07.contracts.Assignable;
import ua.khpi.oop.lab07.contracts.Commentable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskCardTest {
    @Test
    void taskCanBeUsedThroughTwoInterfaceViews() {
        TaskCard task = new TaskCard("TASK-101", "Prepare release notes", "high");

        Assignable assignable = task;
        Commentable commentable = task;

        assertEquals("Task TASK-101 assigned to Maria", assignable.assignTo("Maria"));
        assertEquals("Maria", assignable.currentAssignee());
        assertEquals("Comment added to task TASK-101", commentable.addComment("Maria", "I will do it"));
        assertEquals(1, commentable.commentCount());
        assertTrue(task.summary().contains("Maria"));
    }

    @Test
    void taskRejectsBlankTitle() {
        assertThrows(IllegalArgumentException.class, () -> new TaskCard("TASK-101", " ", "high"));
    }
}
