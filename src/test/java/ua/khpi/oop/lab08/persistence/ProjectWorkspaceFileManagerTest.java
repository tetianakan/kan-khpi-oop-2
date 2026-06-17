package ua.khpi.oop.lab08.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.khpi.oop.lab08.exception.InvalidProjectItemException;
import ua.khpi.oop.lab08.model.BugReport;
import ua.khpi.oop.lab08.model.ReviewNote;
import ua.khpi.oop.lab08.model.TaskCard;
import ua.khpi.oop.lab08.model.WorkStatus;
import ua.khpi.oop.lab08.service.ProjectWorkspace;

class ProjectWorkspaceFileManagerTest {
    @TempDir
    Path tempDir;

    @Test
    void shouldSaveAndLoadTextFormat() throws Exception {
        ProjectWorkspace workspace = sampleWorkspace();
        ProjectWorkspaceFileManager fileManager = new ProjectWorkspaceFileManager();
        Path file = tempDir.resolve("workspace.txt");

        fileManager.saveAsText(workspace, file);
        ProjectWorkspace loaded = fileManager.loadFromText(file);

        assertEquals(3, loaded.size());
        assertTrue(loaded.findById("BUG-7").isPresent());
        assertEquals(1, loaded.findByStatus(WorkStatus.REVIEW).size());
    }

    @Test
    void shouldSerializeAndDeserializeWorkspace() throws Exception {
        ProjectWorkspace workspace = sampleWorkspace();
        ProjectWorkspaceFileManager fileManager = new ProjectWorkspaceFileManager();
        Path file = tempDir.resolve("workspace.bin");

        fileManager.serialize(workspace, file);
        ProjectWorkspace restored = fileManager.deserialize(file);

        assertEquals(3, restored.size());
        assertTrue(restored.findById("REV-3").isPresent());
    }

    @Test
    void shouldThrowDomainExceptionForBrokenTextLine() throws Exception {
        ProjectWorkspaceFileManager fileManager = new ProjectWorkspaceFileManager();
        Path file = tempDir.resolve("broken.txt");
        Files.writeString(file, "TASK;TASK-1;Broken;UNKNOWN;Olena;2", StandardCharsets.UTF_8);

        assertThrows(InvalidProjectItemException.class, () -> fileManager.loadFromText(file));
    }

    private ProjectWorkspace sampleWorkspace() throws Exception {
        ProjectWorkspace workspace = new ProjectWorkspace();
        workspace.addItem(new TaskCard("TASK-1", "Create persistence layer",
                WorkStatus.IN_PROGRESS, "Olena", 6));
        workspace.addItem(new BugReport("BUG-7", "Login form loses email",
                WorkStatus.BLOCKED, "critical", true, "Ihor"));
        workspace.addItem(new ReviewNote("REV-3", "src/main/java/App.java",
                42, WorkStatus.REVIEW, "Marta", "Extract validation method"));
        return workspace;
    }
}
