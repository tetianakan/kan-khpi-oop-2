package ua.khpi.oop.lab03;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CoachTest {
    @Test
    @DisplayName("Coach is created with valid arguments")
    void constructorCreatesCoach() {
        Coach coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");

        assertEquals("coach-01", coach.getCoachId());
        assertEquals("Olena Shevchenko", coach.getFullName());
        assertTrue(coach.teachesSport("VOLLEYBALL"));
    }

    @Test
    @DisplayName("Coach rejects blank id")
    void constructorRejectsBlankId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Coach(" ", "Olena Shevchenko", "volleyball"));
    }

    @Test
    @DisplayName("Coaches with the same id are equal")
    void equalsUsesCoachId() {
        Coach first = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        Coach second = new Coach("coach-01", "Another Name", "basketball");
        Coach third = new Coach("coach-02", "Olena Shevchenko", "volleyball");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
    }
}
