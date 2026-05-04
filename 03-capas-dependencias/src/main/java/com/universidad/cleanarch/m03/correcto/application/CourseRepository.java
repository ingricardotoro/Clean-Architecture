package com.universidad.cleanarch.m03.correcto.application;

import com.universidad.cleanarch.m03.correcto.domain.Course;
import java.util.List;
import java.util.Optional;

/**
 * CAPA 2 — APLICACIÓN (Puerto de Salida)
 *
 * <p>Interfaz definida por la capa de Aplicación.
 * La capa de Adaptadores la implementa, pero NO la define.
 *
 * <p>REGLA DE DEPENDENCIA: Esta interfaz vive en Application.
 * La implementación (JPA Adapter) vive en Adapters.
 * Así la dependencia apunta hacia adentro.
 */
public interface CourseRepository {
    Optional<Course> findById(Long id);
    List<Course> findAll();
    Course save(Course course);
}
