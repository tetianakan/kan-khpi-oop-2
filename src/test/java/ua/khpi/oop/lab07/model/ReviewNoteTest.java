package ua.khpi.oop.lab07.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReviewNoteTest {
    @Test
    void reviewNoteIsCommentableOnly() {
        ReviewNote note = new ReviewNote("NOTE-9", "src/App.java", 42);

        assertEquals("src/App.java:42", note.location());
        assertEquals("Comment added to review note NOTE-9", note.addComment("Iryna", "Rename variable"));
        assertEquals(1, note.commentCount());
    }

    @Test
    void reviewNoteRejectsInvalidLineNumber() {
        assertThrows(IllegalArgumentException.class, () -> new ReviewNote("NOTE-9", "src/App.java", 0));
    }
}
