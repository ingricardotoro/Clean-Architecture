package com.universidad.cleanarch.m05.domain;

/** Entidad de dominio para el módulo de casos de uso. */
public record Course(Long id, String name, int maxCapacity) {
    public Course {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        if (maxCapacity <= 0)
            throw new IllegalArgumentException("La capacidad debe ser mayor a cero");
    }

    public boolean isFull(int currentEnrollments) {
        return currentEnrollments >= maxCapacity;
    }
}
