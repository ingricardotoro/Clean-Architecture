package com.universidad.cleanarch.application.service;

import com.universidad.cleanarch.application.port.input.GetStudentEnrollmentsUseCase;
import com.universidad.cleanarch.application.port.output.EnrollmentRepository;
import com.universidad.cleanarch.application.port.output.StudentRepository;
import com.universidad.cleanarch.domain.exception.StudentNotFoundException;
import com.universidad.cleanarch.domain.model.Enrollment;
import java.util.List;

/** Caso de uso: obtener todas las inscripciones de un estudiante. */
public class GetStudentEnrollmentsService implements GetStudentEnrollmentsUseCase {

    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;

    public GetStudentEnrollmentsService(
            StudentRepository studentRepository,
            EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public List<Enrollment> execute(Long studentId) {
        // Verificar que el estudiante existe antes de buscar sus inscripciones
        studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));

        return enrollmentRepository.findByStudentId(studentId);
    }
}
