package com.universidad.cleanarch.adapter.in.web.dto.response;

import com.universidad.cleanarch.domain.model.Student;

/**
 * DTO de salida para representar un estudiante en la respuesta HTTP.
 *
 * <p>Separa la representación externa del dominio interno.
 * Podríamos cambiar los nombres de los campos aquí sin tocar el dominio.
 */
public record StudentResponse(
        Long id,
        String name,
        String email,
        double gpa,
        boolean atRisk,
        boolean eligibleForScholarship
) {
    /** Convierte la entidad de dominio en el DTO de respuesta. */
    public static StudentResponse from(Student student) {
        return new StudentResponse(
                student.id(),
                student.name(),
                student.email(),
                student.gpa(),
                student.isAtRisk(),
                student.isEligibleForScholarship()
        );
    }
}
