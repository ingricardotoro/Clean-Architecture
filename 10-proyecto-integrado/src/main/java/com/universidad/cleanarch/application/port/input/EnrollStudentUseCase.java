package com.universidad.cleanarch.application.port.input;

import com.universidad.cleanarch.application.command.EnrollStudentCommand;
import com.universidad.cleanarch.domain.model.Enrollment;

/** Puerto de entrada: inscribir un estudiante en un curso. */
public interface EnrollStudentUseCase {
    Enrollment execute(EnrollStudentCommand command);
}
