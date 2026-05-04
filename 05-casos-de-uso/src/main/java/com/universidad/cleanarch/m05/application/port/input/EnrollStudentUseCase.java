package com.universidad.cleanarch.m05.application.port.input;

import com.universidad.cleanarch.m05.application.command.EnrollStudentCommand;

/**
 * PUERTO DE ENTRADA — Caso de uso: inscribir un estudiante en un curso.
 *
 * <p>Retorna el ID de la inscripción creada para que el caller pueda
 * referenciarlo en operaciones futuras.
 */
public interface EnrollStudentUseCase {
    Long execute(EnrollStudentCommand command);
}
