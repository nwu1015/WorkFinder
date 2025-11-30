package com.example.workfinder.entity;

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
@Table(name = "resumes")
@NamedQuery(
        name = "Resume.findByEmploymentTypeNamed",
        query = "SELECT r FROM Resume r WHERE r.employmentType = :type AND r.isActive = true"
)
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User worker;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String experience;
    private String education;
    private String skills;
    private String location;
    private String employmentType;
    private LocalDate datePosted;
    private boolean isActive;
}