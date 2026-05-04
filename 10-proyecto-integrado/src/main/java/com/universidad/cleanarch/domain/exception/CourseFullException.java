package com.universidad.cleanarch.domain.exception;

/** Excepción de dominio: el curso no tiene cupos disponibles. */
public class CourseFullException extends RuntimeException {
    public CourseFullException(Long courseId) {
        super("El curso con ID " + courseId + " no tiene cupos disponibles");
    }
}
