package ua.khpi.oop.lab06.demo;

import ua.khpi.oop.lab06.model.CourierDelivery;
import ua.khpi.oop.lab06.model.DeliveryMethod;
import ua.khpi.oop.lab06.model.DroneDelivery;
import ua.khpi.oop.lab06.model.ParcelLockerDelivery;

public class Main {
    public static void main(String[] args) {
        DeliveryMethod[] methods = {
                new CourierDelivery("COURIER-1", "Kharkiv", 55.0, true, "Olena", true),
                new ParcelLockerDelivery("LOCKER-1", "Poltava", 35.0, true, "PL-204", 3),
                new DroneDelivery("DRONE-1", "Kharkiv", 80.0, true, 25, 20)
        };

        double packageWeight = 2.5;
        int distanceKm = 12;

        for (DeliveryMethod method : methods) {
            System.out.println(method.summary());
            System.out.println("Price: " + method.calculatePrice(packageWeight, distanceKm));
        }
    }
}
