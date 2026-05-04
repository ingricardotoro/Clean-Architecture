package com.universidad.cleanarch.m05.application.service;

import com.universidad.cleanarch.m05.application.command.RegisterStudentCommand;
import com.universidad.cleanarch.m05.application.port.input.RegisterStudentUseCase;
import com.universidad.cleanarch.m05.application.port.output.StudentRepository;
import com.universidad.cleanarch.m05.domain.Student;

/**
 * SERVICIO DE APLICACIÓN — Implementa el caso de uso de registro de estudiantes.
 *
 * <p>Coordina el proceso completo de registro:
 * <ol>
 *   <li>Verificar que el email no esté en uso</li>
 *   <li>Crear la entidad Student</li>
 *   <li>Persistirla a través del puerto de salida</li>
 * </ol>
 *
 * <p>OBSERVA los imports: solo Domain y Application. Sin Spring. Sin JPA.
 * Esto significa que el servicio es completamente testeable sin framework.
 */
public class RegisterStudentService implements RegisterStudentUseCase {

    private final StudentRepository studentRepository;

    public RegisterStudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student execute(RegisterStudentCommand command) {
        // Regla de negocio de la aplicación: el email debe ser único
        if (studentRepository.existsByEmail(command.email())) {
            throw new IllegalStateException(
                "Ya existe un estudiante registrado con el email: " + command.email()
            );
        }

        // Creamos la entidad usando el factory method del dominio
        Student newStudent = new Student(null, command.name(), command.email());

        // Delegamos la persistencia al puerto de salida
        return studentRepository.save(newStudent);
    }
}
