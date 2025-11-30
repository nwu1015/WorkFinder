package com.example.workfinder.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "vacancies")

@NamedQuery(
        name = "Vacancy.findActiveByEmploymentTypeNamed",
        query = "SELECT v FROM Vacancy v WHERE v.employmentType = :type AND v.isActive = true"
)
public class Vacancy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nameOfVacancy;

    @Column(length = 1000)
    private String requirements;

    private int salary;
    private String location;
    private String employmentType;
    private String experience;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDate dateOfVacancy;
    private boolean isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private User employer;
}