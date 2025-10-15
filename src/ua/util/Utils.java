package ua.util;

import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

public class Utils {


    public static void validateString(String value, String fieldName) {
        ValidationHelper.validateString(value, fieldName);
    }

    public static void validatePositive(int value, String fieldName) {
        ValidationHelper.validatePositive(value, fieldName);
    }

    public static void validateNotNull(Object value, String fieldName) {
        ValidationHelper.validateNotNull(value, fieldName);
    }


    public static String formatDateTime(LocalDateTime dateTime) {
        validateNotNull(dateTime, "Дата");
        return dateTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
    }

    public static boolean isValidName(String name) {
        try {
            validateString(name, "Ім'я");
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
