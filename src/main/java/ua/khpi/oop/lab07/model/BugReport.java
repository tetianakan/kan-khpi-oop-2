package ua.khpi.oop.lab07.model;

import ua.khpi.oop.lab07.contracts.Assignable;
import ua.khpi.oop.lab07.contracts.Commentable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BugReport implements Assignable, Commentable {
    private final String bugId;
    private final String severity;
    private final boolean reproducible;
    private String assignee;
    private final List<String> comments;

    public BugReport(String bugId, String severity, boolean reproducible) {
        this.bugId = requireText(bugId, "bugId");
        this.severity = requireText(severity, "severity");
        this.reproducible = reproducible;
        this.assignee = "triage";
        this.comments = new ArrayList<>();
    }

    public String getBugId() {
        return bugId;
    }

    public String getSeverity() {
        return severity;
    }

    public boolean isReproducible() {
        return reproducible;
    }

    public List<String> getComments() {
        return Collections.unmodifiableList(comments);
    }

    @Override
    public String assignTo(String memberName) {
        assignee = requireText(memberName, "memberName");
        return "Bug " + bugId + " assigned to " + assignee;
    }

    @Override
    public String currentAssignee() {
        return assignee;
    }

    @Override
    public String addComment(String author, String message) {
        String comment = requireText(author, "author") + ": " + requireText(message, "message");
        comments.add(comment);
        return "Comment added to bug " + bugId;
    }

    @Override
    public int commentCount() {
        return comments.size();
    }

    public String triageLabel() {
        return reproducible ? severity + " reproducible bug" : severity + " needs confirmation";
    }

    private String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be empty");
        }
        return value;
    }
}
