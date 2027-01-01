package cli;



import java.util.List;
import java.util.stream.Collectors;

import model.User;
import model.TaskList;
import model.Task;

public class ConsoleFormatter {

    /**
     * Formats user information.
     */
    public String formatUser(User user) {
        return "Username: " + user.getUsername().value();
    }

    /**
     * Formats a task list.
     */
    public String formatTaskList(TaskList list, int pendingCount) {
        return "List ID: " + list.getId()
                + " | Name: " + list.getName().value()
                + " | Pending tasks: " + pendingCount;
    }
    /**
     * Formats task information.
     */
    public String formatTask(Task task) {
        String dueDate = task.getDueDate() == null
                ? "No due date"
                : task.getDueDate().toString();

        return "Task ID: " + task.getId()
                + " | Title: " + task.getTitle()
                + " | Priority: " + task.getPriority()
                + " | Due date: " + dueDate
                + " | Status: " + task.getStatus();
    }

    /**
     * Formats a list of tasks.
     */
    public String formatTasks(List<Task> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return "No tasks found in this list.";
        }

        return tasks.stream()
                .map(this::formatTask)
                .collect(Collectors.joining("\n"));
    }
}