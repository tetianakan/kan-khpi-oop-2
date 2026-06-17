package ua.khpi.oop.lab07.demo;

import ua.khpi.oop.lab07.contracts.Assignable;
import ua.khpi.oop.lab07.contracts.Commentable;
import ua.khpi.oop.lab07.model.BugReport;
import ua.khpi.oop.lab07.model.ReviewNote;
import ua.khpi.oop.lab07.model.TaskCard;

public class Main {
    public static void main(String[] args) {
        TaskCard task = new TaskCard("TASK-101", "Prepare release notes", "high");
        BugReport bug = new BugReport("BUG-17", "critical", true);
        ReviewNote reviewNote = new ReviewNote("NOTE-9", "src/App.java", 42);

        Assignable[] assignables = {task, bug};
        for (Assignable item : assignables) {
            System.out.println(item.assignTo("Olena"));
            System.out.println("Current assignee: " + item.currentAssignee());
        }

        Commentable[] commentables = {task, bug, reviewNote};
        for (Commentable item : commentables) {
            System.out.println(item.addComment("Andrii", "Please check before merge"));
            System.out.println("Comments: " + item.commentCount());
        }

        Assignable assignableView = task;
        Commentable commentableView = task;
        System.out.println(assignableView.assignTo("Maria"));
        System.out.println(commentableView.addComment("Maria", "I will take this task"));
    }
}
