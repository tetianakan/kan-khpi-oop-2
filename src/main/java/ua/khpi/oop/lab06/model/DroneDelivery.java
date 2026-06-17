package ua.khpi.oop.lab06.model;

public class DroneDelivery extends DeliveryMethod {
    private final int maxFlightRangeKm;
    private final int batteryReservePercent;

    public DroneDelivery(
            String methodId,
            String destinationCity,
            double baseFee,
            boolean active,
            int maxFlightRangeKm,
            int batteryReservePercent
    ) {
        super(methodId, destinationCity, baseFee, active);
        if (maxFlightRangeKm < 1) {
            throw new IllegalArgumentException("maxFlightRangeKm must be positive");
        }
        if (batteryReservePercent < 0 || batteryReservePercent > 100) {
            throw new IllegalArgumentException("batteryReservePercent must be in range 0..100");
        }
        this.maxFlightRangeKm = maxFlightRangeKm;
        this.batteryReservePercent = batteryReservePercent;
    }

    public int getMaxFlightRangeKm() {
        return maxFlightRangeKm;
    }

    public int getBatteryReservePercent() {
        return batteryReservePercent;
    }

    public boolean canReach(int distanceKm) {
        if (distanceKm < 1) {
            throw new IllegalArgumentException("distanceKm must be positive");
        }
        return distanceKm <= effectiveRange();
    }

    @Override
    public double calculatePrice(double weightKg, int distanceKm) {
        requireActive();
        validatePackage(weightKg, distanceKm);
        if (!canReach(distanceKm)) {
            throw new IllegalArgumentException("destination is outside drone range");
        }
        return roundMoney(getBaseFee() + distanceKm * 2.50 + weightKg * 12.00);
    }

    private int effectiveRange() {
        return maxFlightRangeKm * (100 - batteryReservePercent) / 100;
    }

    private double roundMoney(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
