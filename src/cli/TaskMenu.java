package cli;

import model.*;
import service.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public final class TaskMenu extends AbstractMenu {

    private final TaskOperations taskService;
    private final TaskListOperations listService;

    private final ConsoleFormatter formatter = new ConsoleFormatter();

    public TaskMenu(
            ConsoleIO io,
            TaskOperations taskService,
            TaskListOperations listService
    ) {
        super(io);
        this.taskService = taskService;
        this.listService = listService;
    }

    public void show(User user) {

        List<TaskList> lists = listService.getLists(user);

        Optional<TaskList> selected = pick(
                "Select a task list",
                lists,
                list -> list.getName().value()
        );

        if (selected.isEmpty()) {
            return;
        }

        TaskList list = selected.get();

        while (true) {

            int choice = chooseOption(
                    "Task Management: " + list.getName().value(),
                    "Add Task",
                    "View Tasks",
                    "Update Task",
                    "Change Task Status",
                    "Delete Task"
            );

            switch (choice) {

                case 1 -> runSafely(() -> addTask(user, list));

                case 2 -> runSafely(() -> viewTasks(user, list));

                case 3 -> runSafely(() -> updateTask(user, list));

                case 4 -> runSafely(() -> changeStatus(user, list));

                case 5 -> runSafely(() -> deleteTask(user, list));

                case 0 -> {
                    return;
                }

                default -> io.println("Invalid selection");
            }
        }
    }

    private void addTask(User user, TaskList list) {

        io.println("=== Add Task ===");

        String title = io.readLine("Task title");

        Priority priority = readPriority();

        LocalDate dueDate = readDueDate();

        taskService.addTask(
                user,
                list.getId(),
                title,
                priority,
                dueDate
        );

        io.println("Task added successfully");
    }

    private void viewTasks(User user, TaskList list) {

        List<Task> tasks =
                taskService.getTasks(user, list.getId());

        if (tasks.isEmpty()) {
            io.println("There are no tasks in this list yet.");
            return;
        }

        io.println("=== Tasks in This List ===");

        for (Task task : tasks) {
            io.println(formatter.formatTask(task));
        }
    }

    private void updateTask(User user, TaskList list) {

        Optional<Task> selected = selectTask(user, list);

        if (selected.isEmpty()) {
            return;
        }

        Task task = selected.get();

        String title = io.readLine("New title");

        Priority priority = readPriority();

        LocalDate dueDate = readDueDate();

        taskService.updateTask(
                user,
                task.getId(),
                title,
                priority,
                dueDate
        );

        io.println("Task updated successfully.");
    }

    private void changeStatus(User user, TaskList list) {

        Optional<Task> selected = selectTask(user, list);

        if (selected.isEmpty()) {
            return;
        }

        Task task = selected.get();

        io.println("Current status: " + task.getStatus());

        io.println("1. Completed");
        io.println("2. Pending");

        int choice = io.readInt("New status");

        TaskStatus newStatus;

        if (choice == 1) {
            newStatus = TaskStatus.COMPLETED;
        } else if (choice == 2) {
            newStatus = TaskStatus.PENDING;
        } else {
            io.println("Invalid selection.");
            return;
        }

        taskService.changeTaskStatus(
                user,
                task.getId(),
                newStatus
        );

        io.println("Task status updated successfully.");
    }

    private void deleteTask(User user, TaskList list) {

        Optional<Task> selected = selectTask(user, list);

        if (selected.isEmpty()) {
            return;
        }

        Task task = selected.get();

        if (!io.confirm("Are you sure you want to delete this task?")) {
            io.println("Task deletion cancelled.");
            return;
        }

        taskService.deleteTask(user, task.getId());

        io.println("Task deleted successfully.");
    }

    private Optional<Task> selectTask(
            User user,
            TaskList list
    ) {
        List<Task> tasks =
                taskService.getTasks(user, list.getId());

        return pick(
                "Select a task",
                tasks,
                task -> task.getTitle()
                        + " - "
                        + task.getStatus()
        );
    }

    private Priority readPriority() {

        io.println("Priority:");
        io.println("1. Low");
        io.println("2. Medium");
        io.println("3. High");

        int choice = io.readInt("Choose priority");

        return switch (choice) {
            case 1 -> Priority.LOW;
            case 2 -> Priority.MEDIUM;
            case 3 -> Priority.HIGH;
            default -> throw new IllegalArgumentException(
                    "Invalid priority selection."
            );
        };
    }

    private LocalDate readDueDate() {

        String input = io.readLine(
                "Due date (YYYY-MM-DD, blank for no due date)"
        );

        if (input.isBlank()) {
            return null;
        }

        try {
            return LocalDate.parse(input.trim());
        } catch (java.time.format.DateTimeParseException exception) {
            throw new IllegalArgumentException(
                    "Invalid date format. Example: 2027-05-20"
            );
        }
    }
}