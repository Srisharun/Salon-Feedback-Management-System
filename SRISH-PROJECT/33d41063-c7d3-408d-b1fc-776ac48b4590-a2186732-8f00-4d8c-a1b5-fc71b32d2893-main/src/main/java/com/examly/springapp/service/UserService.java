package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import com.examly.springapp.model.User;

public interface UserService {
    List<User> getAllUsers();
    User saveUser(User user);
    Optional<User> getUserById(Long id);
    User updateUser(Long id, User user);
    List<User> getUsersByRole(String role);
    List<User> getUsersByUsernameAndRole(String username, String role);
}
