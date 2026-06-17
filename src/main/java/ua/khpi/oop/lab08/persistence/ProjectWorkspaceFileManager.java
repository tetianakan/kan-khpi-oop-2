package ua.khpi.oop.lab08.persistence;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import ua.khpi.oop.lab08.exception.InvalidProjectItemException;
import ua.khpi.oop.lab08.model.BugReport;
import ua.khpi.oop.lab08.model.ProjectItem;
import ua.khpi.oop.lab08.model.ReviewNote;
import ua.khpi.oop.lab08.model.TaskCard;
import ua.khpi.oop.lab08.service.ProjectWorkspace;

public class ProjectWorkspaceFileManager {
    public void saveAsText(ProjectWorkspace workspace, Path path) throws IOException {
        ensureParentDirectory(path);
        List<String> lines = workspace.getItems().stream()
                .map(ProjectItem::toTextLine)
                .toList();
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public ProjectWorkspace loadFromText(Path path) throws IOException, InvalidProjectItemException {
        ProjectWorkspace workspace = new ProjectWorkspace();
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        int lineNumber = 1;
        for (String line : lines) {
            if (!line.isBlank()) {
                workspace.addItem(parseLine(line, lineNumber));
            }
            lineNumber++;
        }
        return workspace;
    }

    public void serialize(ProjectWorkspace workspace, Path path) throws IOException {
        ensureParentDirectory(path);
        try (ObjectOutputStream outputStream = new ObjectOutputStream(Files.newOutputStream(path))) {
            outputStream.writeObject(workspace);
        }
    }

    public ProjectWorkspace deserialize(Path path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream inputStream = new ObjectInputStream(Files.newInputStream(path))) {
            return (ProjectWorkspace) inputStream.readObject();
        }
    }

    private ProjectItem parseLine(String line, int lineNumber) throws InvalidProjectItemException {
        String[] parts = line.split(";", -1);
        if (parts.length == 0 || parts[0].isBlank()) {
            throw new InvalidProjectItemException("Missing item type at line " + lineNumber);
        }
        try {
            return switch (parts[0]) {
                case "TASK" -> TaskCard.fromTextParts(parts);
                case "BUG" -> BugReport.fromTextParts(parts);
                case "REVIEW" -> ReviewNote.fromTextParts(parts);
                default -> throw new IllegalArgumentException("Unknown item type: " + parts[0]);
            };
        } catch (RuntimeException exception) {
            throw new InvalidProjectItemException("Invalid project item at line " + lineNumber, exception);
        }
    }

    private void ensureParentDirectory(Path path) throws IOException {
        Path parent = path.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
    }
}
