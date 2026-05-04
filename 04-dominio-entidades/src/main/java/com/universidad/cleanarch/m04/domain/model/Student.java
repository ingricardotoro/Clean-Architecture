package com.universidad.cleanarch.m04.domain.model;

import com.universidad.cleanarch.m04.domain.valueobject.Email;
import com.universidad.cleanarch.m04.domain.valueobject.GradePoint;
import java.util.Objects;

/**
 * ENTIDAD DE DOMINIO — Estudiante.
 *
 * <p>Representa a un estudiante matriculado en la universidad.
 * Sus invariantes (reglas que siempre deben cumplirse) están protegidas
 * en el constructor.
 *
 * <p>NOTA DE DISEÑO: Usamos un record para la inmutabilidad.
 * En un dominio donde el estudiante puede "actualizarse" (cambiar email,
 * modificar GPA), el record nos obliga a crear una nueva instancia,
 * lo cual es una práctica sana en diseño funcional.
 *
 * <p>COMPARACIÓN DE IDENTIDAD: Dos Student con el mismo ID son el mismo
 * estudiante, aunque tengan diferentes nombres o emails.
 */
public record Student(
        Long id,
        String name,
        Email email,
        GradePoint gpa
) {

    public Student {
        Objects.requireNonNull(name, "El nombre del estudiante es obligatorio");
        if (name.isBlank()) {
            throw new IllegalArgumentException("El nombre del estudiante no puede ser vacío");
        }
        Objects.requireNonNull(email, "El email del estudiante es obligatorio");
        Objects.requireNonNull(gpa, "El GPA del estudiante es obligatorio");
    }

    /**
     * Factory method para crear un nuevo estudiante (sin ID aún — la BD lo asignará).
     *
     * <p>Un nuevo estudiante siempre comienza con GPA inicial de 0.0.
     * Esta es una regla de negocio: no existe estudiante que ingrese con GPA previo.
     */
    public static Student newStudent(String name, String emailAddress) {
        return new Student(null, name, new Email(emailAddress), GradePoint.initial());
    }

    /**
     * Crea una copia del estudiante con un GPA actualizado.
     * Usamos este patrón (copy-with-update) en lugar de mutar el objeto.
     */
    public Student withGpa(GradePoint newGpa) {
        return new Student(this.id, this.name, this.email, newGpa);
    }

    /** Un estudiante está en riesgo académico si su GPA < 3.0. */
    public boolean isAtRisk() {
        return gpa.isAtRisk();
    }

    /** Un estudiante es elegible para beca si su GPA >= 3.5. */
    public boolean isEligibleForScholarship() {
        return gpa.meetsScholarshipRequirement();
    }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s', email='%s', gpa=%s}",
                id, name, email, gpa);
    }
}
