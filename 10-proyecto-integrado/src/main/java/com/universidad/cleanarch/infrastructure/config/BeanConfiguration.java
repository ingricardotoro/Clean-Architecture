package com.universidad.cleanarch.infrastructure.config;

import com.universidad.cleanarch.adapter.out.persistence.CourseJpaAdapter;
import com.universidad.cleanarch.adapter.out.persistence.EnrollmentJpaAdapter;
import com.universidad.cleanarch.adapter.out.persistence.StudentJpaAdapter;
import com.universidad.cleanarch.application.port.input.*;
import com.universidad.cleanarch.application.port.output.CourseRepository;
import com.universidad.cleanarch.application.port.output.EnrollmentRepository;
import com.universidad.cleanarch.application.port.output.StudentRepository;
import com.universidad.cleanarch.application.service.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * CAPA 4 — INFRAESTRUCTURA
 * Configuración de inyección de dependencias.
 *
 * <p>Este es el "ensamblador" del sistema. Conecta los adaptadores con
 * los casos de uso, sin que ninguno de ellos se conozca directamente.
 *
 * <p>PUNTO CLAVE EDUCATIVO: Los casos de uso NO tienen @Service.
 * Spring los gestiona aquí, en la capa más externa.
 * Si cambias de Spring a otro framework, solo modificas esta clase.
 */
@Configuration
public class BeanConfiguration {

    // ─────────────────────────────────────────────────────────────────────
    // Puertos de Salida → Adaptadores JPA
    // (Los adaptadores ya tienen @Component, estos beans son para claridad)
    // ─────────────────────────────────────────────────────────────────────

    @Bean
    public StudentRepository studentRepository(StudentJpaAdapter adapter) {
        return adapter;
    }

    @Bean
    public CourseRepository courseRepository(CourseJpaAdapter adapter) {
        return adapter;
    }

    @Bean
    public EnrollmentRepository enrollmentRepository(EnrollmentJpaAdapter adapter) {
        return adapter;
    }

    // ─────────────────────────────────────────────────────────────────────
    // Casos de Uso → Sus Implementaciones
    // ─────────────────────────────────────────────────────────────────────

    @Bean
    public RegisterStudentUseCase registerStudentUseCase(StudentRepository repo) {
        return new RegisterStudentService(repo);
    }

    @Bean
    public GetStudentUseCase getStudentUseCase(StudentRepository repo) {
        return new GetStudentService(repo);
    }

    @Bean
    public GetAllStudentsUseCase getAllStudentsUseCase(StudentRepository repo) {
        return new GetAllStudentsService(repo);
    }

    @Bean
    public CreateCourseUseCase createCourseUseCase(CourseRepository repo) {
        return new CreateCourseService(repo);
    }

    @Bean
    public GetAllCoursesUseCase getAllCoursesUseCase(CourseRepository repo) {
        return new GetAllCoursesService(repo);
    }

    @Bean
    public EnrollStudentUseCase enrollStudentUseCase(
            StudentRepository studentRepo,
            CourseRepository courseRepo,
            EnrollmentRepository enrollRepo) {
        return new EnrollStudentService(studentRepo, courseRepo, enrollRepo);
    }

    @Bean
    public GetStudentEnrollmentsUseCase getStudentEnrollmentsUseCase(
            StudentRepository studentRepo,
            EnrollmentRepository enrollRepo) {
        return new GetStudentEnrollmentsService(studentRepo, enrollRepo);
    }
}
