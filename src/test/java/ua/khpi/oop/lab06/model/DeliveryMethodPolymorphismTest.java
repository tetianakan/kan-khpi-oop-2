package ua.khpi.oop.lab06.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DeliveryMethodPolymorphismTest {
    @Test
    void shouldDispatchPriceCalculationToConcreteImplementations() {
        DeliveryMethod[] methods = {
                new CourierDelivery("COURIER-1", "Kharkiv", 55.0, true, "Olena", true),
                new ParcelLockerDelivery("LOCKER-1", "Poltava", 35.0, true, "PL-204", 3),
                new DroneDelivery("DRONE-1", "Kharkiv", 80.0, true, 25, 20)
        };

        double[] actual = new double[methods.length];
        for (int i = 0; i < methods.length; i++) {
            actual[i] = methods[i].calculatePrice(2.5, 12);
        }

        assertArrayEquals(new double[]{120.69, 61.90, 140.00}, actual);
    }

    @Test
    void baseClassSummaryAndDeactivateAreShared() {
        DeliveryMethod method = new CourierDelivery("COURIER-2", "Kyiv", 50.0, true, "Andrii", false);

        assertTrue(method.summary().contains("COURIER-2"));
        method.deactivate();

        assertThrows(IllegalStateException.class, () -> method.calculatePrice(1.0, 5));
    }
}
