package com.example.ExpensetrackerDemo.service;

import com.example.ExpensetrackerDemo.entity.User;

public interface UserService {
    User register(User user);
    String login(User user);
}
