package cli;

import model.*;
import service.*;

import java.util.List;

public final class MainMenu extends AbstractMenu {

    private final TaskListOperations listService;
    private final TaskOperations taskService;

    private final TaskListMenu taskListMenu;
    private final TaskMenu taskMenu;

    public MainMenu(
            ConsoleIO io,
            TaskListOperations listService,
            TaskOperations taskService
    ) {
        super(io);

        this.listService = listService;
        this.taskService = taskService;

        this.taskListMenu =
                new TaskListMenu(io, listService);

        this.taskMenu =
                new TaskMenu(io, taskService, listService);
    }

    public void show(User user) {

        while (true) {

            int choice = chooseOption(
                    "Main Menu",
                    "Manage Task Lists",
                    "Manage Tasks",
                    "View Overdue Tasks",
                    "Logout"
            );

            switch (choice) {

                case 1 -> taskListMenu.show(user);

                case 2 -> taskMenu.show(user);

                case 3 -> runSafely(() -> showOverdueTasks(user));

                case 4 -> {
                    io.println("You have logged out successfully.");
                    return;
                }

                case 0 -> io.println(
                        "Please choose Logout to leave your account."
                );

                default -> io.println("Invalid selection.");
            }
        }
    }

    private void showOverdueTasks(User user) {

        List<Task> overdueTasks =
                taskService.getOverdueTasks(user);

        if (overdueTasks.isEmpty()) {
            io.println("You have no overdue tasks.");
            return;
        }

        io.println("=== Overdue Tasks ===");

        for (Task task : overdueTasks) {

            TaskList list =
                    listService.findOwnedList(user, task.getListId());

            io.println("--------------------");
            io.println("Task ID: " + task.getId());
            io.println("Title: " + task.getTitle());
            io.println("Task List: " + list.getName().value());
            io.println("Due Date: " + task.getDueDate());
            io.println("Priority: " + task.getPriority());
            io.println("Status: " + task.getStatus());
        }
    }
}