package com.example.bookstore.service;

import model.User;

public interface UserService {
    boolean isAuthenticated(String username, String password);
    User authenticate(String username, String password);
}
