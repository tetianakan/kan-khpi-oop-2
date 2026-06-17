package ua.khpi.oop.lab06.model;

public abstract class DeliveryMethod {
    private final String methodId;
    private final String destinationCity;
    private final double baseFee;
    private boolean active;

    protected DeliveryMethod(String methodId, String destinationCity, double baseFee, boolean active) {
        if (methodId == null || methodId.isBlank()) {
            throw new IllegalArgumentException("methodId must not be empty");
        }
        if (destinationCity == null || destinationCity.isBlank()) {
            throw new IllegalArgumentException("destinationCity must not be empty");
        }
        if (baseFee < 0) {
            throw new IllegalArgumentException("baseFee must not be negative");
        }
        this.methodId = methodId;
        this.destinationCity = destinationCity;
        this.baseFee = baseFee;
        this.active = active;
    }

    public String getMethodId() {
        return methodId;
    }

    public String getDestinationCity() {
        return destinationCity;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        active = false;
    }

    public String summary() {
        return methodId + " -> " + destinationCity + ", active=" + active;
    }

    protected void requireActive() {
        if (!active) {
            throw new IllegalStateException("delivery method is inactive");
        }
    }

    protected void validatePackage(double weightKg, int distanceKm) {
        if (weightKg <= 0) {
            throw new IllegalArgumentException("weightKg must be positive");
        }
        if (distanceKm <= 0) {
            throw new IllegalArgumentException("distanceKm must be positive");
        }
    }

    public abstract double calculatePrice(double weightKg, int distanceKm);
}
