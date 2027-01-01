package repository.inmemory;

import model.Task;
import repository.TaskRepository;

import java.util.*;

public final class InMemoryTaskRepository
        implements TaskRepository {

    private final Map<String, Task> tasks = new HashMap<>();

    @Override
    public void save(Task task) {
        Objects.requireNonNull(task, "Task cannot be null");

        tasks.put(task.getId(), task);
    }

    @Override
    public Optional<Task> findById(String id) {
        Objects.requireNonNull(id, "Task ID cannot be null");

        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public List<Task> findByListId(String listId) {
        Objects.requireNonNull(listId, "List ID cannot be null");

        return tasks.values().stream()
                .filter(task -> task.getListId().equals(listId))
                .toList();
    }

    @Override
    public List<Task> findByListIds(Collection<String> listIds) {
        Objects.requireNonNull(listIds, "List IDs cannot be null");

        Set<String> ids = new HashSet<>(listIds);

        return tasks.values().stream()
                .filter(task -> ids.contains(task.getListId()))
                .toList();
    }

    @Override
    public void deleteById(String id) {
        Objects.requireNonNull(id, "Task ID cannot be null");

        tasks.remove(id);
    }
}