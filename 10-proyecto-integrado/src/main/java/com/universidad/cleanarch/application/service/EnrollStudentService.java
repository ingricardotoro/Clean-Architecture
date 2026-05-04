package com.universidad.cleanarch.application.service;

import com.universidad.cleanarch.application.command.EnrollStudentCommand;
import com.universidad.cleanarch.application.port.input.EnrollStudentUseCase;
import com.universidad.cleanarch.application.port.output.CourseRepository;
import com.universidad.cleanarch.application.port.output.EnrollmentRepository;
import com.universidad.cleanarch.application.port.output.StudentRepository;
import com.universidad.cleanarch.domain.exception.AlreadyEnrolledException;
import com.universidad.cleanarch.domain.exception.CourseFullException;
import com.universidad.cleanarch.domain.exception.CourseNotFoundException;
import com.universidad.cleanarch.domain.exception.StudentNotFoundException;
import com.universidad.cleanarch.domain.model.Course;
import com.universidad.cleanarch.domain.model.Enrollment;
import com.universidad.cleanarch.domain.model.Student;

/**
 * CAPA 2 — APLICACIÓN
 * Caso de uso: inscribir un estudiante en un curso.
 *
 * <p>Este es el caso de uso más complejo del sistema. Orquesta:
 * <ol>
 *   <li>Verificar que el estudiante existe</li>
 *   <li>Verificar que el curso existe</li>
 *   <li>Verificar que el curso no está lleno</li>
 *   <li>Verificar que el estudiante no está ya inscrito</li>
 *   <li>Crear y persistir la inscripción</li>
 * </ol>
 */
public class EnrollStudentService implements EnrollStudentUseCase {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public EnrollStudentService(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public Enrollment execute(EnrollStudentCommand command) {
        Student student = studentRepository.findById(command.studentId())
                .orElseThrow(() -> new StudentNotFoundException(command.studentId()));

        Course course = courseRepository.findById(command.courseId())
                .orElseThrow(() -> new CourseNotFoundException(command.courseId()));

        int currentEnrollments = enrollmentRepository.countByCourseId(command.courseId());
        if (course.isFull(currentEnrollments)) {
            throw new CourseFullException(command.courseId());
        }

        if (enrollmentRepository.existsByStudentIdAndCourseId(command.studentId(), command.courseId())) {
            throw new AlreadyEnrolledException(command.studentId(), command.courseId());
        }

        Enrollment enrollment = Enrollment.create(student.id(), course.id());
        return enrollmentRepository.save(enrollment);
    }
}
