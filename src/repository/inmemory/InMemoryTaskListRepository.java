package repository.inmemory;

import model.TaskList;
import repository.TaskListRepository;

import java.util.*;

public final class InMemoryTaskListRepository
        implements TaskListRepository {

    private final Map<String, TaskList> lists = new HashMap<>();

    @Override
    public void save(TaskList taskList) {
        Objects.requireNonNull(taskList, "Task list cannot be null");

        lists.put(taskList.getId(), taskList);
    }

    @Override
    public Optional<TaskList> findById(String id) {
        Objects.requireNonNull(id, "Task list ID cannot be null");

        return Optional.ofNullable(lists.get(id));
    }

    @Override
    public List<TaskList> findByOwnerId(String ownerId) {
        Objects.requireNonNull(ownerId, "Owner ID cannot be null");

        return lists.values().stream()
                .filter(list -> list.getOwnerId().equals(ownerId))
                .sorted(Comparator.comparing(
                        list -> list.getName().value()
                ))
                .toList();
    }

    @Override
    public void deleteById(String id) {
        Objects.requireNonNull(id, "Task list ID cannot be null");

        lists.remove(id);
    }
}