package ua.khpi.oop.lab04;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDate;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class SectionEnrollmentTest {
    private Student student;
    private SportsSection section;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        Coach coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        student = new Student("student-01", "Ivan Petrenko", "KI-224");
        section = new SportsSection("section-01", "University Volleyball", "volleyball", 18, coach);
    }

    @Test(groups = "domain")
    public void enrollmentLinksStudentAndSection() {
        LocalDate date = LocalDate.of(2026, 2, 20);
        SectionEnrollment enrollment = new SectionEnrollment("enrollment-01", date, student, section);

        assertEquals(enrollment.getDate(), date);
        assertTrue(enrollment.isForStudent(student));
        assertTrue(enrollment.isForSection(section));
    }

    @Test(groups = "negative", expectedExceptions = NullPointerException.class)
    public void enrollmentRejectsNullStudent() {
        new SectionEnrollment("enrollment-01", LocalDate.now(), null, section);
    }
}
