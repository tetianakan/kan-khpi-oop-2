package ua.khpi.oop.lab08.model;

import java.util.Objects;

public final class BugReport implements ProjectItem {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String title;
    private final WorkStatus status;
    private final String severity;
    private final boolean reproducible;
    private final String assignee;

    public BugReport(String id, String title, WorkStatus status, String severity,
                     boolean reproducible, String assignee) {
        this.id = TextField.require(id, "id");
        this.title = TextField.require(title, "title");
        this.status = TextField.requireStatus(status);
        this.severity = TextField.require(severity, "severity");
        this.reproducible = reproducible;
        this.assignee = TextField.require(assignee, "assignee");
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public WorkStatus getStatus() {
        return status;
    }

    public String getSeverity() {
        return severity;
    }

    public boolean isReproducible() {
        return reproducible;
    }

    public String getAssignee() {
        return assignee;
    }

    @Override
    public String toTextLine() {
        return String.join(";",
                "BUG",
                id,
                title,
                status.name(),
                severity,
                Boolean.toString(reproducible),
                assignee);
    }

    public static BugReport fromTextParts(String[] parts) {
        if (parts.length != 7) {
            throw new IllegalArgumentException("BUG line must contain 7 fields");
        }
        if (!parts[5].equalsIgnoreCase("true") && !parts[5].equalsIgnoreCase("false")) {
            throw new IllegalArgumentException("reproducible must be true or false");
        }
        return new BugReport(
                parts[1],
                parts[2],
                WorkStatus.valueOf(parts[3]),
                parts[4],
                Boolean.parseBoolean(parts[5]),
                parts[6]);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BugReport bugReport)) {
            return false;
        }
        return reproducible == bugReport.reproducible
                && id.equals(bugReport.id)
                && title.equals(bugReport.title)
                && status == bugReport.status
                && severity.equals(bugReport.severity)
                && assignee.equals(bugReport.assignee);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, status, severity, reproducible, assignee);
    }

    @Override
    public String toString() {
        return "BugReport[id=" + id + ", title=" + title + ", status=" + status
                + ", severity=" + severity + ", reproducible=" + reproducible
                + ", assignee=" + assignee + "]";
    }
}
