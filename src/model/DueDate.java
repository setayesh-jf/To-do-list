package model;

import java.time.LocalDate;
import java.util.Objects;
public record DueDate(LocalDate value) {
    public DueDate {
        Objects.requireNonNull(value, "Due date is required.");
        if (value.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Due date must be today or later.");
    }
}
