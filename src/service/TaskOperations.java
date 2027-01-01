package service;

import model.Priority;
import model.Task;
import model.TaskStatus;
import model.User;

import java.time.LocalDate;
import java.util.List;

public interface TaskOperations {

    Task addTask(
            User user,
            String listId,
            String title,
            Priority priority,
            LocalDate dueDate
    );

    List<Task> getTasks(User user, String listId);

    void updateTask(
            User user,
            String taskId,
            String title,
            Priority priority,
            LocalDate dueDate
    );

    void changeTaskStatus(
            User user,
            String taskId,
            TaskStatus newStatus
    );

    void deleteTask(User user, String taskId);

    List<Task> getOverdueTasks(User user);
}