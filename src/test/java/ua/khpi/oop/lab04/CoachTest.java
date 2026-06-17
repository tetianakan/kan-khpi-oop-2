package ua.khpi.oop.lab04;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

public class CoachTest {
    @DataProvider(name = "coaches")
    public Object[][] coaches() {
        return new Object[][]{
                {"coach-01", "Olena Shevchenko", "volleyball"},
                {"coach-02", "Petro Bondarenko", "basketball"}
        };
    }

    @Test(groups = {"smoke", "data"}, dataProvider = "coaches")
    public void constructorCreatesCoach(String id, String name, String specialization) {
        Coach coach = new Coach(id, name, specialization);

        assertEquals(coach.getCoachId(), id);
        assertEquals(coach.getFullName(), name);
        assertTrue(coach.teachesSport(specialization.toUpperCase()));
    }

    @Test(groups = "negative", expectedExceptions = IllegalArgumentException.class)
    public void constructorRejectsBlankId() {
        new Coach(" ", "Olena Shevchenko", "volleyball");
    }

    @Test(groups = "domain")
    public void equalsUsesCoachId() {
        Coach first = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        Coach second = new Coach("coach-01", "Another Name", "basketball");
        Coach third = new Coach("coach-02", "Olena Shevchenko", "volleyball");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
    }
}
