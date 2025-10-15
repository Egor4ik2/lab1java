package ua.university;

import ua.university.model.*;
import ua.util.Utils;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            Player p1 = Player.of("Іван", "Петренко", PlayerPosition.FORWARD, 9);
            Player p2 = Player.of("Олег", "Сидоренко", PlayerPosition.DEFENDER, 5);

            Team teamA = Team.of("Чемпіони", "Футбол", List.of(p1, p2));
            Team teamB = Team.of("Блискавки", "Футбол", List.of(p2));

            Coach coach = new Coach("Сергій", "Іваненко", CoachRole.HEAD_COACH);

            Match match = Match.of(teamA, teamB, LocalDateTime.now(), "2-1");
            TrainingSession training = TrainingSession.of(LocalDateTime.now().plusDays(1), 90, teamA);

            System.out.println("=== Демонстрація ===");
            System.out.println(p1);
            System.out.println(coach);
            System.out.println(match);
            System.out.println(training);

            System.out.println("\n=== Валідація ===");
            System.out.println("Ім’я 'Петро' валідне? " + Utils.isValidName("Петро"));
            System.out.println("Ім’я '' валідне? " + Utils.isValidName(""));


            System.out.println("\n=== Невдале створення ===");
            Player bad = new Player("", "Безіменний", PlayerPosition.MIDFIELDER, -3);

        } catch (Exception e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}
