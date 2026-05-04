package com.universidad.cleanarch.m03.correcto.application;

import com.universidad.cleanarch.m03.correcto.domain.Course;
import java.util.List;

/**
 * CAPA 2 — APLICACIÓN (Servicio / Interactor)
 *
 * <p>Implementa la lógica del caso de uso "obtener todos los cursos".
 *
 * <p>VERIFICA LA REGLA DE DEPENDENCIA en los imports:
 * <ul>
 *   <li>Importa de {@code domain} ✅ (capa interna)</li>
 *   <li>Importa de {@code application} ✅ (misma capa)</li>
 *   <li>NO importa de {@code adapter} ni {@code infrastructure} ✅</li>
 * </ul>
 */
public class GetCoursesService {

    // Solo conoce la INTERFAZ (contrato), no la implementación
    private final CourseRepository courseRepository;

    public GetCoursesService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> execute() {
        return courseRepository.findAll();
    }
}
