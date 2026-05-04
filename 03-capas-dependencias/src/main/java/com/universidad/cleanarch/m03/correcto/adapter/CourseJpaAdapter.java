package com.universidad.cleanarch.m03.correcto.adapter;

import com.universidad.cleanarch.m03.correcto.application.CourseRepository;
import com.universidad.cleanarch.m03.correcto.domain.Course;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * CAPA 3 — ADAPTADOR (Puerto de Salida implementado)
 *
 * <p>Este adaptador implementa {@link CourseRepository} (definido en Application)
 * y conecta la aplicación con la persistencia.
 *
 * <p>VERIFICA LA REGLA DE DEPENDENCIA en los imports:
 * <ul>
 *   <li>Importa de {@code application} ✅ (capa interna — implementa su interfaz)</li>
 *   <li>Importa de {@code domain} ✅ (capa interna)</li>
 *   <li>En el proyecto real importaría JPA aquí, lo cual está permitido en esta capa</li>
 * </ul>
 *
 * <p>NOTA: En esta demo usamos un Map en memoria para no necesitar JPA.
 * En el proyecto integrado (módulo 10), verás la implementación real con JPA.
 */
public class CourseJpaAdapter implements CourseRepository {

    // Simulamos la base de datos en memoria para este módulo
    private final Map<Long, Course> db = new ConcurrentHashMap<>();
    private long nextId = 1L;

    public CourseJpaAdapter() {
        // Datos de ejemplo
        db.put(1L, new Course(1L, "Arquitectura de Software", "Diseño de sistemas", 30));
        db.put(2L, new Course(2L, "Patrones de Diseño", "GoF y arquitecturales", 25));
        db.put(3L, new Course(3L, "Testing", "TDD y estrategias de testing", 20));
    }

    @Override
    public Optional<Course> findById(Long id) {
        return Optional.ofNullable(db.get(id));
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(db.values());
    }

    @Override
    public Course save(Course course) {
        Long id = course.id() != null ? course.id() : nextId++;
        Course saved = new Course(id, course.name(), course.description(), course.maxCapacity());
        db.put(id, saved);
        return saved;
    }
}
