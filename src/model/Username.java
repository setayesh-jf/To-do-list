package model;

import java.util.Objects;
public record Username(String value) {
    public Username {
        value = Objects.requireNonNull(value, "Username is required.").trim();
        if (value.isEmpty()) throw new IllegalArgumentException("Username is required.");
    }
}
