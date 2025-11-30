package com.example.workfinder.service;

import com.example.workfinder.entity.Resume;
import java.util.List;
import java.util.Map;

public interface ResumeService {

    Resume create(Resume resume);

    Resume getById(int id);

    List<Resume> getAll();

    List<Resume> getByWorkerId(int workerId);

    Resume update(int id, Resume resume);

    Resume partialUpdate(int id, Map<String, Object> fields);

    void delete(int id);
}