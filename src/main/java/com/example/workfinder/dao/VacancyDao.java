package com.example.workfinder.dao;

import com.example.workfinder.entity.Vacancy;
import java.util.List;

public interface VacancyDao {

    Long create(Vacancy vacancy);
    Vacancy read(Long id);
    List<Vacancy> findAll();
    void update(Vacancy vacancy);
    void delete(Long id);

    List<Vacancy> findByLocation(String location);
}
