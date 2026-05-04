package com.universidad.cleanarch.domain.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * CAPA 1 — DOMINIO
 * Entidad de dominio: Inscripción de un estudiante en un curso.
 */
public record Enrollment(
        Long id,
        Long studentId,
        Long courseId,
        LocalDate enrollmentDate,
        EnrollmentStatus status
) {

    public Enrollment {
        Objects.requireNonNull(studentId, "El ID del estudiante es obligatorio");
        Objects.requireNonNull(courseId, "El ID del curso es obligatorio");
        Objects.requireNonNull(enrollmentDate, "La fecha de inscripción es obligatoria");
        Objects.requireNonNull(status, "El estado de la inscripción es obligatorio");
    }

    /** Crea una nueva inscripción activa con la fecha actual. */
    public static Enrollment create(Long studentId, Long courseId) {
        return new Enrollment(null, studentId, courseId, LocalDate.now(), EnrollmentStatus.ACTIVE);
    }

    public enum EnrollmentStatus {
        ACTIVE, COMPLETED, CANCELLED
    }
}
