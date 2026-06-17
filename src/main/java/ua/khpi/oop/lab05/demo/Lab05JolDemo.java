package ua.khpi.oop.lab05.demo;

import org.openjdk.jol.info.ClassLayout;
import ua.khpi.oop.lab05.model.UniversityCampusBuilding;

public class Lab05JolDemo {
    public static void main(String[] args) {
        UniversityCampusBuilding building = new UniversityCampusBuilding(
                "Kharkiv, Kyrpychova St. 2",
                8,
                "higher education",
                1800,
                "NTU KhPI",
                60,
                "Computer Science",
                14
        );

        System.out.println(ClassLayout.parseInstance(building).toPrintable());
    }
}
