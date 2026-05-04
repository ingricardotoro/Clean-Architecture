package com.universidad.cleanarch.application.port.output;

import com.universidad.cleanarch.domain.model.Course;
import java.util.List;
import java.util.Optional;

/** Contrato de persistencia para cursos. */
public interface CourseRepository {
    Optional<Course> findById(Long id);
    List<Course> findAll();
    Course save(Course course);
}
