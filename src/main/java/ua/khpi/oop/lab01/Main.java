package ua.khpi.oop.lab01;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        SportsCenter center = new SportsCenter("center-01", "KHPI Sports Center", "Sport Building");
        Coach coach = new Coach("coach-01", "Olena Shevchenko", "volleyball");
        SportsSection section = new SportsSection("section-01", "University Volleyball", "volleyball", 18);
        Student student = new Student("student-01", "Ivan Petrenko", "KI-224");
        SectionEnrollment enrollment = new SectionEnrollment(
                "enrollment-01",
                LocalDate.of(2026, 2, 20),
                student,
                section
        );
        TrainingSession session = new TrainingSession(
                "training-01",
                LocalDate.of(2026, 2, 21),
                section,
                coach
        );

        System.out.println(center);
        System.out.println(coach);
        System.out.println(section);
        System.out.println(student);
        System.out.println(enrollment);
        System.out.println(session);

        System.out.println("Center is in sport building: " + center.isLocatedIn("Sport Building"));
        System.out.println("Coach teaches section sport: " + coach.teachesSport(section.getSportType()));
        System.out.println("Section has free places: " + section.hasFreePlaces(12));
        System.out.println("Student belongs to KI-224: " + student.belongsToGroup("KI-224"));
        System.out.println("Enrollment is for selected section: " + enrollment.isForSection(section));
        System.out.println("Training is led by selected coach: " + session.isLedBy(coach));
    }
}
