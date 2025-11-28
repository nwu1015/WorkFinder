package com.example.workfinder.rest;

import com.example.workfinder.entity.Vacancy;
import com.example.workfinder.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/api/v1/vacancy")
@RequiredArgsConstructor
public class VacancyRestController {
    private final VacancyService vacancyService;

    @GetMapping("/{id}")
    public ResponseEntity<Vacancy> getVacancyById(@PathVariable int id) {
        Vacancy vacancy = vacancyService.getVacancyById(id);
        if (vacancy == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(vacancy);
    }

    @PostMapping
    public ResponseEntity<Vacancy> createVacancy(@RequestBody Vacancy vacancy) {
        Vacancy created = vacancyService.createVacancy(vacancy);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVacancy(@PathVariable int id) {
        vacancyService.removeVacancyById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vacancy> updateVacancy(@PathVariable int id, @RequestBody Vacancy vacancy) {
        Vacancy vacancy1 = vacancyService.updateVacancy(id, vacancy);
        return ResponseEntity.ok(vacancy1);

    }

    @GetMapping
    public ResponseEntity<List<Vacancy>> getVacanciesWithFilter(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Integer minSalary
    ) {
        List<Vacancy> vacancies = vacancyService.getVacancies(page, size, minSalary);
        return ResponseEntity.ok(vacancies);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Vacancy> patchVacancy(@PathVariable int id, @RequestBody Map<String, Object> fields) {
        try {
            Vacancy updatedVacancy = vacancyService.partialUpdateVacancy(id, fields);
            return ResponseEntity.ok(updatedVacancy);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
