package repository.inmemory;

import model.User;
import repository.UserRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class InMemoryUserRepository
        implements UserRepository {

    private final Map<String, User> usersByName = new HashMap<>();

    @Override
    public void save(User user) {
        Objects.requireNonNull(user, "User cannot be null");

        usersByName.put(
                user.getUsername().value(),
                user
        );
    }

    @Override
    public Optional<User> findByUsername(String username) {
        Objects.requireNonNull(username, "Username cannot be null");

        return Optional.ofNullable(usersByName.get(username));
    }
}