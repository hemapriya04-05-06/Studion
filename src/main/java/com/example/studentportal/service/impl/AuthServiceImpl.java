package com.example.studentportal.service.impl;

import com.example.studentportal.entity.User;
import com.example.studentportal.exception.ResourceNotFoundException;
import com.example.studentportal.repository.UserRepository;
import com.example.studentportal.service.AuthService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User register(User user) {
        Optional<User> existing = userRepository.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            throw new DataIntegrityViolationException("Email already exists");
        }
        return userRepository.save(user);
    }

    @Override
    public User login(String email, String password) {
        return userRepository.findByEmail(email)
                .filter(u -> u.getPassword().equals(password))
                .orElseThrow(() -> new ResourceNotFoundException("Invalid email or password"));
    }
}
