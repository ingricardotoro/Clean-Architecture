package com.universidad.cleanarch.application.port.output;

import com.universidad.cleanarch.domain.model.Student;
import java.util.List;
import java.util.Optional;

/**
 * CAPA 2 — APLICACIÓN (Puerto de Salida)
 * Contrato de persistencia para estudiantes.
 * La implementación JPA vive en adapter/out/persistence/.
 */
public interface StudentRepository {
    Optional<Student> findById(Long id);
    List<Student> findAll();
    boolean existsByEmail(String email);
    Student save(Student student);
}
