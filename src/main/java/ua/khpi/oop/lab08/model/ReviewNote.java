package ua.khpi.oop.lab08.model;

import java.util.Objects;

public final class ReviewNote implements ProjectItem {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String filePath;
    private final int lineNumber;
    private final WorkStatus status;
    private final String author;
    private final String message;

    public ReviewNote(String id, String filePath, int lineNumber, WorkStatus status,
                      String author, String message) {
        this.id = TextField.require(id, "id");
        this.filePath = TextField.require(filePath, "filePath");
        this.lineNumber = TextField.requirePositive(lineNumber, "lineNumber");
        this.status = TextField.requireStatus(status);
        this.author = TextField.require(author, "author");
        this.message = TextField.require(message, "message");
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return filePath + ":" + lineNumber;
    }

    @Override
    public WorkStatus getStatus() {
        return status;
    }

    public String getFilePath() {
        return filePath;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public String getAuthor() {
        return author;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toTextLine() {
        return String.join(";",
                "REVIEW",
                id,
                filePath,
                Integer.toString(lineNumber),
                status.name(),
                author,
                message);
    }

    public static ReviewNote fromTextParts(String[] parts) {
        if (parts.length != 7) {
            throw new IllegalArgumentException("REVIEW line must contain 7 fields");
        }
        return new ReviewNote(
                parts[1],
                parts[2],
                Integer.parseInt(parts[3]),
                WorkStatus.valueOf(parts[4]),
                parts[5],
                parts[6]);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewNote reviewNote)) {
            return false;
        }
        return lineNumber == reviewNote.lineNumber
                && id.equals(reviewNote.id)
                && filePath.equals(reviewNote.filePath)
                && status == reviewNote.status
                && author.equals(reviewNote.author)
                && message.equals(reviewNote.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, filePath, lineNumber, status, author, message);
    }

    @Override
    public String toString() {
        return "ReviewNote[id=" + id + ", location=" + getTitle() + ", status=" + status
                + ", author=" + author + "]";
    }
}
