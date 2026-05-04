package com.universidad.cleanarch.m05.application.port.output;

import com.universidad.cleanarch.m05.domain.Student;
import java.util.Optional;

/**
 * PUERTO DE SALIDA — Contrato de persistencia de estudiantes.
 *
 * <p>Definido en la capa de Aplicación (no en Infraestructura).
 * La implementación JPA vive en la capa de Adaptadores.
 */
public interface StudentRepository {
    Optional<Student> findById(Long id);
    boolean existsByEmail(String email);
    Student save(Student student);
}
