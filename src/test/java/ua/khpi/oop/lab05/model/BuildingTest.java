package ua.khpi.oop.lab05.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BuildingTest {
    @Test
    void buildingStoresGeneralState() {
        Building building = new Building("Kharkiv, Nauky Ave. 1", 5);

        assertEquals("Kharkiv, Nauky Ave. 1", building.getAddress());
        assertEquals(5, building.getFloors());
        assertEquals("building", building.structuralType());
        assertTrue(building.description().contains("floors=5"));
    }

    @Test
    void buildingRejectsInvalidFloors() {
        assertThrows(IllegalArgumentException.class, () -> new Building("Kharkiv", 0));
    }
}
