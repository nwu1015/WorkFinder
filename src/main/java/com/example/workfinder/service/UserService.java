package com.example.workfinder.service;

import com.example.workfinder.entity.User;
import java.util.List;
import java.util.Map;

public interface UserService {

    User create(User user);

    User getById(int id);

    User getByEmail(String email);

    List<User> getAll();

    List<User> getByRole(String role);

    User update(int id, User user);

    User partialUpdate(int id, Map<String, Object> fields);

    void delete(int id);
}