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
@RequestMapping("/api/v1/vacancy")
@RequiredArgsConstructor
public class VacancyRestController {

    private final VacancyService vacancyService;

    @GetMapping("/{id}")
    public ResponseEntity<Vacancy> getVacancyById(@PathVariable int id) {
        try {
            Vacancy vacancy = vacancyService.getById(id);
            return ResponseEntity.ok(vacancy);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Vacancy> createVacancy(@RequestBody Vacancy vacancy) {
        Vacancy created = vacancyService.create(vacancy);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vacancy> updateVacancy(@PathVariable int id, @RequestBody Vacancy vacancy) {
        try {
            Vacancy updated = vacancyService.update(id, vacancy);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Vacancy> patchVacancy(@PathVariable int id, @RequestBody Map<String, Object> fields) {
        try {
            Vacancy updatedVacancy = vacancyService.partialUpdate(id, fields);
            return ResponseEntity.ok(updatedVacancy);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVacancy(@PathVariable int id) {
        vacancyService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Vacancy>> getAllVacancies(
            @RequestParam(required = false) String keyword
    ) {
        List<Vacancy> vacancies = vacancyService.search(keyword);
        return ResponseEntity.ok(vacancies);
    }
}