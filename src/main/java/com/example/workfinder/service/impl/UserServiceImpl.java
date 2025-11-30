package com.example.workfinder.service.impl;

import com.example.workfinder.dao.UserDao;
import com.example.workfinder.entity.User;
import com.example.workfinder.entity.UserRole;
import com.example.workfinder.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    @Override
    @Transactional
    public User create(User user) {
        List<User> existingUsers = userDao.findByEmail(user.getEmail());
        if (!existingUsers.isEmpty()) {
            throw new RuntimeException("User with email " + user.getEmail() + " already exists");
        }

        int id = userDao.create(user);
        user.setId(id);
        return user;
    }

    @Override
    public User getById(int id) {
        return userDao.read(id);
    }

    @Override
    public User getByEmail(String email) {
        List<User> users = userDao.findByEmail(email);
        if (users.isEmpty()) {
            throw new RuntimeException("User not found with email: " + email);
        }
        return users.get(0);
    }

    @Override
    public List<User> getAll() {
        return userDao.readAll();
    }

    @Override
    public List<User> getByRole(String role) {
        return userDao.findByRole(role);
    }

    @Override
    @Transactional
    public User update(int id, User user) {
        User existing = userDao.read(id);
        user.setId(id);
        userDao.update(user);
        return user;
    }

    @Override
    @Transactional
    public User partialUpdate(int id, Map<String, Object> fields) {
        User existingUser = userDao.read(id);

        fields.forEach((key, value) -> {
            switch (key) {
                case "firstName" -> existingUser.setFirstName((String) value);
                case "surname" -> existingUser.setSurname((String) value);
                case "patronymic" -> existingUser.setPatronymic((String) value);
                case "email" -> existingUser.setEmail((String) value);
                case "password" -> existingUser.setPassword((String) value);
                case "phone" -> existingUser.setPhone((String) value);
                case "dateOfBirth" -> {
                    if (value instanceof String) {
                        existingUser.setDateOfBirth(LocalDate.parse((String) value));
                    } else if (value instanceof LocalDate) {
                        existingUser.setDateOfBirth((LocalDate) value);
                    }
                }
                case "role" -> {
                    if (value instanceof String) {
                        existingUser.setRole(UserRole.valueOf((String) value));
                    }
                }
            }
        });

        userDao.update(existingUser);

        return existingUser;
    }

    @Override
    @Transactional
    public void delete(int id) {
        userDao.delete(id);
    }
}