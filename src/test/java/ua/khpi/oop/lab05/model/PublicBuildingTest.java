package ua.khpi.oop.lab05.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PublicBuildingTest {
    @Test
    void publicBuildingExtendsGeneralState() {
        PublicBuilding building = new PublicBuilding("Kharkiv", 4, "administration", 300);

        building.registerVisitors(25);

        assertEquals(4, building.getFloors());
        assertEquals("administration", building.getServiceType());
        assertEquals(325, building.getDailyVisitors());
        assertTrue(building.description().contains("serviceType=administration"));
    }

    @Test
    void publicBuildingRejectsNegativeVisitors() {
        PublicBuilding building = new PublicBuilding("Kharkiv", 4, "administration", 300);

        assertThrows(IllegalArgumentException.class, () -> building.registerVisitors(-1));
    }
}
