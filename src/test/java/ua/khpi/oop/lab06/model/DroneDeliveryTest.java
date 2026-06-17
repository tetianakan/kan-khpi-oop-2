package ua.khpi.oop.lab06.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DroneDeliveryTest {
    @Test
    void droneChecksEffectiveRangeBeforePricing() {
        DroneDelivery delivery = new DroneDelivery("DRONE-1", "Kharkiv", 80.0, true, 25, 20);

        assertTrue(delivery.canReach(20));
        assertFalse(delivery.canReach(21));
        assertEquals(140.00, delivery.calculatePrice(2.5, 12));
    }

    @Test
    void droneRejectsDestinationOutsideRange() {
        DroneDelivery delivery = new DroneDelivery("DRONE-1", "Kharkiv", 80.0, true, 25, 20);

        assertThrows(IllegalArgumentException.class, () -> delivery.calculatePrice(2.5, 21));
    }
}
