package com.universidad.cleanarch.m04.domain.model;

import java.util.Objects;

/**
 * ENTIDAD DE DOMINIO — Curso universitario.
 *
 * <p>Representa una materia o asignatura ofrecida en la universidad.
 * Contiene las reglas de negocio sobre capacidad y disponibilidad.
 */
public record Course(
        Long id,
        String name,
        String description,
        int maxCapacity
) {

    public Course {
        Objects.requireNonNull(name, "El nombre del curso es obligatorio");
        if (name.isBlank()) {
            throw new IllegalArgumentException("El nombre del curso no puede ser vacío");
        }
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException(
                "La capacidad máxima debe ser mayor a cero, se recibió: " + maxCapacity
            );
        }
    }

    /**
     * REGLA DE NEGOCIO: Un curso está lleno cuando las inscripciones actuales
     * igualan o superan su capacidad máxima.
     *
     * @param currentEnrollments número actual de estudiantes inscritos
     */
    public boolean isFull(int currentEnrollments) {
        return currentEnrollments >= maxCapacity;
    }

    /**
     * REGLA DE NEGOCIO: Los lugares disponibles en el curso.
     *
     * @param currentEnrollments número actual de estudiantes inscritos
     * @return cantidad de lugares disponibles (nunca negativo)
     */
    public int availableSpots(int currentEnrollments) {
        return Math.max(0, maxCapacity - currentEnrollments);
    }
}
