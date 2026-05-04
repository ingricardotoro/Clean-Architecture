package com.universidad.cleanarch.application.port.input;

import com.universidad.cleanarch.application.command.RegisterStudentCommand;
import com.universidad.cleanarch.domain.model.Student;

/** Puerto de entrada: registrar un nuevo estudiante. */
public interface RegisterStudentUseCase {
    Student execute(RegisterStudentCommand command);
}
