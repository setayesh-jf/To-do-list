package model;

import java.util.Objects;
import java.util.UUID;

public final class User {

    private final String id;
    private final Username username;
    private final PasswordHash passwordHash;

    public User(
            Username username,
            PasswordHash passwordHash
    ) {
        this.id = UUID.randomUUID().toString();

        this.username = Objects.requireNonNull(username);

        this.passwordHash =
                Objects.requireNonNull(passwordHash);
    }

    public String getId() {
        return id;
    }

    public Username getUsername() {
        return username;
    }

    public PasswordHash getPasswordHash() {
        return passwordHash;
    }
}