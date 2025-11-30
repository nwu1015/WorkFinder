package com.example.workfinder.rest;

import com.example.workfinder.entity.Vacancy;
import com.example.workfinder.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vacancies")
@RequiredArgsConstructor
public class VacancyController {

    private final VacancyService vacancyService;

    // api/vacancies?employerId=1
    @PostMapping
    public ResponseEntity<Vacancy> createVacancy(
            @RequestBody Vacancy vacancy,
            @RequestParam Long employerId) {
        Vacancy created = vacancyService.createVacancy(vacancy, employerId);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // api/vacancies/5
    @GetMapping("/{id}")
    public ResponseEntity<Vacancy> getVacancyById(@PathVariable Long id) {
        try {
            Vacancy vacancy = vacancyService.getVacancyById(id);
            return ResponseEntity.ok(vacancy);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search/location")
    public List<Vacancy> getByLocation(@RequestParam String city) {
        return vacancyService.getVacanciesByLocation(city);
    }

    @GetMapping("/search/salary")
    public List<Vacancy> getByMinSalary(@RequestParam int min) {
        return vacancyService.getVacanciesByMinSalary(min);
    }

    @GetMapping("/search/type")
    public List<Vacancy> getByType(@RequestParam String type) {
        return vacancyService.getActiveVacanciesByType(type);
    }

    // api/vacancies/5
    @PutMapping("/{id}")
    public ResponseEntity<Vacancy> updateVacancy(
            @PathVariable Long id,
            @RequestBody Vacancy vacancy) {
        try {
            Vacancy updated = vacancyService.updateVacancy(id, vacancy);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // api/vacancies/5
    // { "salary": 5000 }
    @PatchMapping("/{id}")
    public ResponseEntity<Vacancy> patchVacancy(
            @PathVariable Long id,
            @RequestBody Map<String, Object> fields) {
        try {
            Vacancy updated = vacancyService.partialUpdateVacancy(id, fields);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVacancy(@PathVariable Long id) {
        try {
            vacancyService.removeVacancyById(id);
            return ResponseEntity.noContent().build(); // Повертає 204 No Content (успіх, але без тіла)
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/all")
    public List<Vacancy> getAllVacancies() {
        return vacancyService.getAllVacancies();
    }
}
