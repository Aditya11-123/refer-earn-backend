package com.example.referral.service;

import com.example.referral.model.User;
import com.example.referral.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Fetch user by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // Save user
    public User saveUser(User user) {
        return userRepository.save(user);
    }
}
