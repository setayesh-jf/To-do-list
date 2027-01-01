package model;

import java.util.*;
public final class TaskList {
    private final String id = UUID.randomUUID().toString();
    private final String ownerId;
    private final ListName name;
    private final List<Task> tasks = new ArrayList<>();
    public TaskList(String ownerId, ListName name) {
        this.ownerId = Validation.requireText(ownerId, "Owner ID");
        this.name = Objects.requireNonNull(name);
    }
    public void addTask(Task task) {
        Objects.requireNonNull(task);
        if (!id.equals(task.getListId())) throw new IllegalArgumentException("Task does not belong to this list.");
        tasks.add(task);
    }
    public void removeTask(String taskId) { tasks.removeIf(task -> task.getId().equals(taskId)); }
    public int countPendingTasks() { return (int) tasks.stream().filter(t -> t.getStatus() == TaskStatus.PENDING).count(); }
    public boolean isEmpty() { return tasks.isEmpty(); }
    public String getId() { return id; }
    public String getOwnerId() { return ownerId; }
    public ListName getName() { return name; }
    public List<Task> getTasks() { return Collections.unmodifiableList(tasks); }
}
