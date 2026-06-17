package ua.khpi.oop.lab03;

import java.time.LocalDate;
import java.util.Objects;

public class TrainingSession {
    private final String sessionId;
    private final LocalDate date;
    private final SportsSection section;
    private final Coach coach;

    public TrainingSession(String sessionId, LocalDate date, SportsSection section, Coach coach) {
        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("sessionId must not be empty");
        }
        this.date = Objects.requireNonNull(date, "date");
        this.section = Objects.requireNonNull(section, "section");
        this.coach = Objects.requireNonNull(coach, "coach");
        this.sessionId = sessionId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public LocalDate getDate() {
        return date;
    }

    public SportsSection getSection() {
        return section;
    }

    public Coach getCoach() {
        return coach;
    }

    public boolean isScheduledFor(LocalDate date) {
        return this.date.equals(date);
    }

    public boolean isLedBy(Coach coach) {
        return this.coach.equals(coach);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrainingSession other)) {
            return false;
        }
        return Objects.equals(sessionId, other.sessionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sessionId);
    }

    @Override
    public String toString() {
        return String.format("TrainingSession[id=%s, date=%s, section=%s, coach=%s]",
                sessionId, date, section.getName(), coach.getFullName());
    }
}
