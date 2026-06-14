package util;

public class InputValidator {

    public static boolean isEmpty(String input) {

        return input == null ||
                input.trim().isEmpty();
    }
}