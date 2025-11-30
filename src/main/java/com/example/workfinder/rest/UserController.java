package com.example.workfinder.rest;

import com.example.workfinder.entity.User;
import com.example.workfinder.entity.UserRole;
import com.example.workfinder.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // api/users/register
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User created = userService.registerUser(user);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // api/users/search/email?email=test@mail.com
    @GetMapping("/search/email")
    public ResponseEntity<User> getByEmail(@RequestParam String email) {
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    // api/users/search/phone?phone=0991234567
    @GetMapping("/search/phone")
    public ResponseEntity<User> getByPhone(@RequestParam String phone) {
        return ResponseEntity.ok(userService.getUserByPhone(phone));
    }

    // api/users/search/role?role=EMPLOYER
    @GetMapping("/search/role")
    public List<User> getByRole(@RequestParam UserRole role) {
        return userService.getUsersByRole(role);
    }
}
