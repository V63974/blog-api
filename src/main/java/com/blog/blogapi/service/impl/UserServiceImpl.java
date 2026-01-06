package com.blog.blogapi.service.impl;

import com.blog.blogapi.model.User;
import com.blog.blogapi.repository.UserRepository;
import com.blog.blogapi.service.UserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // REGISTER
    @Override
    public User createUser(User user) {

        if (user.getEmail() == null || user.getPassword() == null) {
            throw new RuntimeException("Email and password are required");
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
        	throw new IllegalArgumentException("Email already registered");

        }

        return userRepository.save(user);
    }

    // LOGIN
    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // GET USER BY ID
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
