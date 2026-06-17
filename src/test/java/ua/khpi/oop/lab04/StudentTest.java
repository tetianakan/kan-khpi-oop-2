package ua.khpi.oop.lab04;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

public class StudentTest {
    @DataProvider(name = "validStudents")
    public Object[][] validStudents() {
        return new Object[][]{
                {"student-01", "Ivan Petrenko", "KI-224"},
                {"student-02", "Maria Kovalenko", "KN-223"},
                {"student-03", "Oleh Danylenko", "IP-221"}
        };
    }

    @Test(groups = {"smoke", "data"}, dataProvider = "validStudents")
    public void constructorCreatesStudent(String id, String name, String group) {
        Student student = new Student(id, name, group);

        assertEquals(student.getStudentId(), id);
        assertEquals(student.getFullName(), name);
        assertTrue(student.belongsToGroup(group.toLowerCase()));
        assertTrue(student.hasStudentId(id));
    }

    @Test(groups = "negative", expectedExceptions = IllegalArgumentException.class)
    public void constructorRejectsEmptyName() {
        new Student("student-01", "", "KI-224");
    }

    @Test(groups = "domain")
    public void equalsUsesStudentId() {
        Student first = new Student("student-01", "Ivan Petrenko", "KI-224");
        Student second = new Student("student-01", "Other Name", "KI-225");
        Student third = new Student("student-02", "Ivan Petrenko", "KI-224");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
    }
}
