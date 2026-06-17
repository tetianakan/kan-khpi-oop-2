package ua.khpi.oop.lab07.contracts;

import org.junit.jupiter.api.Test;
import ua.khpi.oop.lab07.model.BugReport;
import ua.khpi.oop.lab07.model.ReviewNote;
import ua.khpi.oop.lab07.model.TaskCard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class CommentableContractTest {
    @Test
    void shouldCommentDifferentObjectsThroughInterface() {
        Commentable[] commentables = {
                new TaskCard("TASK-101", "Prepare release notes", "high"),
                new BugReport("BUG-17", "critical", true),
                new ReviewNote("NOTE-9", "src/App.java", 42)
        };

        for (Commentable commentable : commentables) {
            String result = commentable.addComment("Andrii", "Please check before merge");
            assertFalse(result.isBlank());
            assertEquals(1, commentable.commentCount());
        }
    }
}
