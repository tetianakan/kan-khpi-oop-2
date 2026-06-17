package ua.khpi.oop.lab03;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudentTest {
    @Test
    @DisplayName("Student is created with valid arguments")
    void constructorCreatesStudent() {
        Student student = new Student("student-01", "Ivan Petrenko", "KI-224");

        assertEquals("student-01", student.getStudentId());
        assertEquals("Ivan Petrenko", student.getFullName());
        assertTrue(student.belongsToGroup("ki-224"));
        assertTrue(student.hasStudentId("student-01"));
    }

    @Test
    @DisplayName("Student rejects empty full name")
    void constructorRejectsEmptyName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student("student-01", "", "KI-224"));
    }

    @Test
    @DisplayName("Students with the same id are equal")
    void equalsUsesStudentId() {
        Student first = new Student("student-01", "Ivan Petrenko", "KI-224");
        Student second = new Student("student-01", "Other Name", "KI-225");
        Student third = new Student("student-02", "Ivan Petrenko", "KI-224");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
    }
}
