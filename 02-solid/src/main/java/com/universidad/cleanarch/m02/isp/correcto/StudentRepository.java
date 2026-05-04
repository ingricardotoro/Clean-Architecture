package com.universidad.cleanarch.m02.isp.correcto;

import java.util.List;
import java.util.Optional;

/**
 * APLICACIÓN de ISP — Puerto específico para persistencia de estudiantes.
 *
 * <p>Solo contiene lo que es relevante para la persistencia.
 * Una implementación JPA puede cumplir este contrato sin sorpresas.
 */
public interface StudentRepository {
    Optional<Student> findById(Long id);
    List<Student> findAll();
    Student save(Student student);
    void deleteById(Long id);
}
