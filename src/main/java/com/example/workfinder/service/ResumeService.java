package com.example.workfinder.service;

import com.example.workfinder.entity.Resume;
import java.util.List;

public interface ResumeService {
    Resume createResume(Resume resume, Long userId);
    List<Resume> searchBySkill(String skill);
    List<Resume> searchByLocation(String location);
    List<Resume> searchByType(String type);
}