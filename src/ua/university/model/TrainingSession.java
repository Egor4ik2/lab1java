package ua.university.model;

import ua.util.Utils;
import java.time.LocalDateTime;
import java.util.Objects;

public class TrainingSession {
    private LocalDateTime sessionDateTime;
    private int duration; // хвилини
    protected Team team;  // protected — видно у підкласах

    public TrainingSession(LocalDateTime sessionDateTime, int duration, Team team) {
        Utils.validateNotNull(sessionDateTime, "Дата тренування");
        Utils.validatePositive(duration, "Тривалість");
        Utils.validateNotNull(team, "Команда");
        this.sessionDateTime = sessionDateTime;
        this.duration = duration;
        this.team = team;
    }

    public static TrainingSession of(LocalDateTime date, int duration, Team team) {
        return new TrainingSession(date, duration, team);
    }

    @Override
    public String toString() {
        return String.format("Тренування %s (%d хв.) команди %s",
                Utils.formatDateTime(sessionDateTime), duration, team.name());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TrainingSession session)) return false;
        return duration == session.duration && Objects.equals(sessionDateTime, session.sessionDateTime)
                && Objects.equals(team, session.team);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sessionDateTime, duration, team);
    }
}
