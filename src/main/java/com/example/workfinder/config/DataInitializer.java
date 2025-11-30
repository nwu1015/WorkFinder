package com.example.workfinder.config;

import com.example.workfinder.entity.Resume;
import com.example.workfinder.entity.User;
import com.example.workfinder.entity.UserRole;
import com.example.workfinder.entity.Vacancy;
import com.example.workfinder.repository.ResumeRepository;
import com.example.workfinder.repository.UserRepository;
import com.example.workfinder.repository.VacancyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final VacancyRepository vacancyRepository;
    private final ResumeRepository resumeRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {

            User employer = User.builder()
                    .firstName("Elon")
                    .surname("Musk")
                    .email("elon@tesla.com")
                    .password("password123")
                    .phone("+1234567890")
                    .role(UserRole.EMPLOYER)
                    .dateOfBirth(LocalDate.of(1971, 6, 28))
                    .build();

            User worker = User.builder()
                    .firstName("Ivan")
                    .surname("Petrenko")
                    .email("ivan@gmail.com")
                    .password("ivan123")
                    .phone("+380991234567")
                    .role(UserRole.EMPLOYEE)
                    .dateOfBirth(LocalDate.of(1995, 5, 20))
                    .build();

            User admin = User.builder()
                    .firstName("Admin")
                    .surname("Super")
                    .email("admin@workfinder.com")
                    .password("admin")
                    .role(UserRole.ADMIN)
                    .build();

            userRepository.save(employer);
            userRepository.save(worker);
            userRepository.save(admin);

            Vacancy javaVacancy = Vacancy.builder()
                    .nameOfVacancy("Junior Java Developer")
                    .description("Ми шукаємо талановитого розробника для підтримки легасі коду.")
                    .requirements("Java Core, Spring Boot, SQL")
                    .salary(1500)
                    .location("Kyiv")
                    .employmentType("Remote")
                    .experience("1 рік")
                    .dateOfVacancy(LocalDate.now())
                    .isActive(true)
                    .employer(employer)
                    .build();

            Vacancy devOpsVacancy = Vacancy.builder()
                    .nameOfVacancy("DevOps Engineer")
                    .description("Налаштування CI/CD, Docker, Kubernetes.")
                    .salary(3000)
                    .location("Lviv")
                    .employmentType("Office")
                    .isActive(true)
                    .employer(employer)
                    .build();

            vacancyRepository.save(javaVacancy);
            vacancyRepository.save(devOpsVacancy);

            Resume resume = Resume.builder()
                    .title("Java Developer")
                    .description("Працьовитий, швидко вчуся.")
                    .skills("Java, Spring, Hibernate, PostgreSQL")
                    .experience("Freelance - 1 year")
                    .education("KPI")
                    .location("Kyiv")
                    .employmentType("Remote")
                    .datePosted(LocalDate.now())
                    .isActive(true)
                    .worker(worker)
                    .build();

            resumeRepository.save(resume);

        }
    }
}