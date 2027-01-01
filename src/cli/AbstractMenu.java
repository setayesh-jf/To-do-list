package cli;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public abstract class AbstractMenu {

    protected final ConsoleIO io;

    protected AbstractMenu(ConsoleIO io) {
        this.io = io;
    }

    protected int chooseOption(String title, String... options) {

        io.println("\n=== " + title + " ===");

        for (int i = 0; i < options.length; i++) {
            io.println((i + 1) + ". " + options[i]);
        }

        io.println("0.Back");

        return io.readInt("Choose an option");
    }

    protected void runSafely(Runnable action) {
        try {
            action.run();
        } catch (RuntimeException exception) {
            io.println("Error: " + exception.getMessage());
        }
    }

    protected <T> Optional<T> pick(
            String title,
            List<T> items,
            Function<T, String> formatter) {

        io.println("\n=== " + title + " ===");

        if (items.isEmpty()) {
            io.println("No items found.");
            return Optional.empty();
        }

        for (int i = 0; i < items.size(); i++) {
            io.println((i + 1) + ". " + formatter.apply(items.get(i)));
        }

        io.println("0. Cancel");

        int choice = io.readInt("Choose an option");

        if (choice == 0) {
            return Optional.empty();
        }

        if (choice < 1 || choice > items.size()) {
            io.println("Invalid selection.");
            return Optional.empty();
        }

        return Optional.of(items.get(choice - 1));
    }
}