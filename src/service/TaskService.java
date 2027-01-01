package service;

import model.*;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public final class TaskService {

    private final InMemoryStore store;
    private final TaskListService listService;

    public TaskService(
            InMemoryStore store,
            TaskListService listService
    ) {
        this.store = Objects.requireNonNull(store);
        this.listService = Objects.requireNonNull(listService);
    }

    // Story 7: Add Task
    public Task addTask(
            User user,
            String listId,
            String title,
            Priority priority,
            LocalDate dueDate
    ) {
        TaskList list = listService.findOwnedList(user, listId);

        Task task = new Task(
                list.getId(),
                new TaskTitle(title),
                priority,
                dueDate == null ? null : new DueDate(dueDate)
        );

        store.saveTask(task);

        return task;
    }

    // Story 8: View Tasks
    public List<Task> getTasks(User user, String listId) {

        listService.findOwnedList(user, listId);

        return store.tasksFor(listId);
    }

    // Story 9: Update Task
    public void updateTask(
            User user,
            String taskId,
            String title,
            Priority priority,
            LocalDate dueDate
    ) {
        Task task = findOwnedTask(user, taskId);

        task.update(title, priority, dueDate);
    }

    // Story 10: Change Task Status
    public void changeTaskStatus(
            User user,
            String taskId,
            TaskStatus newStatus
    ) {
        Task task = findOwnedTask(user, taskId);

        task.changeStatus(newStatus);
    }

    // Story 11: Delete Task
    public void deleteTask(User user, String taskId) {

        findOwnedTask(user, taskId);

        store.deleteTask(taskId);
    }

    // Story 12: Get Overdue Tasks
    public List<Task> getOverdueTasks(User user) {

        Objects.requireNonNull(user);

        return store.allTasksFor(user.getId())
                .stream()
                .filter(task -> task.isOverdue(LocalDate.now()))
                .sorted(
                        Comparator.comparing(Task::getDueDate)
                                .thenComparing(Task::getId)
                )
                .toList();
    }

    private Task findOwnedTask(User user, String id) {

        Objects.requireNonNull(user);

        Task task = store.findTask(id);

        if (task == null) {
            throw new IllegalArgumentException("Item not found.");
        }

        listService.findOwnedList(user, task.getListId());

        return task;
    }
}