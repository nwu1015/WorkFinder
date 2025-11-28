package com.example.workfinder.service;

import com.example.workfinder.entity.Vacancy;
import com.example.workfinder.repository.VacancyRepositoryStub;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VacancyService {

    private final VacancyRepositoryStub vacancyRepositoryStub;

    AtomicInteger id = new AtomicInteger(3);

    public List<Vacancy> getVacancies() {
        return vacancyRepositoryStub.getVacancies();
    }

    public List<Vacancy> getVacancies(int page, int size, Integer minSalary) {
        List<Vacancy> filtered = vacancyRepositoryStub.getVacancies().stream()
                .filter(v -> minSalary == null || v.getSalary() >= minSalary)
                .toList();

        int from = page * size;
        int to = Math.min(from + size, filtered.size());

        if (from >= filtered.size()) {
            return Collections.emptyList();
        }

        return filtered.subList(from, to);
    }


    public void removeVacancyById(int id) {
        for (Vacancy v : vacancyRepositoryStub.getVacancies()) {
            if (v.getId() == id) {
                vacancyRepositoryStub.removeVacancy(v);
                break;
            }
        }
    }

    public void createVacancy(String nameOfVacancy, String requirements, int salary, String location,
                              String employmentType, String experience, String description) {

        Vacancy vacancy = new Vacancy(id.getAndIncrement(), nameOfVacancy, requirements, salary, location,
                employmentType, experience, description, LocalDate.now(), true);

        vacancyRepositoryStub.saveVacancy(vacancy);
    }

    public Vacancy createVacancy(Vacancy vacancy) {
        vacancy.setId(id.getAndIncrement());
        vacancy.setDateOfVacancy(LocalDate.now());
        vacancy.setActive(true);

        vacancyRepositoryStub.saveVacancy(vacancy);
        return vacancy;
    }


    public Vacancy getVacancyById(int id) {
        return vacancyRepositoryStub.getVacancyById(id);
    }

    public void updateVacancy(Vacancy vacancy) {
        Vacancy existingVacancy = vacancyRepositoryStub.getVacancyById(vacancy.getId());
        if (existingVacancy != null) {
            existingVacancy.setNameOfVacancy(vacancy.getNameOfVacancy());
            existingVacancy.setRequirements(vacancy.getRequirements());
            existingVacancy.setSalary(vacancy.getSalary());
            existingVacancy.setLocation(vacancy.getLocation());
            existingVacancy.setEmploymentType(vacancy.getEmploymentType());
            existingVacancy.setExperience(vacancy.getExperience());
            existingVacancy.setDescription(vacancy.getDescription());
            existingVacancy.setActive(vacancy.isActive());
        } else {
            throw new RuntimeException("Vacancy not found with id: " + vacancy.getId());
        }
    }

    public Vacancy updateVacancy(int id, Vacancy vacancy) {
        Vacancy existingVacancy = vacancyRepositoryStub.getVacancyById(id);

        if (existingVacancy == null) {
            throw new RuntimeException("Vacancy not found with id: " + id);
        }

        existingVacancy.setNameOfVacancy(vacancy.getNameOfVacancy());
        existingVacancy.setRequirements(vacancy.getRequirements());
        existingVacancy.setSalary(vacancy.getSalary());
        existingVacancy.setLocation(vacancy.getLocation());
        existingVacancy.setEmploymentType(vacancy.getEmploymentType());
        existingVacancy.setExperience(vacancy.getExperience());
        existingVacancy.setDescription(vacancy.getDescription());
        existingVacancy.setActive(vacancy.isActive());

        return existingVacancy;
    }


    public List<Vacancy> searchVacancies(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            return getVacancies();
        }
        String lowerKeyword = keyword.toLowerCase();
        return vacancyRepositoryStub.getVacancies().stream()
                .filter(v -> v.getNameOfVacancy().toLowerCase().contains(lowerKeyword)
                        || v.getRequirements().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }

    public Vacancy partialUpdateVacancy(int id, Map<String, Object> fields) {
        Vacancy existingVacancy = vacancyRepositoryStub.getVacancyById(id);

        if (existingVacancy == null) {
            throw new RuntimeException("Vacancy not found with id: " + id);
        }

        fields.forEach((key, value) -> {
            switch (key) {
                case "nameOfVacancy":
                    existingVacancy.setNameOfVacancy((String) value);
                    break;
                case "requirements":
                    existingVacancy.setRequirements((String) value);
                    break;
                case "salary":
                    if (value instanceof Number) {
                        existingVacancy.setSalary(((Number) value).intValue());
                    }
                    break;
                case "location":
                    existingVacancy.setLocation((String) value);
                    break;
                case "employmentType":
                    existingVacancy.setEmploymentType((String) value);
                    break;
                case "experience":
                    existingVacancy.setExperience((String) value);
                    break;
                case "description":
                    existingVacancy.setDescription((String) value);
                    break;
                case "active":
                    if (value instanceof Boolean) {
                        existingVacancy.setActive((Boolean) value);
                    }
                    break;
                case "dateOfVacancy":
                    if (value instanceof String) {
                        existingVacancy.setDateOfVacancy(LocalDate.parse((String) value));
                    }
                    break;
            }
        });
        return existingVacancy;
    }



}