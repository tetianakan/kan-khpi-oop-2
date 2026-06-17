package ua.khpi.oop.lab08.demo;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import ua.khpi.oop.lab08.exception.InvalidProjectItemException;
import ua.khpi.oop.lab08.model.BugReport;
import ua.khpi.oop.lab08.model.ReviewNote;
import ua.khpi.oop.lab08.model.TaskCard;
import ua.khpi.oop.lab08.model.WorkStatus;
import ua.khpi.oop.lab08.persistence.ProjectWorkspaceFileManager;
import ua.khpi.oop.lab08.service.ProjectWorkspace;

public class Main {
    public static void main(String[] args) {
        ProjectWorkspace workspace = new ProjectWorkspace();
        ProjectWorkspaceFileManager fileManager = new ProjectWorkspaceFileManager();
        Path textPath = Path.of("build", "lab08", "workspace.txt");
        Path binaryPath = Path.of("build", "lab08", "workspace.bin");
        Path brokenPath = Path.of("build", "lab08", "broken-workspace.txt");

        try {
            workspace.addItem(new TaskCard("TASK-1", "Create persistence layer",
                    WorkStatus.IN_PROGRESS, "Olena", 6));
            workspace.addItem(new BugReport("BUG-7", "Login form loses entered email",
                    WorkStatus.BLOCKED, "critical", true, "Ihor"));
            workspace.addItem(new ReviewNote("REV-3", "src/main/java/App.java",
                    42, WorkStatus.REVIEW, "Marta", "Extract validation method"));

            fileManager.saveAsText(workspace, textPath);
            ProjectWorkspace restoredFromText = fileManager.loadFromText(textPath);
            fileManager.serialize(restoredFromText, binaryPath);
            ProjectWorkspace restoredFromBinary = fileManager.deserialize(binaryPath);

            System.out.println("Project workspace after binary restore:");
            restoredFromBinary.getItems().forEach(System.out::println);
            System.out.println("Found TASK-1: " + restoredFromBinary.findById("TASK-1").isPresent());

            Files.writeString(brokenPath,
                    "TASK;TASK-1;Broken task;UNKNOWN;Olena;3",
                    StandardCharsets.UTF_8);
            fileManager.loadFromText(brokenPath);
        } catch (InvalidProjectItemException exception) {
            System.err.println("Project data error: " + exception.getMessage());
        } catch (Exception exception) {
            System.err.println("Unexpected file error: " + exception.getMessage());
        }
    }
}
