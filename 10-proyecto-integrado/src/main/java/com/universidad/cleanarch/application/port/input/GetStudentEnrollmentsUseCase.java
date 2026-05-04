package com.universidad.cleanarch.application.port.input;

import com.universidad.cleanarch.domain.model.Enrollment;
import java.util.List;

/** Puerto de entrada: obtener todas las inscripciones de un estudiante. */
public interface GetStudentEnrollmentsUseCase {
    List<Enrollment> execute(Long studentId);
}
