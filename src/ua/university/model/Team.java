package ua.university.model;

import java.util.List;

public record Team(String name, String sport, List<Player> players) {
    public Team {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Назва команди не може бути порожньою");
        if (sport == null || sport.isBlank())
            throw new IllegalArgumentException("Вид спорту не може бути порожнім");
        if (players == null || players.isEmpty())
            throw new IllegalArgumentException("Список гравців не може бути порожнім");
    }

    public static Team of(String name, String sport, List<Player> players) {
        return new Team(name, sport, players);
    }
}
