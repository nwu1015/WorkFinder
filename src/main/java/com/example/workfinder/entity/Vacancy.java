package com.example.workfinder.entity;

import lombok.*;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@Builder
@ToString
@NoArgsConstructor
public class Vacancy {
    int id;
    String nameOfVacancy;
    String requirements;
    int salary;
    String location;
    String employmentType;
    String experience;
    String description;
    LocalDate dateOfVacancy;
    boolean isActive;

}
