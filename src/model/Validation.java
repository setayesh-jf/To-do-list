package model;

import java.util.Objects;

public final class Validation {

    private Validation() {
    }

    public static String requireText(
            String value,
            String fieldName
    ) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    fieldName + " must not be blank."
            );
        }

        return value.trim();
    }

    public static String requireMaxLength(
            String value,
            int maxLength,
            String fieldName
    ) {
        Objects.requireNonNull(value, fieldName + " is required.");

        if (value.length() > maxLength) {
            throw new IllegalArgumentException(
                    fieldName + " must not exceed "
                            + maxLength + " characters."
            );
        }

        return value;
    }
}