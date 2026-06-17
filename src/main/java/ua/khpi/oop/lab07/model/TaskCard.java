package ua.khpi.oop.lab07.model;

import ua.khpi.oop.lab07.contracts.Assignable;
import ua.khpi.oop.lab07.contracts.Commentable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaskCard implements Assignable, Commentable {
    private final String taskId;
    private final String title;
    private final String priority;
    private String assignee;
    private final List<String> comments;

    public TaskCard(String taskId, String title, String priority) {
        this.taskId = requireText(taskId, "taskId");
        this.title = requireText(title, "title");
        this.priority = requireText(priority, "priority");
        this.assignee = "unassigned";
        this.comments = new ArrayList<>();
    }

    public String getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public List<String> getComments() {
        return Collections.unmodifiableList(comments);
    }

    @Override
    public String assignTo(String memberName) {
        assignee = requireText(memberName, "memberName");
        return "Task " + taskId + " assigned to " + assignee;
    }

    @Override
    public String currentAssignee() {
        return assignee;
    }

    @Override
    public String addComment(String author, String message) {
        String comment = requireText(author, "author") + ": " + requireText(message, "message");
        comments.add(comment);
        return "Comment added to task " + taskId;
    }

    @Override
    public int commentCount() {
        return comments.size();
    }

    public String summary() {
        return "TaskCard[id=" + taskId + ", title=" + title + ", priority=" + priority + ", assignee=" + assignee + "]";
    }

    private String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be empty");
        }
        return value;
    }
}
