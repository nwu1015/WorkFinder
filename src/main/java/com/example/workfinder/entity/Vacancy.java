package com.example.workfinder.entity;

import lombok.*;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Vacancy {
    private int id;
    private String nameOfVacancy;
    private String requirements;
    private Integer salary;
    private String location;
    private String employmentType;
    private String experience;
    private String description;
    private LocalDate dateOfVacancy;
    private boolean isActive;
    private Integer employerId;
}