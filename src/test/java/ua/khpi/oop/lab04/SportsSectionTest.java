package ua.khpi.oop.lab04;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

public class SportsSectionTest {
    private Coach coach;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
    }

    @Test(groups = {"smoke", "domain"})
    public void constructorCreatesSection() {
        SportsSection section = new SportsSection("section-01", "University Volleyball", "volleyball", 18, coach);

        assertEquals(section.getSectionId(), "section-01");
        assertEquals(section.getName(), "University Volleyball");
        assertEquals(section.getMainCoach(), coach);
        assertTrue(section.hasFreePlaces(17));
        assertFalse(section.hasFreePlaces(18));
    }

    @Test(groups = "negative", expectedExceptions = IllegalArgumentException.class)
    public void constructorRejectsInvalidCapacity() {
        new SportsSection("section-01", "University Volleyball", "volleyball", 0, coach);
    }

    @Test(groups = "domain")
    public void equalsUsesSectionId() {
        SportsSection first = new SportsSection("section-01", "University Volleyball", "volleyball", 18, coach);
        SportsSection second = new SportsSection("section-01", "Other Name", "basketball", 12, coach);
        SportsSection third = new SportsSection("section-02", "University Volleyball", "volleyball", 18, coach);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
    }
}
