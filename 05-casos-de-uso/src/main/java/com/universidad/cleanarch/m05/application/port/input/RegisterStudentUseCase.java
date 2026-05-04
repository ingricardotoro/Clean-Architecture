package com.universidad.cleanarch.m05.application.port.input;

import com.universidad.cleanarch.m05.application.command.RegisterStudentCommand;
import com.universidad.cleanarch.m05.domain.Student;

/**
 * PUERTO DE ENTRADA — Caso de uso: registrar un estudiante.
 *
 * <p>Esta interfaz es el contrato que el mundo exterior usa para
 * registrar un nuevo estudiante en el sistema.
 *
 * <p>El Controller la usará, pero NO sabe que existe {@code RegisterStudentService}.
 */
public interface RegisterStudentUseCase {
    Student execute(RegisterStudentCommand command);
}
