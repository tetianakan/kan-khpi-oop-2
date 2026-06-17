package ua.khpi.oop.lab06.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CourierDeliveryTest {
    @Test
    void expressCourierHasTodayWindow() {
        CourierDelivery delivery = new CourierDelivery("COURIER-1", "Kharkiv", 55.0, true, "Olena", true);

        assertEquals("today", delivery.deliveryWindow());
        assertEquals(120.69, delivery.calculatePrice(2.5, 12));
    }

    @Test
    void courierRejectsInvalidWeight() {
        CourierDelivery delivery = new CourierDelivery("COURIER-1", "Kharkiv", 55.0, true, "Olena", false);

        assertThrows(IllegalArgumentException.class, () -> delivery.calculatePrice(0, 12));
    }
}
