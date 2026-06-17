package ua.khpi.oop.lab03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TrainingSessionTest {
    private Coach coach;
    private SportsSection section;

    @BeforeEach
    void setUp() {
        coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        section = new SportsSection("section-01", "University Volleyball", "volleyball", 18, coach);
    }

    @Test
    @DisplayName("Training session stores date, section and coach")
    void constructorCreatesTrainingSession() {
        LocalDate date = LocalDate.of(2026, 2, 21);
        TrainingSession session = new TrainingSession("training-01", date, section, coach);

        assertEquals(date, session.getDate());
        assertTrue(session.isScheduledFor(date));
        assertTrue(session.isLedBy(coach));
    }

    @Test
    @DisplayName("Training session rejects null section")
    void constructorRejectsNullSection() {
        assertThrows(NullPointerException.class,
                () -> new TrainingSession("training-01", LocalDate.now(), null, coach));
    }
}
