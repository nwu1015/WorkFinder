package com.example.workfinder.rest;

import com.example.workfinder.entity.Resume;
import com.example.workfinder.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    // api/resumes?userId=1
    @PostMapping
    public ResponseEntity<Resume> createResume(
            @RequestBody Resume resume,
            @RequestParam Long userId) {

        Resume created = resumeService.createResume(resume, userId);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // api/resumes/search/skill?skill=Java
    @GetMapping("/search/skill")
    public List<Resume> findBySkill(@RequestParam String skill) {
        return resumeService.searchBySkill(skill);
    }

    // api/resumes/search/location?city=Lviv
    @GetMapping("/search/location")
    public List<Resume> findByLocation(@RequestParam String city) {
        return resumeService.searchByLocation(city);
    }

    // api/resumes/search/type?type=Remote
    @GetMapping("/search/type")
    public List<Resume> findByType(@RequestParam String type) {
        return resumeService.searchByType(type);
    }
}
