package com.universidad.cleanarch.application.command;

/** Input del caso de uso CreateCourse. */
public record CreateCourseCommand(String name, String description, int maxCapacity) {
    public CreateCourseCommand {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        if (maxCapacity <= 0)
            throw new IllegalArgumentException("La capacidad debe ser mayor a cero");
    }
}
