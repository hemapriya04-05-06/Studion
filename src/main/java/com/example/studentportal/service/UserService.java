package com.example.studentportal.service;

import com.example.studentportal.entity.User;

public interface UserService {
    User getById(Long id);
    User update(Long id, User updated);
}
