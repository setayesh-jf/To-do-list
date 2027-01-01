package service;

import model.User;

public interface AuthOperations {

    User register(String usernameInput, String password);

    User login(String usernameInput, String password);
}