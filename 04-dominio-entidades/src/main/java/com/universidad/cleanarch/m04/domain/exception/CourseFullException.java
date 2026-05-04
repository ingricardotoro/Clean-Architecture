package com.universidad.cleanarch.m04.domain.exception;

/**
 * Excepción de dominio: el curso está lleno y no acepta más inscripciones.
 *
 * <p>Es una excepción de NEGOCIO (no de infraestructura). Vive en el dominio
 * porque "curso lleno" es una condición de negocio, no un error técnico.
 *
 * <p>La capa de adaptadores decidirá cómo presentar este error:
 * HTTP 409 Conflict, mensaje en consola, etc.
 */
public class CourseFullException extends RuntimeException {

    private final Long courseId;

    public CourseFullException(Long courseId) {
        super("El curso con ID " + courseId + " no tiene cupos disponibles");
        this.courseId = courseId;
    }

    public Long getCourseId() {
        return courseId;
    }
}
