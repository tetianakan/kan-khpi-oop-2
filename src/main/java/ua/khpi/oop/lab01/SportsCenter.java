package ua.khpi.oop.lab01;

import java.util.Objects;

public class SportsCenter {
    private final String centerId;
    private final String name;
    private final String building;

    public SportsCenter(String centerId, String name) {
        this(centerId, name, "main campus");
    }

    public SportsCenter(String centerId, String name, String building) {
        if (centerId == null || centerId.isBlank()) {
            throw new IllegalArgumentException("centerId must not be empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be empty");
        }
        if (building == null || building.isBlank()) {
            throw new IllegalArgumentException("building must not be empty");
        }
        this.centerId = centerId;
        this.name = name;
        this.building = building;
    }

    public String getCenterId() {
        return centerId;
    }

    public String getName() {
        return name;
    }

    public String getBuilding() {
        return building;
    }

    public boolean hasCenterId(String centerId) {
        return this.centerId.equals(centerId);
    }

    public boolean isLocatedIn(String building) {
        return this.building.equalsIgnoreCase(building);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SportsCenter other)) {
            return false;
        }
        return Objects.equals(centerId, other.centerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(centerId);
    }

    @Override
    public String toString() {
        return String.format("SportsCenter[id=%s, name=%s, building=%s]",
                centerId, name, building);
    }
}
