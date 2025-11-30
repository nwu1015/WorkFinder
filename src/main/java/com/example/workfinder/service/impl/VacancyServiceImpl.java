package com.example.workfinder.service.impl;

import com.example.workfinder.entity.User;
import com.example.workfinder.entity.Vacancy;
import com.example.workfinder.repository.UserRepository;
import com.example.workfinder.repository.VacancyRepository;
import com.example.workfinder.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class VacancyServiceImpl implements VacancyService {

    private final VacancyRepository vacancyRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Vacancy createVacancy(Vacancy vacancy, Long employerId) {
        User employer = userRepository.findById(employerId)
                .orElseThrow(() -> new RuntimeException("Роботодавця не знайдено"));

        vacancy.setEmployer(employer);
        vacancy.setDateOfVacancy(LocalDate.now());
        vacancy.setActive(true);

        return vacancyRepository.save(vacancy);
    }

    @Override
    @Transactional(readOnly = true)
    public Vacancy getVacancyById(Long id) {
        return vacancyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Вакансію не знайдено з id: " + id));
    }

    @Override
    @Transactional
    public Vacancy updateVacancy(Long id, Vacancy updatedVacancy) {
        Vacancy existingVacancy = getVacancyById(id);

        existingVacancy.setNameOfVacancy(updatedVacancy.getNameOfVacancy());
        existingVacancy.setDescription(updatedVacancy.getDescription());
        existingVacancy.setSalary(updatedVacancy.getSalary());
        existingVacancy.setLocation(updatedVacancy.getLocation());
        existingVacancy.setRequirements(updatedVacancy.getRequirements());
        existingVacancy.setEmploymentType(updatedVacancy.getEmploymentType());
        existingVacancy.setExperience(updatedVacancy.getExperience());
        existingVacancy.setActive(updatedVacancy.isActive());

        return vacancyRepository.save(existingVacancy);
    }

    @Override
    @Transactional
    public Vacancy partialUpdateVacancy(Long id, Map<String, Object> fields) {
        Vacancy vacancy = getVacancyById(id);

        fields.forEach((key, value) -> {
            Field field = ReflectionUtils.findField(Vacancy.class, key);
            if (field != null) {
                field.setAccessible(true);
                ReflectionUtils.setField(field, vacancy, value);
            }
        });

        return vacancyRepository.save(vacancy);
    }

    @Override
    @Transactional
    public void removeVacancyById(Long id) {
        if (!vacancyRepository.existsById(id)) {
            throw new RuntimeException("Вакансію не знайдено, неможливо видалити");
        }
        vacancyRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vacancy> getVacanciesByLocation(String location) {
        return vacancyRepository.findByLocation(location);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vacancy> getVacanciesByMinSalary(int salary) {
        return vacancyRepository.findBySalaryGreaterThan(salary);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vacancy> getActiveVacanciesByType(String type) {
        return vacancyRepository.findActiveByEmploymentTypeNamed(type);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vacancy> getAllVacancies() {
        Iterable<Vacancy> vacancies = vacancyRepository.findAll();

        return StreamSupport.stream(vacancies.spliterator(), false)
                .toList();
    }
}