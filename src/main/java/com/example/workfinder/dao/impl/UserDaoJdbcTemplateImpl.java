package com.example.workfinder.dao.impl;

import com.example.workfinder.dao.UserDao;
import com.example.workfinder.entity.User;
import com.example.workfinder.mapper.UserRowMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserDaoJdbcTemplateImpl implements UserDao {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public int create(User user) {
        String sql = """
                INSERT INTO users 
                (first_name, surname, patronymic, email, password, phone, date_of_birth, role)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getFirstName());
            ps.setString(2, user.getSurname());
            ps.setString(3, user.getPatronymic());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getPassword());
            ps.setString(6, user.getPhone());
            ps.setObject(7, user.getDateOfBirth());
            ps.setString(8, user.getRole().name());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    @Override
    public User read(int id) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM users WHERE id = ?",
                new UserRowMapper(),
                id
        );
    }

    @Override
    public List<User> readAll() {
        return jdbcTemplate.query("SELECT * FROM users", new UserRowMapper());
    }

    @Override
    public void update(User user) {
        jdbcTemplate.update("""
                    UPDATE users SET 
                    first_name=?, surname=?, patronymic=?, email=?, password=?, phone=?, date_of_birth=?, role=?
                    WHERE id=?
                    """,
                user.getFirstName(),
                user.getSurname(),
                user.getPatronymic(),
                user.getEmail(),
                user.getPassword(),
                user.getPhone(),
                user.getDateOfBirth(),
                user.getRole().name(),
                user.getId() // <--- ДОДАНО
        );
    }

    @Override
    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM users WHERE id = ?", id);
    }

    @Override
    public List<User> findByRole(String role) {
        return jdbcTemplate.query(
                "SELECT * FROM users WHERE role = ?",
                new UserRowMapper(),
                role
        );
    }

    @Override
    public List<User> findByEmail(String email) {
        return jdbcTemplate.query(
                "SELECT * FROM users WHERE email = ?",
                new UserRowMapper(),
                email
        );
    }
}