package model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;
public final class Task {
    private final String id = UUID.randomUUID().toString();
    private final String listId;
    private TaskTitle title;
    private Priority priority;
    private DueDate dueDate;
    private TaskStatus status = TaskStatus.PENDING;
    public Task(String listId, TaskTitle title, Priority priority, DueDate dueDate) {
        this.listId = Validation.requireText(listId, "List ID");
        this.title = Objects.requireNonNull(title);
        this.priority = Objects.requireNonNull(priority);
        this.dueDate = dueDate;
    }
    public void update(String newTitle, Priority newPriority, LocalDate newDueDate) {
        if (status == TaskStatus.COMPLETED) throw new IllegalStateException("Only pending tasks can be edited.");
        TaskTitle validTitle = new TaskTitle(newTitle);
        Objects.requireNonNull(newPriority);
        DueDate validDueDate = newDueDate == null ? null : new DueDate(newDueDate);
        title = validTitle; priority = newPriority; dueDate = validDueDate;
    }
    public void changeStatus(TaskStatus newStatus) {
        Objects.requireNonNull(newStatus);
        if (status == newStatus) throw new IllegalArgumentException("Task already has this status.");
        status = newStatus;
    }
    public boolean isOverdue(LocalDate today) {
        return status == TaskStatus.PENDING && dueDate != null && dueDate.value().isBefore(today);
    }
    public String getId() { return id; }
    public String getListId() { return listId; }
    public String getTitle() { return title.value(); }
    public Priority getPriority() { return priority; }
    public LocalDate getDueDate() { return dueDate == null ? null : dueDate.value(); }
    public TaskStatus getStatus() { return status; }
}