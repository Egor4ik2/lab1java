package ua.university.model;

import ua.util.Utils;
import java.util.Objects;

public class Player {
    private String firstName;
    private String lastName;
    private PlayerPosition position;
    private int number;

    public Player(String firstName, String lastName, PlayerPosition position, int number) {
        Utils.validateString(firstName, "Ім’я гравця");
        Utils.validateString(lastName, "Прізвище гравця");
        Utils.validateNotNull(position, "Позиція");
        Utils.validatePositive(number, "Номер");
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.number = number;
    }

    public static Player of(String firstName, String lastName, PlayerPosition position, int number) {
        return new Player(firstName, lastName, position, number);
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }
    public PlayerPosition getPosition() { return position; }
    public int getNumber() { return number; }

    public void setNumber(int number) {
        Utils.validatePositive(number, "Номер");
        this.number = number;
    }

    @Override
    public String toString() {
        return String.format("%s %s (%s, #%d)", firstName, lastName, position, number);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Player player)) return false;
        return number == player.number &&
                Objects.equals(firstName, player.firstName) &&
                Objects.equals(lastName, player.lastName) &&
                position == player.position;
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, position, number);
    }
}
