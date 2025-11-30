package com.example.workfinder.dao.impl;

import com.example.workfinder.dao.ResumeDao;
import com.example.workfinder.entity.Resume;
import com.example.workfinder.entity.User;
import com.example.workfinder.entity.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ResumeDaoJdbcTemplateImpl implements ResumeDao {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public int create(Resume resume) {
        String sql = """
                INSERT INTO resume 
                (worker_id, title, description, experience, education,
                 skills, location, employment_type, date_posted, is_active)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, resume.getWorker().getId());
            ps.setString(2, resume.getTitle());
            ps.setString(3, resume.getDescription());
            ps.setString(4, resume.getExperience());
            ps.setString(5, resume.getEducation());
            ps.setString(6, resume.getSkills());
            ps.setString(7, resume.getLocation());
            ps.setString(8, resume.getEmploymentType());
            ps.setDate(9, Date.valueOf(resume.getDatePosted()));
            ps.setBoolean(10, resume.isActive());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    @Override
    public Resume read(int id) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM resume WHERE id = ?", this::mapResume, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<Resume> readAll() {
        return jdbcTemplate.query("SELECT * FROM resume", this::mapResume);
    }

    @Override
    public void update(Resume resume) {
        String sql = """
            UPDATE resume SET
                worker_id = ?, title = ?, description = ?, experience = ?, education = ?,
                skills = ?, location = ?, employment_type = ?, date_posted = ?, is_active = ?
            WHERE id = ?
        """;

        jdbcTemplate.update(sql,
                resume.getWorker().getId(),
                resume.getTitle(),
                resume.getDescription(),
                resume.getExperience(),
                resume.getEducation(),
                resume.getSkills(),
                resume.getLocation(),
                resume.getEmploymentType(),
                Date.valueOf(resume.getDatePosted()),
                resume.isActive(),
                resume.getId()
        );
    }

    @Override
    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM resume WHERE id = ?", id);
    }

    @Override
    public List<Resume> findByWorkerId(int workerId) {
        return jdbcTemplate.query("SELECT * FROM resume WHERE worker_id = ?", this::mapResume, workerId);
    }

    private Resume mapResume(ResultSet rs, int rowNum) throws SQLException {
        int workerId = rs.getInt("worker_id");

        User worker = jdbcTemplate.queryForObject("SELECT * FROM users WHERE id = ?",
                (userRs, userRowNum) -> new User(
                        userRs.getInt("id"),
                        userRs.getString("first_name"),
                        userRs.getString("surname"),
                        userRs.getString("patronymic"),
                        userRs.getString("email"),
                        userRs.getString("password"),
                        userRs.getString("phone"),
                        userRs.getDate("date_of_birth").toLocalDate(),
                        UserRole.valueOf(userRs.getString("role"))
                ),
                workerId
        );

        return Resume.builder()
                .id(rs.getInt("id"))
                .worker(worker)
                .title(rs.getString("title"))
                .description(rs.getString("description"))
                .experience(rs.getString("experience"))
                .education(rs.getString("education"))
                .skills(rs.getString("skills"))
                .location(rs.getString("location"))
                .employmentType(rs.getString("employment_type"))
                .datePosted(rs.getDate("date_posted").toLocalDate())
                .isActive(rs.getBoolean("is_active"))
                .build();
    }
}