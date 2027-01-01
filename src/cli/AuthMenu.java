package cli;

import model.User;
import service.AuthOperations;

import java.util.Optional;

public final class AuthMenu extends AbstractMenu {

    private final AuthOperations authService;

    public AuthMenu(ConsoleIO io, AuthOperations authService) {
        super(io);
        this.authService = authService;
    }

    public Optional<User> show() {

        while (true) {

            io.println("=== Welcome ===");
            io.println("1. Register");
            io.println("2. Login");
            io.println("3. Exit");

            int choice = io.readInt("Choose an option");

            switch (choice) {

                case 1 -> runSafely(this::register);

                case 2 -> {
                    try {
                        return Optional.of(login());
                    } catch (RuntimeException exception) {
                        io.println("Login failed: " + exception.getMessage());
                    }
                }

                case 3 -> {
                    return Optional.empty();
                }

                default -> io.println("Invalid selection.");
            }
        }
    }

    private void register() {

        io.println("=== Registration ===");

        String username = io.readLine("Username");
        String password = io.readLine("Password");

        authService.register(username, password);

        io.println("Registration successful.");
    }

    private User login() {

        io.println("=== Login ===");

        String username = io.readLine("Username");
        String password = io.readLine("Password");

        User user = authService.login(username, password);

        io.println("Login successful");

        return user;
    }
}