package ua.khpi.oop.lab05.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MedicalBuildingTest {
    @Test
    void medicalBuildingIsPublicBuildingBranch() {
        MedicalBuilding building = new MedicalBuilding("Kharkiv", 3, "healthcare", 500, 8, true);

        assertEquals("healthcare", building.getServiceType());
        assertEquals(8, building.getDepartmentCount());
        assertTrue(building.hasEmergencyService());
        assertTrue(building.description().contains("hasEmergencyService=true"));
    }
}
