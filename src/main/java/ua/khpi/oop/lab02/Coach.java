package ua.khpi.oop.lab02;

import java.util.Objects;

public class Coach {
    private final String coachId;
    private final String fullName;
    private final String specialization;

    public Coach(String coachId, String fullName) {
        this(coachId, fullName, "general fitness");
    }

    public Coach(String coachId, String fullName, String specialization) {
        if (coachId == null || coachId.isBlank()) {
            throw new IllegalArgumentException("coachId must not be empty");
        }
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("fullName must not be empty");
        }
        if (specialization == null || specialization.isBlank()) {
            throw new IllegalArgumentException("specialization must not be empty");
        }
        this.coachId = coachId;
        this.fullName = fullName;
        this.specialization = specialization;
    }

    public String getCoachId() {
        return coachId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public boolean hasCoachId(String coachId) {
        return this.coachId.equals(coachId);
    }

    public boolean teachesSport(String sportType) {
        return specialization.equalsIgnoreCase(sportType);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Coach other)) {
            return false;
        }
        return Objects.equals(coachId, other.coachId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(coachId);
    }

    @Override
    public String toString() {
        return String.format("Coach[id=%s, name=%s, specialization=%s]",
                coachId, fullName, specialization);
    }
}
