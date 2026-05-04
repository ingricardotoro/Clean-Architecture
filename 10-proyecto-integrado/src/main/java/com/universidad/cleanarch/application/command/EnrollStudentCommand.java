package com.universidad.cleanarch.application.command;

/** Input del caso de uso EnrollStudent. */
public record EnrollStudentCommand(Long studentId, Long courseId) {
    public EnrollStudentCommand {
        if (studentId == null || studentId <= 0)
            throw new IllegalArgumentException("StudentId inválido");
        if (courseId == null || courseId <= 0)
            throw new IllegalArgumentException("CourseId inválido");
    }
}
