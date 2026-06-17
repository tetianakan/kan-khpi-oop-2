package ua.khpi.oop.lab01;

import java.time.LocalDate;
import java.util.Objects;

public class TrainingSession {
    private final String sessionId;
    private final LocalDate date;
    private final SportsSection section;
    private final Coach coach;

    public TrainingSession(String sessionId, SportsSection section, Coach coach) {
        this(sessionId, LocalDate.now(), section, coach);
    }

    public TrainingSession(String sessionId, LocalDate date, SportsSection section, Coach coach) {
        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("sessionId must not be empty");
        }
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
        if (section == null) {
            throw new IllegalArgumentException("section must not be null");
        }
        if (coach == null) {
            throw new IllegalArgumentException("coach must not be null");
        }
        this.sessionId = sessionId;
        this.date = date;
        this.section = section;
        this.coach = coach;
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
