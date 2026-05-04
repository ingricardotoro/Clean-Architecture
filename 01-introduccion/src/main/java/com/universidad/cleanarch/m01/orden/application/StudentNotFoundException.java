package com.universidad.cleanarch.m01.orden.application;

/**
 * Excepción de dominio/aplicación para cuando no se encuentra un estudiante.
 *
 * <p>Vive en la capa de Aplicación porque es una condición de negocio:
 * "se pidió algo que no existe en el sistema".
 *
 * <p>NO es una excepción de infraestructura (como {@code SQLException}).
 */
public class StudentNotFoundException extends RuntimeException {

    private final Long studentId;

    public StudentNotFoundException(Long studentId) {
        super("No se encontró el estudiante con ID: " + studentId);
        this.studentId = studentId;
    }

    public Long getStudentId() {
        return studentId;
    }
}
