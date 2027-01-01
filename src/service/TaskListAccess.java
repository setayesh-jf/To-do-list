package service;

import model.TaskList;
import model.User;

import java.util.List;

public interface TaskListAccess {

    TaskList findOwnedList(User user, String id);

    List<TaskList> getLists(User user);
}