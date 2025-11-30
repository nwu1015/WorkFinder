package com.example.workfinder.mapper;

import com.example.workfinder.entity.User;
import com.example.workfinder.entity.UserRole;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRowMapper implements RowMapper<User> {
    @Override
    public User mapRow(ResultSet rs, int rowNum) throws SQLException {
        return User.builder()
                .firstName(rs.getString("first_name"))
                .surname(rs.getString("surname"))
                .patronymic(rs.getString("patronymic"))
                .email(rs.getString("email"))
                .password(rs.getString("password"))
                .phone(rs.getString("phone"))
                .dateOfBirth(rs.getDate("date_of_birth").toLocalDate())
                .role(UserRole.valueOf(rs.getString("role")))
                .build();
    }
}
