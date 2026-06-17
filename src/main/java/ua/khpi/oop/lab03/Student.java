package ua.khpi.oop.lab03;

import java.util.Objects;

public class Student {
    private final String studentId;
    private final String fullName;
    private final String groupName;

    public Student(String studentId, String fullName) {
        this(studentId, fullName, "unknown");
    }

    public Student(String studentId, String fullName, String groupName) {
        if (studentId == null || studentId.isBlank()) {
            throw new IllegalArgumentException("studentId must not be empty");
        }
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("fullName must not be empty");
        }
        if (groupName == null || groupName.isBlank()) {
            throw new IllegalArgumentException("groupName must not be empty");
        }
        this.studentId = studentId;
        this.fullName = fullName;
        this.groupName = groupName;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getGroupName() {
        return groupName;
    }

    public boolean hasStudentId(String studentId) {
        return this.studentId.equals(studentId);
    }

    public boolean belongsToGroup(String groupName) {
        return this.groupName.equalsIgnoreCase(groupName);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Student other)) {
            return false;
        }
        return Objects.equals(studentId, other.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    @Override
    public String toString() {
        return String.format("Student[id=%s, name=%s, group=%s]",
                studentId, fullName, groupName);
    }
}
