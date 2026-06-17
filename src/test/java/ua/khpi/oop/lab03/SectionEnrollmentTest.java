package ua.khpi.oop.lab03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SectionEnrollmentTest {
    private Student student;
    private SportsSection section;

    @BeforeEach
    void setUp() {
        Coach coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        student = new Student("student-01", "Ivan Petrenko", "KI-224");
        section = new SportsSection("section-01", "University Volleyball", "volleyball", 18, coach);
    }

    @Test
    @DisplayName("Enrollment links one student with one section")
    void enrollmentLinksStudentAndSection() {
        LocalDate date = LocalDate.of(2026, 2, 20);
        SectionEnrollment enrollment = new SectionEnrollment("enrollment-01", date, student, section);

        assertEquals(date, enrollment.getDate());
        assertTrue(enrollment.isForStudent(student));
        assertTrue(enrollment.isForSection(section));
    }

    @Test
    @DisplayName("Enrollment rejects null student")
    void enrollmentRejectsNullStudent() {
        assertThrows(NullPointerException.class,
                () -> new SectionEnrollment("enrollment-01", LocalDate.now(), null, section));
    }
}
