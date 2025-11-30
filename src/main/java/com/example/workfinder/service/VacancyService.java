package com.example.workfinder.service;

import com.example.workfinder.entity.Vacancy;

import java.util.List;
import java.util.Map;

public interface VacancyService {

    Vacancy create(Vacancy vacancy);

    Vacancy getById(Integer id);

    List<Vacancy> getAll();

    List<Vacancy> search(String keyword); // Залишимо логіку фільтрації

    Vacancy update(Integer id, Vacancy vacancy);

    Vacancy partialUpdate(Integer id, Map<String, Object> fields);

    void delete(Integer id);
}
