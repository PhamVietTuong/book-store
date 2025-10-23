package com.example.bookstore.repository;

import model.User;

public interface UserRepository {
    boolean isAuthenticated(String username, String password);
    User authenticate(String username, String password);
}
