package com.universidad.cleanarch.m05.application.command;

/**
 * COMMAND — Input del caso de uso RegisterStudent.
 *
 * <p>Representa la intención del actor: "quiero registrar un estudiante
 * con este nombre y este email".
 *
 * <p>Es un objeto puro: sin anotaciones de Spring, Jackson, ni Bean Validation.
 * La validación básica ocurre en el constructor del record.
 */
public record RegisterStudentCommand(String name, String email) {

    public RegisterStudentCommand {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("El nombre es obligatorio para registrar un estudiante");
        if (email == null || email.isBlank())
            throw new IllegalArgumentException("El email es obligatorio para registrar un estudiante");
    }
}
