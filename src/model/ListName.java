package model;

import java.util.Objects;

public record ListName(String value) {

    public ListName {
        Objects.requireNonNull(value);

        value = value.trim();

        if (value.isEmpty() || value.length() > 40) {
            throw new IllegalArgumentException(
                    "List name must be between 1 and 40 characters."
            );
        }
    }
}