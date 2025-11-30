package com.example.workfinder.rest;

import com.example.workfinder.entity.Resume;
import com.example.workfinder.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/resumes")
@RequiredArgsConstructor
public class ResumeRestController {

    private final ResumeService resumeService;

    /**
     * /api/v1/resumes
     * /api/v1/resumes?workerId=5
     */
    @GetMapping
    public ResponseEntity<List<Resume>> getAllResumes(
            @RequestParam(required = false) Integer workerId
    ) {
        if (workerId != null) {
            return ResponseEntity.ok(resumeService.getByWorkerId(workerId));
        }
        return ResponseEntity.ok(resumeService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resume> getResumeById(@PathVariable int id) {
        try {
            return ResponseEntity.ok(resumeService.getById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> createResume(@RequestBody Resume resume) {
        try {
            Resume created = resumeService.create(resume);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resume> updateResume(@PathVariable int id, @RequestBody Resume resume) {
        try {
            return ResponseEntity.ok(resumeService.update(id, resume));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Resume> patchResume(@PathVariable int id, @RequestBody Map<String, Object> fields) {
        try {
            return ResponseEntity.ok(resumeService.partialUpdate(id, fields));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResume(@PathVariable int id) {
        resumeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}