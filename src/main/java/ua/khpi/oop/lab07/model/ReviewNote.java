package ua.khpi.oop.lab07.model;

import ua.khpi.oop.lab07.contracts.Commentable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReviewNote implements Commentable {
    private final String noteId;
    private final String filePath;
    private final int lineNumber;
    private final List<String> comments;

    public ReviewNote(String noteId, String filePath, int lineNumber) {
        this.noteId = requireText(noteId, "noteId");
        this.filePath = requireText(filePath, "filePath");
        if (lineNumber < 1) {
            throw new IllegalArgumentException("lineNumber must be positive");
        }
        this.lineNumber = lineNumber;
        this.comments = new ArrayList<>();
    }

    public String getNoteId() {
        return noteId;
    }

    public String getFilePath() {
        return filePath;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public List<String> getComments() {
        return Collections.unmodifiableList(comments);
    }

    @Override
    public String addComment(String author, String message) {
        String comment = requireText(author, "author") + ": " + requireText(message, "message");
        comments.add(comment);
        return "Comment added to review note " + noteId;
    }

    @Override
    public int commentCount() {
        return comments.size();
    }

    public String location() {
        return filePath + ":" + lineNumber;
    }

    private String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be empty");
        }
        return value;
    }
}
