package service;

import model.*;

import java.util.Objects;

public final class AuthService {

    private final InMemoryStore store;

    public AuthService(InMemoryStore store) {
        this.store = Objects.requireNonNull(store);
    }

    public User register(String usernameInput, String password) {

        Username username = new Username(usernameInput);

        if (store.findUserByUsername(username.value()) != null) {
            throw new IllegalArgumentException(
                    "This username is already registered"
            );
        }

        PasswordHash passwordHash =
                PasswordHash.fromPlainText(password);

        User user = new User(username, passwordHash);

        store.saveUser(user);

        return user;
    }

    public User login(String usernameInput, String password) {

        String normalizedUsername =
                usernameInput == null ? "" : usernameInput.trim();

        User user =
                store.findUserByUsername(normalizedUsername);

        if (user == null ||
                !user.getPasswordHash().matches(password)) {

            throw new IllegalArgumentException(
                    "Invalid username or password."
            );
        }

        return user;
    }
}