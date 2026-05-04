package com.universidad.cleanarch.m03.correcto.domain;

/**
 * CAPA 1 — DOMINIO
 *
 * <p>Entidad de dominio. No importa nada externo.
 * No sabe que existe Spring, JPA, ni HTTP.
 * Es el código más estable del sistema.
 */
public record Course(Long id, String name, String description, int maxCapacity) {

    public Course {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        }
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("La capacidad máxima debe ser mayor a cero");
        }
    }

    /** Regla de negocio: un curso está lleno cuando alcanza su capacidad máxima. */
    public boolean isFull(int currentEnrollments) {
        return currentEnrollments >= maxCapacity;
    }
}
