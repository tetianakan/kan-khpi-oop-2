package ua.khpi.oop.lab04;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class SportsCenter {
    private final String name;
    private final String building;
    private final List<SportsSection> sections;
    private final List<Student> students;
    private final List<Coach> coaches;
    private final List<SectionEnrollment> enrollments;
    private final List<TrainingSession> trainingSessions;

    public SportsCenter(String name, String building) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be empty");
        }
        if (building == null || building.isBlank()) {
            throw new IllegalArgumentException("building must not be empty");
        }
        this.name = name;
        this.building = building;
        this.sections = new ArrayList<>();
        this.students = new ArrayList<>();
        this.coaches = new ArrayList<>();
        this.enrollments = new ArrayList<>();
        this.trainingSessions = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getBuilding() {
        return building;
    }

    public List<SportsSection> getSections() {
        return Collections.unmodifiableList(sections);
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public List<Coach> getCoaches() {
        return Collections.unmodifiableList(coaches);
    }

    public List<SectionEnrollment> getEnrollments() {
        return Collections.unmodifiableList(enrollments);
    }

    public List<TrainingSession> getTrainingSessions() {
        return Collections.unmodifiableList(trainingSessions);
    }

    public void addSection(SportsSection section) {
        Objects.requireNonNull(section, "section");
        if (!sections.contains(section)) {
            sections.add(section);
        }
    }

    public void registerStudent(Student student) {
        Objects.requireNonNull(student, "student");
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    public void registerCoach(Coach coach) {
        Objects.requireNonNull(coach, "coach");
        if (!coaches.contains(coach)) {
            coaches.add(coach);
        }
    }

    public SectionEnrollment enrollStudent(Student student, SportsSection section, LocalDate date) {
        requireRegisteredStudent(student);
        requireRegisteredSection(section);
        if (!hasFreePlaces(section)) {
            throw new IllegalStateException("section has no free places");
        }
        if (isAlreadyEnrolled(student, section)) {
            throw new IllegalStateException("student is already enrolled in this section");
        }

        String enrollmentId = "enrollment-" + (enrollments.size() + 1);
        SectionEnrollment enrollment = new SectionEnrollment(enrollmentId, date, student, section);
        enrollments.add(enrollment);
        return enrollment;
    }

    public TrainingSession scheduleTraining(SportsSection section, Coach coach, LocalDate date) {
        requireRegisteredSection(section);
        requireRegisteredCoach(coach);
        if (!section.getMainCoach().equals(coach) && !coach.teachesSport(section.getSportType())) {
            throw new IllegalArgumentException("coach does not match section sport");
        }

        String sessionId = "training-" + (trainingSessions.size() + 1);
        TrainingSession session = new TrainingSession(sessionId, date, section, coach);
        trainingSessions.add(session);
        return session;
    }

    public boolean hasFreePlaces(SportsSection section) {
        requireRegisteredSection(section);
        return section.hasFreePlaces(countEnrollmentsFor(section));
    }

    public int countEnrollmentsFor(SportsSection section) {
        requireRegisteredSection(section);
        int count = 0;
        for (SectionEnrollment enrollment : enrollments) {
            if (enrollment.isForSection(section)) {
                count++;
            }
        }
        return count;
    }

    private boolean isAlreadyEnrolled(Student student, SportsSection section) {
        for (SectionEnrollment enrollment : enrollments) {
            if (enrollment.isForStudent(student) && enrollment.isForSection(section)) {
                return true;
            }
        }
        return false;
    }

    private void requireRegisteredStudent(Student student) {
        Objects.requireNonNull(student, "student");
        if (!students.contains(student)) {
            throw new IllegalArgumentException("student is not registered in center");
        }
    }

    private void requireRegisteredSection(SportsSection section) {
        Objects.requireNonNull(section, "section");
        if (!sections.contains(section)) {
            throw new IllegalArgumentException("section is not registered in center");
        }
    }

    private void requireRegisteredCoach(Coach coach) {
        Objects.requireNonNull(coach, "coach");
        if (!coaches.contains(coach)) {
            throw new IllegalArgumentException("coach is not registered in center");
        }
    }

    @Override
    public String toString() {
        return String.format(
                "SportsCenter[name=%s, building=%s, sections=%d, students=%d, coaches=%d, enrollments=%d, trainings=%d]",
                name,
                building,
                sections.size(),
                students.size(),
                coaches.size(),
                enrollments.size(),
                trainingSessions.size()
        );
    }
}
