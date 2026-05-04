package com.universidad.cleanarch.domain.exception;

/** Excepción de dominio: estudiante no encontrado. */
public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Long id) {
        super("No se encontró el estudiante con ID: " + id);
    }
}
