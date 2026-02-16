package com.example.studentportal.service;

import com.example.studentportal.entity.User;

public interface AuthService {
    User register(User user);
    User login(String email, String password);
}
