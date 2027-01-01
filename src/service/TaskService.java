package service;

import model.DueDate;
import model.Priority;
import model.Task;
import model.TaskList;
import model.TaskStatus;
import model.TaskTitle;
import model.User;
import repository.TaskRepository;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public final class TaskService implements TaskOperations {

    private final TaskRepository taskRepository;
    private final TaskListAccess listService;

    public TaskService(
            TaskRepository taskRepository,
            TaskListAccess listService
    ) {
        this.taskRepository =
                Objects.requireNonNull(taskRepository);

        this.listService =
                Objects.requireNonNull(listService);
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

        taskRepository.save(task);

        return task;
    }

    // Story 8: View Tasks
    public List<Task> getTasks(User user, String listId) {

        listService.findOwnedList(user, listId);

        return taskRepository.findByListId(listId);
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
        taskRepository.save(task);
    }

    // Story 10: Change Task Status
    public void changeTaskStatus(
            User user,
            String taskId,
            TaskStatus newStatus
    ) {
        Task task = findOwnedTask(user, taskId);

        task.changeStatus(newStatus);
        taskRepository.save(task);
    }

    // Story 11: Delete Task
    public void deleteTask(User user, String taskId) {

        findOwnedTask(user, taskId);

        taskRepository.deleteById(taskId);
    }

    // Story 12: Get Overdue Tasks
    public List<Task> getOverdueTasks(User user) {

        Objects.requireNonNull(user);

        List<String> listIds = listService.getLists(user)
                .stream()
                .map(TaskList::getId)
                .toList();

        return taskRepository.findByListIds(listIds)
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

        Task task = taskRepository
                .findById(id)
                .orElse(null);

        if (task == null) {
            throw new IllegalArgumentException("Item not found.");
        }

        listService.findOwnedList(user, task.getListId());

        return task;
    }
}