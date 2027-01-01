package service;

import model.*;
import repository.UserRepository;

public final class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(String usernameInput, String password) {

        Username username = new Username(usernameInput);

        if (userRepository.findByUsername(username.value()).isPresent()) {
            throw new IllegalArgumentException(
                    "This username is already registered"
            );
        }

        PasswordHash passwordHash =
                PasswordHash.fromPlainText(password);

        User user = new User(username, passwordHash);

        userRepository.save(user);

        return user;
    }

    public User login(String usernameInput, String password) {

        String normalizedUsername =
                usernameInput == null ? "" : usernameInput.trim();

        User user = userRepository
                .findByUsername(normalizedUsername)
                .orElse(null);

        if (user == null ||
                !user.getPasswordHash().matches(password)) {

            throw new IllegalArgumentException(
                    "Invalid username or password."
            );
        }

        return user;
    }
}