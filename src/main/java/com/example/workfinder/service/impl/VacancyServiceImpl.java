package com.example.workfinder.service.impl;

import com.example.workfinder.dao.VacancyDao;
import com.example.workfinder.entity.Vacancy;
import com.example.workfinder.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class VacancyServiceImpl implements VacancyService {

    private final VacancyDao vacancyDao;

    @Override
    @Transactional
    public Vacancy create(Vacancy vacancy) {
        if (vacancy.getDateOfVacancy() == null) {
            vacancy.setDateOfVacancy(LocalDate.now());
        }
        vacancy.setActive(true);

        Long id = vacancyDao.create(vacancy);
        vacancy.setId(id.intValue());

        return vacancy;
    }

    @Override
    public Vacancy getById(Integer id) {
        return vacancyDao.read(Long.valueOf(id));
    }

    @Override
    public List<Vacancy> getAll() {
        return vacancyDao.findAll();
    }

    @Override
    public List<Vacancy> search(String keyword) {
        List<Vacancy> all = vacancyDao.findAll();

        if (keyword == null || keyword.isEmpty()) {
            return all;
        }

        String lowerKeyword = keyword.toLowerCase();
        return all.stream()
                .filter(v -> (v.getNameOfVacancy() != null && v.getNameOfVacancy().toLowerCase().contains(lowerKeyword))
                        || (v.getRequirements() != null && v.getRequirements().toLowerCase().contains(lowerKeyword)))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public Vacancy update(Integer id, Vacancy vacancy) {
        Vacancy existing = vacancyDao.read(Long.valueOf(id));
        if (existing == null) {
            throw new RuntimeException("Vacancy not found with id: " + id);
        }

        vacancy.setId(id);
        vacancyDao.update(vacancy);

        return vacancy;
    }

    @Override
    @Transactional
    public Vacancy partialUpdate(Integer id, Map<String, Object> fields) {
        Vacancy existingVacancy = vacancyDao.read(Long.valueOf(id));

        if (existingVacancy == null) {
            throw new RuntimeException("Vacancy not found with id: " + id);
        }

        fields.forEach((key, value) -> {
            switch (key) {
                case "nameOfVacancy" -> existingVacancy.setNameOfVacancy((String) value);
                case "requirements" -> existingVacancy.setRequirements((String) value);
                case "salary" -> {
                    if (value instanceof Number) {
                        existingVacancy.setSalary(((Number) value).intValue());
                    }
                }
                case "location" -> existingVacancy.setLocation((String) value);
                case "employmentType" -> existingVacancy.setEmploymentType((String) value);
                case "experience" -> existingVacancy.setExperience((String) value);
                case "description" -> existingVacancy.setDescription((String) value);
                case "active" -> {
                    if (value instanceof Boolean) {
                        existingVacancy.setActive((Boolean) value);
                    }
                }
                case "dateOfVacancy" -> {
                    if (value instanceof String) {
                        existingVacancy.setDateOfVacancy(LocalDate.parse((String) value));
                    }
                }
            }
        });

        vacancyDao.update(existingVacancy);

        return existingVacancy;
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        vacancyDao.delete(Long.valueOf(id));
    }
}