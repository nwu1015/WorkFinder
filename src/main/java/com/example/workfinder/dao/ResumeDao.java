package com.example.workfinder.dao;

import com.example.workfinder.entity.Resume;
import java.util.List;

public interface ResumeDao {

    int create(Resume resume);

    Resume read(int id);

    List<Resume> readAll();

    void update(Resume resume);

    void delete(int id);

    List<Resume> findByWorkerId(int workerId);
}
