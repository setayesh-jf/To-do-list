package service;

import model.*;

import java.util.List;
import java.util.Objects;

public final class TaskListService {

    private final InMemoryStore store;

    public TaskListService(InMemoryStore store) {
        this.store = Objects.requireNonNull(store);
    }

    public TaskList createList(User user, String name) {

        Objects.requireNonNull(user);

        ListName listName = new ListName(name);

        boolean duplicate = store.listsFor(user.getId())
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

        store.saveList(list);

        return list;
    }

    public List<TaskList> getLists(User user) {
        Objects.requireNonNull(user);

        return store.listsFor(user.getId());
    }

    public void deleteEmptyList(User user, String id) {

        TaskList list = findOwnedList(user, id);

        if (!list.isEmpty()) {
            throw new IllegalStateException(
                    "Only empty task lists can be deleted."
            );
        }

        store.deleteList(id);
    }

    public TaskList findOwnedList(User user, String id) {

        Objects.requireNonNull(user);

        TaskList list = store.findList(id);

        if (list == null ||
                !list.getOwnerId().equals(user.getId())) {

            throw new IllegalArgumentException("Item not found");
        }

        return list;
    }
}