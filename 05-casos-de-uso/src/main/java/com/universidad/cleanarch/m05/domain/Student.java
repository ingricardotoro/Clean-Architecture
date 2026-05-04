package com.universidad.cleanarch.m05.domain;

/** Entidad de dominio para el módulo de casos de uso. */
public record Student(Long id, String name, String email) {
    public Student {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("El nombre del estudiante es obligatorio");
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("El email del estudiante debe ser válido");
    }
}
