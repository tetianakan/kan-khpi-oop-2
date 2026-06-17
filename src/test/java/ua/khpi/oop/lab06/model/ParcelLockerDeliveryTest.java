package ua.khpi.oop.lab06.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ParcelLockerDeliveryTest {
    @Test
    void parcelLockerUsesLockerSpecificData() {
        ParcelLockerDelivery delivery = new ParcelLockerDelivery("LOCKER-1", "Poltava", 35.0, true, "PL-204", 3);

        assertEquals("PL-204", delivery.getLockerCode());
        assertTrue(delivery.pickupInstruction().contains("PL-204"));
        assertEquals(61.90, delivery.calculatePrice(2.5, 12));
    }
}
