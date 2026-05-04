package com.universidad.cleanarch.application.port.input;

import com.universidad.cleanarch.domain.model.Student;

/** Puerto de entrada: obtener un estudiante por ID. */
public interface GetStudentUseCase {
    Student execute(Long studentId);
}
