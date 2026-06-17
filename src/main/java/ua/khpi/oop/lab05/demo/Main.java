package ua.khpi.oop.lab05.demo;

import ua.khpi.oop.lab05.model.Building;
import ua.khpi.oop.lab05.model.EducationalBuilding;
import ua.khpi.oop.lab05.model.MedicalBuilding;
import ua.khpi.oop.lab05.model.PublicBuilding;
import ua.khpi.oop.lab05.model.UniversityCampusBuilding;

public class Main {
    public static void main(String[] args) {
        Building building = new Building("Kharkiv, Nauky Ave. 1", 5);
        PublicBuilding publicBuilding = new PublicBuilding("Kharkiv, Universytetska St. 7", 4, "administration", 380);
        EducationalBuilding educationalBuilding = new EducationalBuilding(
                "Kharkiv, Kyrpychova St. 2",
                6,
                "education",
                1200,
                "NTU KhPI",
                42
        );
        UniversityCampusBuilding campusBuilding = new UniversityCampusBuilding(
                "Kharkiv, Kyrpychova St. 2",
                8,
                "higher education",
                1800,
                "NTU KhPI",
                60,
                "Computer Science",
                14
        );
        MedicalBuilding medicalBuilding = new MedicalBuilding(
                "Kharkiv, Clinic Lane 3",
                3,
                "healthcare",
                500,
                8,
                true
        );

        System.out.println(building.description());
        System.out.println(publicBuilding.description());
        System.out.println(educationalBuilding.description());
        System.out.println(campusBuilding.description());
        System.out.println(medicalBuilding.description());
    }
}
