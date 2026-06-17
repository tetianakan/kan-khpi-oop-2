package ua.khpi.oop.lab05.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UniversityCampusBuildingTest {
    @Test
    void campusBuildingContainsStateFromAllHierarchyLevels() {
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

        building.addClassrooms(2);
        building.addLaboratories(1);

        assertEquals("Kharkiv, Kyrpychova St. 2", building.getAddress());
        assertEquals(8, building.getFloors());
        assertEquals("higher education", building.getServiceType());
        assertEquals("NTU KhPI", building.getInstitutionName());
        assertEquals("Computer Science", building.getFacultyName());
        assertEquals(62, building.getClassrooms());
        assertEquals(15, building.getLaboratories());
    }

    @Test
    void descriptionIncludesAllLevels() {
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

        String description = building.description();

        assertTrue(description.contains("floors=8"));
        assertTrue(description.contains("serviceType=higher education"));
        assertTrue(description.contains("institutionName=NTU KhPI"));
        assertTrue(description.contains("facultyName=Computer Science"));
    }

    @Test
    void campusBuildingRejectsNegativeLaboratories() {
        assertThrows(IllegalArgumentException.class, () -> new UniversityCampusBuilding(
                "Kharkiv",
                8,
                "higher education",
                1800,
                "NTU KhPI",
                60,
                "Computer Science",
                -1
        ));
    }
}
