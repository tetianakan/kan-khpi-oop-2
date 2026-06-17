package ua.khpi.oop.lab06.model;

public class ParcelLockerDelivery extends DeliveryMethod {
    private final String lockerCode;
    private final int storageDays;

    public ParcelLockerDelivery(
            String methodId,
            String destinationCity,
            double baseFee,
            boolean active,
            String lockerCode,
            int storageDays
    ) {
        super(methodId, destinationCity, baseFee, active);
        if (lockerCode == null || lockerCode.isBlank()) {
            throw new IllegalArgumentException("lockerCode must not be empty");
        }
        if (storageDays < 1) {
            throw new IllegalArgumentException("storageDays must be positive");
        }
        this.lockerCode = lockerCode;
        this.storageDays = storageDays;
    }

    public String getLockerCode() {
        return lockerCode;
    }

    public int getStorageDays() {
        return storageDays;
    }

    public String pickupInstruction() {
        return "Pick up at locker " + lockerCode + " within " + storageDays + " day(s)";
    }

    @Override
    public double calculatePrice(double weightKg, int distanceKm) {
        requireActive();
        validatePackage(weightKg, distanceKm);
        return roundMoney(getBaseFee() + weightKg * 5.00 + distanceKm * 0.45 + storageDays * 3.00);
    }

    private double roundMoney(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
