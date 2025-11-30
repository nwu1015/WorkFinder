package com.example.workfinder.service.impl;

import com.example.workfinder.entity.Resume;
import com.example.workfinder.entity.User;
import com.example.workfinder.repository.ResumeRepository;
import com.example.workfinder.repository.UserRepository;
import com.example.workfinder.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Resume createResume(Resume resume, Long userId) {
        User worker = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Користувача не знайдено"));

        resume.setWorker(worker);
        resume.setDatePosted(LocalDate.now());
        resume.setActive(true);

        return resumeRepository.save(resume);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resume> searchBySkill(String skill) {
        return resumeRepository.findBySkillCustom(skill);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resume> searchByLocation(String location) {
        return resumeRepository.findByLocationAndIsActiveTrue(location);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resume> searchByType(String type) {
        return resumeRepository.findByEmploymentTypeNamed(type);
    }
}