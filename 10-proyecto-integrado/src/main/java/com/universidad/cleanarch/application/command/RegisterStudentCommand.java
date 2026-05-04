package com.universidad.cleanarch.application.command;

/** Input del caso de uso RegisterStudent. */
public record RegisterStudentCommand(String name, String email) {
    public RegisterStudentCommand {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("El nombre es obligatorio");
        if (email == null || email.isBlank())
            throw new IllegalArgumentException("El email es obligatorio");
    }
}
