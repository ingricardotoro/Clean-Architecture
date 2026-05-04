package com.universidad.cleanarch.domain.model;

import java.util.Objects;

/**
 * CAPA 1 — DOMINIO
 * Entidad de dominio: Curso universitario.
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
            throw new IllegalArgumentException("La capacidad máxima debe ser mayor a cero");
        }
    }

    /** El curso está lleno cuando las inscripciones igualan o superan la capacidad. */
    public boolean isFull(int currentEnrollments) {
        return currentEnrollments >= maxCapacity;
    }

    /** Retorna la cantidad de lugares disponibles. */
    public int availableSpots(int currentEnrollments) {
        return Math.max(0, maxCapacity - currentEnrollments);
    }
}
