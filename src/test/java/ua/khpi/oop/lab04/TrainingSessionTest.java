package ua.khpi.oop.lab04;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDate;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class TrainingSessionTest {
    private Coach coach;
    private SportsSection section;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        section = new SportsSection("section-01", "University Volleyball", "volleyball", 18, coach);
    }

    @Test(groups = "domain")
    public void constructorCreatesTrainingSession() {
        LocalDate date = LocalDate.of(2026, 2, 21);
        TrainingSession session = new TrainingSession("training-01", date, section, coach);

        assertEquals(session.getDate(), date);
        assertTrue(session.isScheduledFor(date));
        assertTrue(session.isLedBy(coach));
    }

    @Test(groups = "negative", expectedExceptions = NullPointerException.class)
    public void constructorRejectsNullSection() {
        new TrainingSession("training-01", LocalDate.now(), null, coach);
    }
}
