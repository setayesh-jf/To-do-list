package service;

import model.ListName;
import model.TaskList;
import model.TaskStatus;
import model.User;
import repository.TaskListRepository;
import repository.TaskRepository;

import java.util.List;
import java.util.Objects;

public final class TaskListService implements TaskListAccess, TaskListOperations {

    private final TaskListRepository taskListRepository;
    private final TaskRepository taskRepository;

    public TaskListService(
            TaskListRepository taskListRepository,
            TaskRepository taskRepository
    ) {
        this.taskListRepository =
                Objects.requireNonNull(taskListRepository);

        this.taskRepository =
                Objects.requireNonNull(taskRepository);
    }

    // Story 4: Create List
    public TaskList createList(User user, String name) {

        Objects.requireNonNull(user);

        ListName listName = new ListName(name);

        boolean duplicate = taskListRepository
                .findByOwnerId(user.getId())
                .stream()
                .anyMatch(list ->
                        list.getName().equals(listName)
                );

        if (duplicate) {
            throw new IllegalArgumentException(
                    "A task list with this name already exists."
            );
        }

        TaskList list = new TaskList(user.getId(), listName);

        taskListRepository.save(list);

        return list;
    }

    // Story 5: View Lists
    public List<TaskList> getLists(User user) {

        Objects.requireNonNull(user);

        return taskListRepository.findByOwnerId(user.getId());
    }

    // Story 6: Delete Empty List
    public void deleteEmptyList(User user, String id) {

        findOwnedList(user, id);

        boolean hasTasks = !taskRepository
                .findByListId(id)
                .isEmpty();

        if (hasTasks) {
            throw new IllegalStateException(
                    "Only empty task lists can be deleted."
            );
        }

        taskListRepository.deleteById(id);
    }

    public TaskList findOwnedList(User user, String id) {

        Objects.requireNonNull(user);

        TaskList list = taskListRepository
                .findById(id)
                .orElse(null);

        if (list == null ||
                !list.getOwnerId().equals(user.getId())) {

            throw new IllegalArgumentException("Item not found");
        }

        return list;
    }

    // Story 5: Count Pending Tasks
    public int getPendingTaskCount(User user, String listId) {

        findOwnedList(user, listId);

        return (int) taskRepository.findByListId(listId)
                .stream()
                .filter(task ->
                        task.getStatus() == TaskStatus.PENDING
                )
                .count();
    }
}