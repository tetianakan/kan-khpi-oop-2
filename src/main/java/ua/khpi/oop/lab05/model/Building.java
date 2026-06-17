package ua.khpi.oop.lab05.model;

public class Building {
    private final String address;
    private final int floors;

    public Building(String address, int floors) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("address must not be empty");
        }
        if (floors < 1) {
            throw new IllegalArgumentException("floors must be positive");
        }
        this.address = address;
        this.floors = floors;
    }

    public String getAddress() {
        return address;
    }

    public int getFloors() {
        return floors;
    }

    public final String structuralType() {
        return "building";
    }

    public String description() {
        return "Building[address=" + address + ", floors=" + floors + "]";
    }
}
