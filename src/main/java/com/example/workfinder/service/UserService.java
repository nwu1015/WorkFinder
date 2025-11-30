package com.example.workfinder.service;

import com.example.workfinder.entity.User;
import com.example.workfinder.entity.UserRole;

import java.util.List;

public interface UserService {
    User registerUser(User user);
    User getUserByEmail(String email);
    User getUserByPhone(String phone);
    List<User> getUsersByRole(UserRole role);
}