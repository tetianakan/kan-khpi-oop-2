package ua.khpi.oop.lab04;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDate;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

public class SportsCenterTest {
    private SportsCenter center;
    private Coach coach;
    private SportsSection section;
    private Student student;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        center = new SportsCenter("KHPI Sports Center", "Sport Building");
        coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        section = new SportsSection("section-01", "University Volleyball", "volleyball", 2, coach);
        student = new Student("student-01", "Ivan Petrenko", "KI-224");

        center.registerCoach(coach);
        center.addSection(section);
        center.registerStudent(student);
    }

    @Test(groups = "smoke")
    public void fixtureCreatesInitialState() {
        assertEquals(center.getCoaches().size(), 1);
        assertEquals(center.getSections().size(), 1);
        assertEquals(center.getStudents().size(), 1);
        assertEquals(center.getEnrollments().size(), 0);
    }

    @Test(groups = "domain")
    public void enrollStudentCreatesEnrollment() {
        SectionEnrollment enrollment = center.enrollStudent(
                student,
                section,
                LocalDate.of(2026, 2, 20)
        );

        assertNotNull(enrollment);
        assertTrue(enrollment.isForStudent(student));
        assertTrue(enrollment.isForSection(section));
        assertEquals(center.getEnrollments().size(), 1);
        assertEquals(center.countEnrollmentsFor(section), 1);
    }

    @Test(groups = "negative", expectedExceptions = IllegalStateException.class)
    public void duplicateEnrollmentIsRejected() {
        center.enrollStudent(student, section, LocalDate.of(2026, 2, 20));

        center.enrollStudent(student, section, LocalDate.of(2026, 2, 21));
    }

    @Test(groups = "negative", expectedExceptions = IllegalArgumentException.class)
    public void unregisteredStudentIsRejected() {
        Student otherStudent = new Student("student-02", "Maria Kovalenko", "KI-225");

        center.enrollStudent(otherStudent, section, LocalDate.now());
    }

    @Test(groups = "domain")
    public void capacityBoundaryIsChecked() {
        SportsSection smallSection = new SportsSection("section-02", "Mini Tennis", "tennis", 1, coach);
        Student secondStudent = new Student("student-02", "Maria Kovalenko", "KI-225");
        center.addSection(smallSection);
        center.registerStudent(secondStudent);

        assertTrue(center.hasFreePlaces(smallSection));
        center.enrollStudent(student, smallSection, LocalDate.of(2026, 3, 1));

        assertFalse(center.hasFreePlaces(smallSection));
    }

    @Test(groups = "negative", expectedExceptions = IllegalStateException.class, dependsOnMethods = "capacityBoundaryIsChecked")
    public void fullSectionRejectsNextEnrollment() {
        SportsSection smallSection = new SportsSection("section-02", "Mini Tennis", "tennis", 1, coach);
        Student secondStudent = new Student("student-02", "Maria Kovalenko", "KI-225");
        center.addSection(smallSection);
        center.registerStudent(secondStudent);
        center.enrollStudent(student, smallSection, LocalDate.of(2026, 3, 1));

        center.enrollStudent(secondStudent, smallSection, LocalDate.of(2026, 3, 2));
    }

    @Test(groups = "domain")
    public void scheduleTrainingCreatesSession() {
        TrainingSession session = center.scheduleTraining(
                section,
                coach,
                LocalDate.of(2026, 2, 21)
        );

        assertTrue(session.isLedBy(coach));
        assertTrue(session.isScheduledFor(LocalDate.of(2026, 2, 21)));
        assertEquals(center.getTrainingSessions().size(), 1);
    }

    @Test(groups = "negative", expectedExceptions = IllegalArgumentException.class)
    public void scheduleTrainingRejectsUnregisteredCoach() {
        Coach otherCoach = new Coach("coach-02", "Petro Bondarenko", "volleyball");

        center.scheduleTraining(section, otherCoach, LocalDate.of(2026, 2, 21));
    }

    @Test(groups = "negative", expectedExceptions = IllegalArgumentException.class)
    public void scheduleTrainingRejectsWrongSportCoach() {
        Coach basketballCoach = new Coach("coach-03", "Svitlana Moroz", "basketball");
        center.registerCoach(basketballCoach);

        center.scheduleTraining(section, basketballCoach, LocalDate.of(2026, 2, 21));
    }

    @Test(groups = "relation", dependsOnMethods = "scheduleTrainingCreatesSession")
    public void trainingListCanBeReadAfterSchedulingScenario() {
        TrainingSession session = center.scheduleTraining(section, coach, LocalDate.of(2026, 2, 22));

        assertEquals(center.getTrainingSessions().get(0), session);
    }
}
