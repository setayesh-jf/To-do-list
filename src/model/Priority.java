package model;

public enum Priority {
    LOW, MEDIUM, HIGH;

    public static Priority fromEnglish(String value) {
        if (value == null) {
            throw new IllegalArgumentException(
                    "Priority must be Low, Medium, or High."
            );
        }

        return switch (value.trim().toLowerCase()) {
            case "low" -> LOW;
            case "medium" -> MEDIUM;
            case "high" -> HIGH;
            default -> throw new IllegalArgumentException(
                    "Priority must be Low, Medium, or High."
            );
        };
    }

    @Override
    public String toString() {
        return switch (this) {
            case LOW -> "Low";
            case MEDIUM -> "Medium";
            case HIGH -> "High";
        };
    }
}