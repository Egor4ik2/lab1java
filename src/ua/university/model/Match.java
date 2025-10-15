package ua.university.model;

import ua.util.Utils;
import java.time.LocalDateTime;
import java.util.Objects;

public class Match {
    private Team homeTeam;
    private Team awayTeam;
    private LocalDateTime matchDateTime;
    private String score;

    public Match(Team homeTeam, Team awayTeam, LocalDateTime matchDateTime, String score) {
        Utils.validateNotNull(homeTeam, "Домашня команда");
        Utils.validateNotNull(awayTeam, "Гостьова команда");
        Utils.validateNotNull(matchDateTime, "Дата матчу");
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.matchDateTime = matchDateTime;
        this.score = score == null ? "0-0" : score;
    }

    public static Match of(Team home, Team away, LocalDateTime date, String score) {
        return new Match(home, away, date, score);
    }

    @Override
    public String toString() {
        return String.format("%s vs %s (%s) — %s",
                homeTeam.name(), awayTeam.name(),
                Utils.formatDateTime(matchDateTime), score);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Match match)) return false;
        return Objects.equals(homeTeam, match.homeTeam)
                && Objects.equals(awayTeam, match.awayTeam)
                && Objects.equals(matchDateTime, match.matchDateTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(homeTeam, awayTeam, matchDateTime);
    }
}
