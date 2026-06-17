package ua.khpi.oop.lab03;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        SportsCenter center = new SportsCenter("KHPI Sports Center", "Sport Building");
        Coach coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        SportsSection section = new SportsSection("section-01", "University Volleyball", "volleyball", 18, coach);
        Student student = new Student("student-01", "Ivan Petrenko", "KI-224");

        center.registerCoach(coach);
        center.addSection(section);
        center.registerStudent(student);

        SectionEnrollment enrollment = center.enrollStudent(student, section, LocalDate.of(2026, 2, 20));
        TrainingSession training = center.scheduleTraining(section, coach, LocalDate.of(2026, 2, 21));

        System.out.println(center);
        System.out.println(enrollment);
        System.out.println(training);
    }
}
