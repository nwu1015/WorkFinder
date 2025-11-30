package com.example.workfinder.repository;

import com.example.workfinder.entity.Resume;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResumeRepository extends CrudRepository<Resume, Long> {
    @Query("SELECT r FROM Resume r WHERE r.skills LIKE %:skill%")
    List<Resume> findBySkillCustom(@Param("skill") String skill);

    List<Resume> findByEmploymentTypeNamed(@Param("type") String type);

    List<Resume> findByLocationAndIsActiveTrue(String location);
}
