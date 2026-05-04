package com.universidad.cleanarch.application.service;

import com.universidad.cleanarch.application.command.RegisterStudentCommand;
import com.universidad.cleanarch.application.port.input.RegisterStudentUseCase;
import com.universidad.cleanarch.application.port.output.StudentRepository;
import com.universidad.cleanarch.domain.model.Student;

/**
 * CAPA 2 — APLICACIÓN
 * Caso de uso: registrar un nuevo estudiante.
 *
 * <p>Sin @Service — la anotación de Spring va en BeanConfiguration.
 * Esto mantiene este servicio libre de dependencias del framework.
 */
public class RegisterStudentService implements RegisterStudentUseCase {

    private final StudentRepository studentRepository;

    public RegisterStudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student execute(RegisterStudentCommand command) {
        // Regla de negocio: el email debe ser único en el sistema
        if (studentRepository.existsByEmail(command.email())) {
            throw new IllegalStateException(
                "Ya existe un estudiante con el email: " + command.email()
            );
        }

        Student newStudent = new Student(null, command.name(), command.email(), 0.0);
        return studentRepository.save(newStudent);
    }
}
