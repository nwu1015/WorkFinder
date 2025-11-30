package com.example.workfinder.dao.impl;

import com.example.workfinder.dao.VacancyDao;
import com.example.workfinder.entity.Vacancy;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class VacancyDaoJdbcTemplateImpl implements VacancyDao {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public Long create(Vacancy vacancy) {
        String sql = """
            INSERT INTO vacancy 
            (name_of_vacancy, requirements, salary, location, employment_type,
             experience, description, date_of_vacancy, is_active)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
            ps.setString(1, vacancy.getNameOfVacancy());
            ps.setString(2, vacancy.getRequirements());
            ps.setInt(3, vacancy.getSalary());
            ps.setString(4, vacancy.getLocation());
            ps.setString(5, vacancy.getEmploymentType());
            ps.setString(6, vacancy.getExperience());
            ps.setString(7, vacancy.getDescription());
            ps.setDate(8, Date.valueOf(vacancy.getDateOfVacancy()));
            ps.setBoolean(9, vacancy.isActive());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }

    @Override
    public Vacancy read(Long id) {
        String sql = "SELECT * FROM vacancy WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, vacancyRowMapper, id);
    }

    @Override
    public List<Vacancy> findAll() {
        return jdbcTemplate.query("SELECT * FROM vacancy", vacancyRowMapper);
    }

    @Override
    public void update(Vacancy vacancy) {
        String sql = """
            UPDATE vacancy SET 
                name_of_vacancy=?, requirements=?, salary=?, location=?,
                employment_type=?, experience=?, description=?, 
                date_of_vacancy=?, is_active=?
            WHERE id=?
        """;

        jdbcTemplate.update(sql,
                vacancy.getNameOfVacancy(),
                vacancy.getRequirements(),
                vacancy.getSalary(),
                vacancy.getLocation(),
                vacancy.getEmploymentType(),
                vacancy.getExperience(),
                vacancy.getDescription(),
                Date.valueOf(vacancy.getDateOfVacancy()),
                vacancy.isActive(),
                vacancy.getId());
    }

    @Override
    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM vacancy WHERE id = ?", id);
    }

    @Override
    public List<Vacancy> findByLocation(String location) {
        String sql = "SELECT * FROM vacancy WHERE location ILIKE ?";
        return jdbcTemplate.query(sql, vacancyRowMapper, "%" + location + "%");
    }

    private final RowMapper<Vacancy> vacancyRowMapper = (rs, rowNum) ->
            Vacancy.builder()
                    .id(rs.getInt("id"))
                    .nameOfVacancy(rs.getString("name_of_vacancy"))
                    .requirements(rs.getString("requirements"))
                    .salary(rs.getObject("salary", Integer.class))
                    .location(rs.getString("location"))
                    .employmentType(rs.getString("employment_type"))
                    .experience(rs.getString("experience"))
                    .description(rs.getString("description"))
                    .dateOfVacancy(rs.getDate("date_of_vacancy").toLocalDate())
                    .isActive(rs.getBoolean("is_active"))
                    .employerId(rs.getObject("employer_id", Integer.class))
                    .build();


}
