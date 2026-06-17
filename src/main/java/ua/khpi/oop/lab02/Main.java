package ua.khpi.oop.lab02;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        SportsCenter center = new SportsCenter("KHPI Sports Center", "Sport Building");

        Coach volleyballCoach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        SportsSection volleyball = new SportsSection(
                "section-01",
                "University Volleyball",
                "volleyball",
                18,
                volleyballCoach
        );
        Student student = new Student("student-01", "Ivan Petrenko", "KI-224");

        center.registerCoach(volleyballCoach);
        center.addSection(volleyball);
        center.registerStudent(student);

        SectionEnrollment enrollment = center.enrollStudent(
                student,
                volleyball,
                LocalDate.of(2026, 2, 20)
        );
        TrainingSession training = center.scheduleTraining(
                volleyball,
                volleyballCoach,
                LocalDate.of(2026, 2, 21)
        );

        System.out.println(center);
        System.out.println(volleyballCoach);
        System.out.println(volleyball);
        System.out.println(student);
        System.out.println(enrollment);
        System.out.println(training);

        System.out.println("Student is registered in section: " + enrollment.isForSection(volleyball));
        System.out.println("Training is led by main coach: " + training.isLedBy(volleyball.getMainCoach()));
        System.out.println("Section has free places: " + center.hasFreePlaces(volleyball));
        System.out.println("Enrollments count: " + center.getEnrollments().size());
        System.out.println("Training sessions count: " + center.getTrainingSessions().size());
    }
}
