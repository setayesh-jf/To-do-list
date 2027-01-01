package model;

import java.util.Objects;
import java.util.UUID;

public final class TaskList {

    private final String id = UUID.randomUUID().toString();
    private final String ownerId;
    private final ListName name;

    public TaskList(String ownerId, ListName name) {
        this.ownerId = Validation.requireText(ownerId, "Owner ID");
        this.name = Objects.requireNonNull(name);
    }

    public String getId() {
        return id;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ListName getName() {
        return name;
    }
}