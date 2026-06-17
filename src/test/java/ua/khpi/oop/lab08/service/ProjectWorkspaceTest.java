package ua.khpi.oop.lab08.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import ua.khpi.oop.lab08.exception.InvalidProjectItemException;
import ua.khpi.oop.lab08.model.TaskCard;
import ua.khpi.oop.lab08.model.WorkStatus;

class ProjectWorkspaceTest {
    @Test
    void shouldAddAndFindItemById() throws Exception {
        ProjectWorkspace workspace = new ProjectWorkspace();
        workspace.addItem(new TaskCard("TASK-1", "Create tests",
                WorkStatus.TODO, "Olena", 4));

        assertEquals(1, workspace.size());
        assertTrue(workspace.findById("task-1").isPresent());
        assertEquals(1, workspace.findByStatus(WorkStatus.TODO).size());
    }

    @Test
    void shouldRejectDuplicateIds() throws Exception {
        ProjectWorkspace workspace = new ProjectWorkspace();
        workspace.addItem(new TaskCard("TASK-1", "Create tests",
                WorkStatus.TODO, "Olena", 4));

        assertThrows(InvalidProjectItemException.class, () ->
                workspace.addItem(new TaskCard("TASK-1", "Create docs",
                        WorkStatus.REVIEW, "Ihor", 2)));
    }
}
