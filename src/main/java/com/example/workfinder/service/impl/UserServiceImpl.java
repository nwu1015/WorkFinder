package com.example.workfinder.service.impl;

import com.example.workfinder.entity.User;
import com.example.workfinder.entity.UserRole;
import com.example.workfinder.repository.UserRepository;
import com.example.workfinder.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public User registerUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Користувач з таким email вже існує");
        }
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserByEmail(String email) {
        return userRepository.findByEmailCustom(email)
                .orElseThrow(() -> new RuntimeException("Користувача не знайдено за email: " + email));
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserByPhone(String phone) {
        return userRepository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("Користувача не знайдено за телефоном: " + phone));
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getUsersByRole(UserRole role) {
        return userRepository.findByRoleNamed(role);
    }
}