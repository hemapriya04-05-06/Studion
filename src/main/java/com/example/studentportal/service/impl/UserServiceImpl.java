package com.example.studentportal.service.impl;

import com.example.studentportal.entity.User;
import com.example.studentportal.exception.ResourceNotFoundException;
import com.example.studentportal.repository.UserRepository;
import com.example.studentportal.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User getById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @Override
    public User update(Long id, User updated) {
        User u = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        u.setName(updated.getName());
        u.setEmail(updated.getEmail());
        return userRepository.save(u);
    }
}
