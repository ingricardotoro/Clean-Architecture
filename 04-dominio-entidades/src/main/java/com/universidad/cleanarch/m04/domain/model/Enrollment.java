package com.universidad.cleanarch.m04.domain.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * ENTIDAD DE DOMINIO — Inscripción de un estudiante en un curso.
 *
 * <p>Representa la relación entre un {@link Student} y un {@link Course}.
 * Tiene identidad propia porque puede tener atributos propios (fecha, estado).
 *
 * <p>NOTA DE DISEÑO: {@code Enrollment} contiene las IDs de Student y Course,
 * no los objetos completos. Esto evita que la entidad cargue objetos que
 * quizás no necesita. Los casos de uso se encargan de cargar las relaciones.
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

    /**
     * Factory method para crear una nueva inscripción activa con la fecha de hoy.
     */
    public static Enrollment create(Long studentId, Long courseId) {
        return new Enrollment(null, studentId, courseId, LocalDate.now(), EnrollmentStatus.ACTIVE);
    }

    /**
     * Comprueba si esta inscripción involucra a un estudiante y curso específicos.
     * Útil para detectar inscripciones duplicadas.
     */
    public boolean involves(Long studentId, Long courseId) {
        return this.studentId.equals(studentId) && this.courseId.equals(courseId);
    }

    /** REGLA: Una inscripción activa puede ser cancelada. */
    public boolean isCancellable() {
        return status == EnrollmentStatus.ACTIVE;
    }

    /** Estados posibles de una inscripción. */
    public enum EnrollmentStatus {
        ACTIVE,     // Inscripción vigente
        COMPLETED,  // Curso completado
        CANCELLED   // Inscripción cancelada
    }
}
