package com.example.workfinder.repository;

import com.example.workfinder.entity.Vacancy;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VacancyRepository extends CrudRepository<Vacancy, Long> {
    @Query("SELECT v FROM Vacancy v WHERE v.salary >= :minSalary")
    List<Vacancy> findBySalaryGreaterThan(@Param("minSalary") int minSalary);

    List<Vacancy> findActiveByEmploymentTypeNamed(@Param("type") String type);

    List<Vacancy> findByLocation(String location);
}
