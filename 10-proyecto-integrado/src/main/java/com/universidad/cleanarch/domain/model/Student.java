package com.universidad.cleanarch.domain.model;

import java.util.Objects;

/**
 * CAPA 1 — DOMINIO
 * Entidad de dominio: Estudiante.
 *
 * <p>Clase más pura del sistema. Sin imports de frameworks.
 * Contiene las reglas de negocio fundamentales del estudiante.
 */
public record Student(
        Long id,
        String name,
        String email,
        double gpa
) {

    public Student {
        Objects.requireNonNull(name, "El nombre del estudiante es obligatorio");
        if (name.isBlank()) {
            throw new IllegalArgumentException("El nombre del estudiante no puede ser vacío");
        }
        Objects.requireNonNull(email, "El email del estudiante es obligatorio");
        if (!email.contains("@")) {
            throw new IllegalArgumentException("El email del estudiante no es válido: " + email);
        }
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("El GPA debe estar entre 0.0 y 4.0");
        }
    }

    /** Un estudiante está en riesgo académico si su GPA es menor a 3.0. */
    public boolean isAtRisk() {
        return gpa < 3.0;
    }

    /** Un estudiante es elegible para beca si su GPA es mayor o igual a 3.5. */
    public boolean isEligibleForScholarship() {
        return gpa >= 3.5;
    }

    /** Crea una copia del estudiante con GPA actualizado (inmutabilidad). */
    public Student withGpa(double newGpa) {
        return new Student(this.id, this.name, this.email, newGpa);
    }
}
