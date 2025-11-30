package com.example.workfinder.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")

@NamedQuery(
        name = "User.findByRoleNamed",
        query = "SELECT u FROM User u WHERE u.role = :role"
)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String surname;
    private String patronymic;

    @Column(unique = true)
    private String email;

    private String password;
    private String phone;
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private UserRole role;
}