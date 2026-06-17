package ua.khpi.oop.lab01;

import java.time.LocalDate;
import java.util.Objects;

public class SectionEnrollment {
    private final String enrollmentId;
    private final LocalDate date;
    private final Student student;
    private final SportsSection section;

    public SectionEnrollment(String enrollmentId, Student student, SportsSection section) {
        this(enrollmentId, LocalDate.now(), student, section);
    }

    public SectionEnrollment(String enrollmentId, LocalDate date, Student student, SportsSection section) {
        if (enrollmentId == null || enrollmentId.isBlank()) {
            throw new IllegalArgumentException("enrollmentId must not be empty");
        }
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
        if (student == null) {
            throw new IllegalArgumentException("student must not be null");
        }
        if (section == null) {
            throw new IllegalArgumentException("section must not be null");
        }
        this.enrollmentId = enrollmentId;
        this.date = date;
        this.student = student;
        this.section = section;
    }

    public String getEnrollmentId() {
        return enrollmentId;
    }

    public LocalDate getDate() {
        return date;
    }

    public Student getStudent() {
        return student;
    }

    public SportsSection getSection() {
        return section;
    }

    public boolean isForStudent(Student student) {
        return this.student.equals(student);
    }

    public boolean isForSection(SportsSection section) {
        return this.section.equals(section);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SectionEnrollment other)) {
            return false;
        }
        return Objects.equals(enrollmentId, other.enrollmentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enrollmentId);
    }

    @Override
    public String toString() {
        return String.format("SectionEnrollment[id=%s, date=%s, student=%s, section=%s]",
                enrollmentId, date, student.getFullName(), section.getName());
    }
}
