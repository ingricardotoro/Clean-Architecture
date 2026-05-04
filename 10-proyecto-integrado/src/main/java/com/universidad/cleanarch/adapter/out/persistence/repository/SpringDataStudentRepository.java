package com.universidad.cleanarch.adapter.out.persistence.repository;

import com.universidad.cleanarch.adapter.out.persistence.entity.StudentJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio de Spring Data JPA para estudiantes.
 *
 * <p>Esta interfaz SOLO vive en la capa de Adaptadores.
 * La capa de Aplicación NO la conoce. Extiende {@code JpaRepository}
 * (una interfaz de Spring), por eso no puede estar en el dominio ni en la aplicación.
 */
public interface SpringDataStudentRepository extends JpaRepository<StudentJpaEntity, Long> {
    boolean existsByEmail(String email);
}
