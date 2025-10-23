package com.example.bookstore.serviceImpl;

import com.example.bookstore.repository.UserRepository;
import com.example.bookstore.repositoryImpl.UserRepositoryImpl;
import com.example.bookstore.service.UserService;
import model.User;

import javax.sql.DataSource;

public class UserServiceImpl implements UserService {
    private UserRepository userRepository;

    public UserServiceImpl(DataSource ds) {
        this.userRepository = new UserRepositoryImpl(ds);
    }


    @Override
    public boolean isAuthenticated(String username, String password) {
        return this.userRepository.isAuthenticated(username, password);
    }

    @Override
    public User authenticate(String username, String password) {
        return this.userRepository.authenticate(username, password);
    }
}
