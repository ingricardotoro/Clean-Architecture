package com.universidad.cleanarch.domain.exception;

/** Excepción de dominio: curso no encontrado. */
public class CourseNotFoundException extends RuntimeException {
    public CourseNotFoundException(Long id) {
        super("No se encontró el curso con ID: " + id);
    }
}
