package model;

import java.util.Objects;
public record TaskTitle(String value) {
    public TaskTitle {
        value = Objects.requireNonNull(value, "Task title is required.").trim();
        if (value.isEmpty() || value.length() > 80)
            throw new IllegalArgumentException("Task title must be between 1 and 80 characters.");
    }
}
