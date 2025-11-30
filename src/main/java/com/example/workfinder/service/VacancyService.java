package com.example.workfinder.service;

import com.example.workfinder.entity.Vacancy;
import java.util.List;
import java.util.Map;

public interface VacancyService {
    Vacancy createVacancy(Vacancy vacancy, Long employerId);

    Vacancy getVacancyById(Long id);
    Vacancy updateVacancy(Long id, Vacancy vacancy);
    Vacancy partialUpdateVacancy(Long id, Map<String, Object> fields);
    void removeVacancyById(Long id);

    List<Vacancy> getVacanciesByLocation(String location);
    List<Vacancy> getVacanciesByMinSalary(int salary);
    List<Vacancy> getActiveVacanciesByType(String type);
    List<Vacancy> getAllVacancies();
}