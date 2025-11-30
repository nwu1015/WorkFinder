package com.example.workfinder.service.impl;

import com.example.workfinder.dao.ResumeDao;
import com.example.workfinder.dao.UserDao; // Потрібен для перевірки/отримання юзера
import com.example.workfinder.entity.Resume;
import com.example.workfinder.entity.User;
import com.example.workfinder.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ResumeServiceImpl implements ResumeService {

    private final ResumeDao resumeDao;
    private final UserDao userDao;

    @Override
    @Transactional
    public Resume create(Resume resume) {
        if (resume.getWorker() == null || resume.getWorker().getId() == null) {
            throw new IllegalArgumentException("Resume must be assigned to a valid Worker (User)");
        }

        if (resume.getDatePosted() == null) {
            resume.setDatePosted(LocalDate.now());
        }

        if (!resume.isActive()) {
            resume.setActive(true);
        }

        int id = resumeDao.create(resume);
        return resumeDao.read(id);
    }

    @Override
    public Resume getById(int id) {
        return resumeDao.read(id);
    }

    @Override
    public List<Resume> getAll() {
        return resumeDao.readAll();
    }

    @Override
    public List<Resume> getByWorkerId(int workerId) {
        return resumeDao.findByWorkerId(workerId);
    }

    @Override
    @Transactional
    public Resume update(int id, Resume resume) {
        Resume existing = resumeDao.read(id);
        if (existing == null) {
            throw new RuntimeException("Resume not found with id: " + id);
        }

        resume.setId(id);

        if (resume.getWorker() == null) {
            resume.setWorker(existing.getWorker());
        }

        resumeDao.update(resume);
        return resume;
    }

    @Override
    @Transactional
    public Resume partialUpdate(int id, Map<String, Object> fields) {
        Resume existingResume = resumeDao.read(id);

        if (existingResume == null) {
            throw new RuntimeException("Resume not found with id: " + id);
        }

        fields.forEach((key, value) -> {
            switch (key) {
                case "title" -> existingResume.setTitle((String) value);
                case "description" -> existingResume.setDescription((String) value);
                case "experience" -> existingResume.setExperience((String) value);
                case "education" -> existingResume.setEducation((String) value);
                case "skills" -> existingResume.setSkills((String) value);
                case "location" -> existingResume.setLocation((String) value);
                case "employmentType" -> existingResume.setEmploymentType((String) value);
                case "isActive" -> {
                    if (value instanceof Boolean) {
                        existingResume.setActive((Boolean) value);
                    }
                }
                case "datePosted" -> {
                    if (value instanceof String) {
                        existingResume.setDatePosted(LocalDate.parse((String) value));
                    } else if (value instanceof LocalDate) {
                        existingResume.setDatePosted((LocalDate) value);
                    }
                }
                case "workerId" -> {
                    if (value instanceof Number) {
                        int newWorkerId = ((Number) value).intValue();
                        User newWorker = userDao.read(newWorkerId);
                        existingResume.setWorker(newWorker);
                    }
                }
            }
        });

        resumeDao.update(existingResume);
        return existingResume;
    }

    @Override
    @Transactional
    public void delete(int id) {
        resumeDao.delete(id);
    }
}