package ua.khpi.oop.lab03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SportsSectionTest {
    private Coach coach;

    @BeforeEach
    void setUp() {
        coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
    }

    @Test
    @DisplayName("Section is created with valid arguments")
    void constructorCreatesSection() {
        SportsSection section = new SportsSection("section-01", "University Volleyball", "volleyball", 18, coach);

        assertEquals("section-01", section.getSectionId());
        assertEquals("University Volleyball", section.getName());
        assertEquals(coach, section.getMainCoach());
        assertTrue(section.hasFreePlaces(17));
        assertFalse(section.hasFreePlaces(18));
    }

    @Test
    @DisplayName("Section rejects invalid capacity")
    void constructorRejectsInvalidCapacity() {
        assertThrows(IllegalArgumentException.class,
                () -> new SportsSection("section-01", "University Volleyball", "volleyball", 0, coach));
    }

    @Test
    @DisplayName("Sections with the same id are equal")
    void equalsUsesSectionId() {
        SportsSection first = new SportsSection("section-01", "University Volleyball", "volleyball", 18, coach);
        SportsSection second = new SportsSection("section-01", "Other Name", "basketball", 12, coach);
        SportsSection third = new SportsSection("section-02", "University Volleyball", "volleyball", 18, coach);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
    }
}
