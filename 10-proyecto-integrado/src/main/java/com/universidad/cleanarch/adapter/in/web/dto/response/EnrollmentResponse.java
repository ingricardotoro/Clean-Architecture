package com.universidad.cleanarch.adapter.in.web.dto.response;

import com.universidad.cleanarch.domain.model.Enrollment;
import java.time.LocalDate;

/** DTO de salida para representar una inscripción en la respuesta HTTP. */
public record EnrollmentResponse(
        Long id,
        Long studentId,
        Long courseId,
        LocalDate enrollmentDate,
        String status
) {
    public static EnrollmentResponse from(Enrollment enrollment) {
        return new EnrollmentResponse(
                enrollment.id(),
                enrollment.studentId(),
                enrollment.courseId(),
                enrollment.enrollmentDate(),
                enrollment.status().name()
        );
    }
}
