package com.universidad.cleanarch.application.port.input;

import com.universidad.cleanarch.domain.model.Student;
import java.util.List;

/** Puerto de entrada: obtener todos los estudiantes. */
public interface GetAllStudentsUseCase {
    List<Student> execute();
}
