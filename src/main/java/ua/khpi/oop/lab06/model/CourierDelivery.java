package ua.khpi.oop.lab06.model;

public class CourierDelivery extends DeliveryMethod {
    private final String courierName;
    private final boolean express;

    public CourierDelivery(
            String methodId,
            String destinationCity,
            double baseFee,
            boolean active,
            String courierName,
            boolean express
    ) {
        super(methodId, destinationCity, baseFee, active);
        if (courierName == null || courierName.isBlank()) {
            throw new IllegalArgumentException("courierName must not be empty");
        }
        this.courierName = courierName;
        this.express = express;
    }

    public String getCourierName() {
        return courierName;
    }

    public boolean isExpress() {
        return express;
    }

    public String deliveryWindow() {
        return express ? "today" : "next business day";
    }

    @Override
    public double calculatePrice(double weightKg, int distanceKm) {
        requireActive();
        validatePackage(weightKg, distanceKm);
        double expressMultiplier = express ? 1.35 : 1.0;
        return roundMoney((getBaseFee() + distanceKm * 1.20 + weightKg * 8.00) * expressMultiplier);
    }

    private double roundMoney(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
