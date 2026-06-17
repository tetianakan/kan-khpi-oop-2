package ua.khpi.oop.lab03;

import java.util.Objects;

public class SportsSection {
    private final String sectionId;
    private final String name;
    private final String sportType;
    private final int capacity;
    private final Coach mainCoach;

    public SportsSection(String sectionId, String name, String sportType, int capacity, Coach mainCoach) {
        if (sectionId == null || sectionId.isBlank()) {
            throw new IllegalArgumentException("sectionId must not be empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be empty");
        }
        if (sportType == null || sportType.isBlank()) {
            throw new IllegalArgumentException("sportType must not be empty");
        }
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        this.sectionId = sectionId;
        this.name = name;
        this.sportType = sportType;
        this.capacity = capacity;
        this.mainCoach = Objects.requireNonNull(mainCoach, "mainCoach");
    }

    public String getSectionId() {
        return sectionId;
    }

    public String getName() {
        return name;
    }

    public String getSportType() {
        return sportType;
    }

    public int getCapacity() {
        return capacity;
    }

    public Coach getMainCoach() {
        return mainCoach;
    }

    public boolean hasFreePlaces(int currentStudents) {
        return currentStudents >= 0 && currentStudents < capacity;
    }

    public boolean hasSectionId(String sectionId) {
        return this.sectionId.equals(sectionId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SportsSection other)) {
            return false;
        }
        return Objects.equals(sectionId, other.sectionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sectionId);
    }

    @Override
    public String toString() {
        return String.format("SportsSection[id=%s, name=%s, sport=%s, capacity=%d, mainCoach=%s]",
                sectionId, name, sportType, capacity, mainCoach.getFullName());
    }
}
