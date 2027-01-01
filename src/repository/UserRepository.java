package repository;

import model.User;

import java.util.Optional;

public interface UserRepository {

    /**
     * Saves a user.
     *
     * @param user the user to save
     * @throws NullPointerException if user is null
     * @throws RepositoryException if a data access error occurs
     */
    void save(User user);

    /**
     * Finds a user by username.
     *
     * @param username the normalized username to search for
     * @return Optional containing the user if found,
     *         or Optional.empty() if no user exists
     * @throws NullPointerException if username is null
     * @throws RepositoryException if a data access error occurs
     */
    Optional<User> findByUsername(String username);
}