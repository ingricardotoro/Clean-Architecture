package com.universidad.cleanarch.domain.exception;

/** Excepción de dominio: el estudiante ya está inscrito en el curso. */
public class AlreadyEnrolledException extends RuntimeException {
    public AlreadyEnrolledException(Long studentId, Long courseId) {
        super("El estudiante " + studentId + " ya está inscrito en el curso " + courseId);
    }
}
