package service;

import model.*;

import java.util.*;

public final class InMemoryStore {

    private final Map<String, User> users = new HashMap<>();
    private final Map<String, User> usersByName = new HashMap<>();
    private final Map<String, TaskList> lists = new HashMap<>();
    private final Map<String, Task> tasks = new HashMap<>();

    public void saveUser(User user) {
        Objects.requireNonNull(user);

        users.put(user.getId(), user);
        usersByName.put(user.getUsername().value(), user);
    }

    public User findUserByUsername(String name) {
        return usersByName.get(name);
    }

    public void saveList(TaskList list) {
        Objects.requireNonNull(list);
        lists.put(list.getId(), list);
    }

    public TaskList findList(String id) {
        return lists.get(id);
    }

    public void deleteList(String id) {
        lists.remove(id);
    }

    public void saveTask(Task task) {
        Objects.requireNonNull(task);

        TaskList list = lists.get(task.getListId());

        if (list == null) {
            throw new IllegalArgumentException("Task list not found");
        }

        if (tasks.containsKey(task.getId())) {
            throw new IllegalArgumentException("Task already exists.");
        }

        list.addTask(task);
        tasks.put(task.getId(), task);
    }

    public Task findTask(String id) {
        return tasks.get(id);
    }

    public void deleteTask(String id) {
        Task task = tasks.get(id);

        if (task != null) {
            TaskList list = lists.get(task.getListId());

            if (list != null) {
                list.removeTask(id);
            }

            tasks.remove(id);
        }
    }

    public List<TaskList> listsFor(String ownerId) {
        return lists.values().stream()
                .filter(list -> list.getOwnerId().equals(ownerId))
                .sorted(Comparator.comparing(
                        list -> list.getName().value()
                ))
                .toList();
    }

    public List<Task> tasksFor(String listId) {
        return tasks.values().stream()
                .filter(task -> task.getListId().equals(listId))
                .toList();
    }

    public List<Task> allTasksFor(String ownerId) {

        Set<String> listIds = new HashSet<>();

        for (TaskList list : listsFor(ownerId)) {
            listIds.add(list.getId());
        }

        return tasks.values().stream()
                .filter(task -> listIds.contains(task.getListId()))
                .toList();
    }
}