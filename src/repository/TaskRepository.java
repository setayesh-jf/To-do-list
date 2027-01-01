package repository;

import model.Task;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface TaskRepository {

    /**
     * Saves a task.
     * If a task with the same ID already exists,
     * its stored data is updated.
     *
     * @param task the task to save
     * @throws NullPointerException if task is null
     * @throws RepositoryException if a data access error occurs
     */
    void save(Task task);

    /**
     * Finds a task by its ID.
     *
     * @param id the task ID
     * @return Optional containing the task if found,
     *         or Optional.empty() if no task exists
     * @throws NullPointerException if id is null
     * @throws RepositoryException if a data access error occurs
     */
    Optional<Task> findById(String id);

    /**
     * Finds all tasks belonging to a specific task list.
     *
     * @param listId the task list ID
     * @return all matching tasks, or an empty list if none exist
     * @throws NullPointerException if listId is null
     * @throws RepositoryException if a data access error occurs
     */
    List<Task> findByListId(String listId);

    /**
     * Finds all tasks belonging to the specified task lists.
     *
     * @param listIds the IDs of the task lists
     * @return all matching tasks, or an empty list if none exist
     * @throws NullPointerException if listIds is null
     * @throws RepositoryException if a data access error occurs
     */
    List<Task> findByListIds(Collection<String> listIds);

    /**
     * Deletes a task by its ID.
     * Does nothing if no task with the given ID exists.
     *
     * @param id the task ID
     * @throws NullPointerException if id is null
     * @throws RepositoryException if a data access error occurs
     */
    void deleteById(String id);
}