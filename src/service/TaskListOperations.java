package service;

import model.TaskList;
import model.User;

import java.util.List;

public interface TaskListOperations extends TaskListAccess {

    TaskList createList(User user, String name);

    void deleteEmptyList(User user, String id);

    int getPendingTaskCount(User user, String listId);
}