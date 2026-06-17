package ua.khpi.oop.lab03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SportsCenterTest {
    private SportsCenter center;
    private Coach coach;
    private SportsSection section;
    private Student student;

    @BeforeEach
    void setUp() {
        center = new SportsCenter("KHPI Sports Center", "Sport Building");
        coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        section = new SportsSection("section-01", "University Volleyball", "volleyball", 2, coach);
        student = new Student("student-01", "Ivan Petrenko", "KI-224");

        center.registerCoach(coach);
        center.addSection(section);
        center.registerStudent(student);
    }

    @Test
    @DisplayName("Fixture creates independent initial state before each test")
    void fixtureCreatesInitialState() {
        assertEquals(1, center.getCoaches().size());
        assertEquals(1, center.getSections().size());
        assertEquals(1, center.getStudents().size());
        assertEquals(0, center.getEnrollments().size());
    }

    @Nested
    @DisplayName("Enrollment scenarios")
    class EnrollmentScenarios {
        @Test
        @DisplayName("Registered student can be enrolled into registered section")
        void enrollStudentCreatesEnrollment() {
            SectionEnrollment enrollment = center.enrollStudent(
                    student,
                    section,
                    LocalDate.of(2026, 2, 20)
            );

            assertNotNull(enrollment);
            assertTrue(enrollment.isForStudent(student));
            assertTrue(enrollment.isForSection(section));
            assertEquals(1, center.getEnrollments().size());
            assertEquals(1, center.countEnrollmentsFor(section));
        }

        @Test
        @DisplayName("Student cannot be enrolled twice into the same section")
        void duplicateEnrollmentIsRejected() {
            center.enrollStudent(student, section, LocalDate.of(2026, 2, 20));

            assertThrows(IllegalStateException.class,
                    () -> center.enrollStudent(student, section, LocalDate.of(2026, 2, 21)));
        }

        @Test
        @DisplayName("Unregistered student cannot be enrolled")
        void unregisteredStudentIsRejected() {
            Student otherStudent = new Student("student-02", "Maria Kovalenko", "KI-225");

            assertThrows(IllegalArgumentException.class,
                    () -> center.enrollStudent(otherStudent, section, LocalDate.now()));
        }

        @Test
        @DisplayName("Boundary case: section with capacity one becomes full after one enrollment")
        void capacityBoundaryIsChecked() {
            SportsSection smallSection = new SportsSection("section-02", "Mini Tennis", "tennis", 1, coach);
            Student secondStudent = new Student("student-02", "Maria Kovalenko", "KI-225");
            center.addSection(smallSection);
            center.registerStudent(secondStudent);

            assertTrue(center.hasFreePlaces(smallSection));
            center.enrollStudent(student, smallSection, LocalDate.of(2026, 3, 1));

            assertFalse(center.hasFreePlaces(smallSection));
            assertThrows(IllegalStateException.class,
                    () -> center.enrollStudent(secondStudent, smallSection, LocalDate.of(2026, 3, 2)));
        }
    }

    @Nested
    @DisplayName("Training scenarios")
    class TrainingScenarios {
        @Test
        @DisplayName("Training can be scheduled for registered section and coach")
        void scheduleTrainingCreatesSession() {
            TrainingSession session = center.scheduleTraining(
                    section,
                    coach,
                    LocalDate.of(2026, 2, 21)
            );

            assertTrue(session.isLedBy(coach));
            assertTrue(session.isScheduledFor(LocalDate.of(2026, 2, 21)));
            assertEquals(1, center.getTrainingSessions().size());
        }

        @Test
        @DisplayName("Training rejects unregistered coach")
        void scheduleTrainingRejectsUnregisteredCoach() {
            Coach otherCoach = new Coach("coach-02", "Petro Bondarenko", "volleyball");

            assertThrows(IllegalArgumentException.class,
                    () -> center.scheduleTraining(section, otherCoach, LocalDate.of(2026, 2, 21)));
        }

        @Test
        @DisplayName("Training rejects coach with another specialization")
        void scheduleTrainingRejectsWrongSportCoach() {
            Coach basketballCoach = new Coach("coach-03", "Svitlana Moroz", "basketball");
            center.registerCoach(basketballCoach);

            assertThrows(IllegalArgumentException.class,
                    () -> center.scheduleTraining(section, basketballCoach, LocalDate.of(2026, 2, 21)));
        }
    }
}
