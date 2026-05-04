package com.universidad.cleanarch.application.service;

import com.universidad.cleanarch.application.port.input.GetAllStudentsUseCase;
import com.universidad.cleanarch.application.port.output.StudentRepository;
import com.universidad.cleanarch.domain.model.Student;
import java.util.List;

/** Caso de uso: listar todos los estudiantes. */
public class GetAllStudentsService implements GetAllStudentsUseCase {

    private final StudentRepository studentRepository;

    public GetAllStudentsService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> execute() {
        return studentRepository.findAll();
    }
}
