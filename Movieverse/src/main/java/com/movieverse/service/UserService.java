package com.movieverse.service;

import com.movieverse.dto.response.UserResponse;

public interface UserService {
    UserResponse getUserById(Long id);
    UserResponse getUserByUsername(String username);
    void deleteUser(Long id);
}
