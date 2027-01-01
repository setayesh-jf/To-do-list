package cli;

import model.TaskList;
import model.User;
import service.TaskListOperations;

import java.util.List;
import java.util.Optional;

public final class TaskListMenu extends AbstractMenu {

    private final TaskListOperations listService;
    private final ConsoleFormatter formatter = new ConsoleFormatter();

    public TaskListMenu(
            ConsoleIO io,
            TaskListOperations listService
    ) {
        super(io);
        this.listService = listService;
    }

    public void show(User user) {

        while (true) {

            int choice = chooseOption(
                    "Task List Management",
                    "Create Task List",
                    "View Task Lists",
                    "Delete Task List"
            );

            switch (choice) {

                case 1 -> runSafely(() -> createList(user));

                case 2 -> runSafely(() -> viewLists(user));

                case 3 -> runSafely(() -> deleteList(user));

                case 0 -> {
                    return;
                }

                default -> io.println("Invalid selection.");
            }
        }
    }

    private void createList(User user) {

        String name = io.readLine("List name");

        TaskList list = listService.createList(user, name);

        io.println("Task list created successfully.");
        io.println("List ID: " + list.getId());
    }

    private void viewLists(User user) {

        List<TaskList> lists = listService.getLists(user);

        if (lists.isEmpty()) {
            io.println("You have not created any task lists yet.");
            return;
        }

        io.println("=== My Task Lists ===");

        for (TaskList list : lists) {

            int pendingCount =
                    listService.getPendingTaskCount(user, list.getId());

            io.println(formatter.formatTaskList(list, pendingCount));
        }
    }

    private void deleteList(User user) {

        List<TaskList> lists = listService.getLists(user);

        Optional<TaskList> selected = pick(
                "Select a task list to delete.",
                lists,
                list -> list.getName().value()
        );

        if (selected.isEmpty()) {
            return;
        }

        TaskList list = selected.get();

        if (!io.confirm("Are you sure you want to delete this task list?")) {
            io.println("Deletion cancelled.");
            return;
        }

        listService.deleteEmptyList(user, list.getId());

        io.println("Task list deleted successfully.");
    }
}