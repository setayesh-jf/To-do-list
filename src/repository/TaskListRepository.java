package repository;

import model.TaskList;

import java.util.List;
import java.util.Optional;

public interface TaskListRepository {

    /**
     * Saves a task list.
     * If a task list with the same ID already exists,
     * its stored data is updated.
     *
     * @param taskList the task list to save
     * @throws NullPointerException if taskList is null
     * @throws RepositoryException if a data access error occurs
     */
    void save(TaskList taskList);

    /**
     * Finds a task list by its ID.
     *
     * @param id the task list ID
     * @return Optional containing the task list if found,
     *         or Optional.empty() if no task list exists
     * @throws NullPointerException if id is null
     * @throws RepositoryException if a data access error occurs
     */
    Optional<TaskList> findById(String id);

    /**
     * Finds all task lists belonging to a specific user.
     *
     * @param ownerId the owner's user ID
     * @return task lists sorted by name;
     *         an empty list if no task lists exist
     * @throws NullPointerException if ownerId is null
     * @throws RepositoryException if a data access error occurs
     */
    List<TaskList> findByOwnerId(String ownerId);

    /**
     * Deletes a task list by its ID.
     * Does nothing if no task list with the given ID exists.
     *
     * @param id the ID of the task list to delete
     * @throws NullPointerException if id is null
     * @throws RepositoryException if a data access error occurs
     */
    void deleteById(String id);
}