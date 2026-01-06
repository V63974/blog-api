package com.blog.blogapi.service;

import com.blog.blogapi.model.User;

import java.util.Optional;

public interface UserService {

    // REGISTER USER
    User createUser(User user);

    // LOGIN / FIND USER
    Optional<User> getUserByEmail(String email);

    // GET USER BY ID (used in UserController)
    User getUserById(Long id);
}
