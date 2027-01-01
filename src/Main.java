import model.User;
import service.*;
import cli.*;

import repository.UserRepository;
import repository.TaskListRepository;
import repository.TaskRepository;

import repository.inmemory.InMemoryUserRepository;
import repository.inmemory.InMemoryTaskListRepository;
import repository.inmemory.InMemoryTaskRepository;

import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        ConsoleIO io = new ConsoleIO();

        // Create repository implementations
        UserRepository userRepository =
                new InMemoryUserRepository();

        TaskListRepository taskListRepository =
                new InMemoryTaskListRepository();

        TaskRepository taskRepository =
                new InMemoryTaskRepository();

        // Inject repositories into services
        AuthService authService =
                new AuthService(userRepository);

        TaskListService taskListService =
                new TaskListService(
                        taskListRepository,
                        taskRepository
                );

        TaskService taskService =
                new TaskService(
                        taskRepository,
                        taskListService
                );

        // Create CLI components
        AuthMenu authMenu =
                new AuthMenu(io, authService);

        MainMenu mainMenu =
                new MainMenu(io, taskListService, taskService);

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