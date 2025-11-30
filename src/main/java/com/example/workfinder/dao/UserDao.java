package com.example.workfinder.dao;

import com.example.workfinder.entity.User;

import java.util.List;

public interface UserDao {

    int create(User user);

    User read(int id);

    List<User> readAll();

    void update(User user);

    void delete(int id);

    List<User> findByRole(String role);

    List<User> findByEmail(String email);
}
