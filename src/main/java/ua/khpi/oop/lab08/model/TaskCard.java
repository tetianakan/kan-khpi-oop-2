package ua.khpi.oop.lab08.model;

import java.util.Objects;

public final class TaskCard implements ProjectItem {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String title;
    private final WorkStatus status;
    private final String assignee;
    private final int estimateHours;

    public TaskCard(String id, String title, WorkStatus status, String assignee, int estimateHours) {
        this.id = TextField.require(id, "id");
        this.title = TextField.require(title, "title");
        this.status = TextField.requireStatus(status);
        this.assignee = TextField.require(assignee, "assignee");
        this.estimateHours = TextField.requirePositive(estimateHours, "estimateHours");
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

    public String getAssignee() {
        return assignee;
    }

    public int getEstimateHours() {
        return estimateHours;
    }

    @Override
    public String toTextLine() {
        return String.join(";",
                "TASK",
                id,
                title,
                status.name(),
                assignee,
                Integer.toString(estimateHours));
    }

    public static TaskCard fromTextParts(String[] parts) {
        if (parts.length != 6) {
            throw new IllegalArgumentException("TASK line must contain 6 fields");
        }
        return new TaskCard(
                parts[1],
                parts[2],
                WorkStatus.valueOf(parts[3]),
                parts[4],
                Integer.parseInt(parts[5]));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskCard taskCard)) {
            return false;
        }
        return estimateHours == taskCard.estimateHours
                && id.equals(taskCard.id)
                && title.equals(taskCard.title)
                && status == taskCard.status
                && assignee.equals(taskCard.assignee);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, status, assignee, estimateHours);
    }

    @Override
    public String toString() {
        return "TaskCard[id=" + id + ", title=" + title + ", status=" + status
                + ", assignee=" + assignee + ", estimateHours=" + estimateHours + "]";
    }
}
