package com.universidad.cleanarch.application.service;

import com.universidad.cleanarch.application.port.input.GetStudentUseCase;
import com.universidad.cleanarch.application.port.output.StudentRepository;
import com.universidad.cleanarch.domain.exception.StudentNotFoundException;
import com.universidad.cleanarch.domain.model.Student;

/** Caso de uso: obtener un estudiante por ID. */
public class GetStudentService implements GetStudentUseCase {

    private final StudentRepository studentRepository;

    public GetStudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student execute(Long studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));
    }
}
