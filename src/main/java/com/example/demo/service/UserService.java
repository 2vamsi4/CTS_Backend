package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repo.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Get user by ID
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Get user by email (useful for JWT-based auth)
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Update user profile
    public User updateUser(Long userId, User updatedUser) {
        User user = getUserById(userId);

        user.setName(updatedUser.getName());
        user.setMobile(updatedUser.getMobile());

        return userRepository.save(user);
    }

    // Delete user (optional)
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }
}

