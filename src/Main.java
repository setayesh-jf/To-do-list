

import model.User;
import service.*;
import cli.*;

import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        ConsoleIO io = new ConsoleIO();

        InMemoryStore store = new InMemoryStore();

        AuthService authService =
                new AuthService(store);

        TaskListService listService =
                new TaskListService(store);

        TaskService taskService =
                new TaskService(store, listService);

        AuthMenu authMenu =
                new AuthMenu(io, authService);

        MainMenu mainMenu =
                new MainMenu(io, listService, taskService);

        io.println("Welcome to the Task Management System.");

        while (true) {

            Optional<User> user = authMenu.show();

            if (user.isEmpty()) {
                io.println("Application closed.");
                break;
            }

            mainMenu.show(user.get());
        }
    }
}