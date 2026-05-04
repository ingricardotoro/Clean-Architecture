package com.universidad.cleanarch.m02.dip.correcto;

import java.util.Optional;

/**
 * ABSTRACCIÓN — Definida por la capa de alto nivel (aplicación).
 */
public interface CourseRepository {
    Optional<String> findNameById(Long id);
}
