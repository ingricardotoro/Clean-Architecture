package com.universidad.cleanarch.m05.application.port.output;

import com.universidad.cleanarch.m05.domain.Course;
import java.util.Optional;

/**
 * PUERTO DE SALIDA — Contrato de persistencia de cursos.
 */
public interface CourseRepository {
    Optional<Course> findById(Long id);
    int countEnrollmentsByCourseId(Long courseId);
}
