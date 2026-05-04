package com.universidad.cleanarch.application.port.output;

import com.universidad.cleanarch.domain.model.Enrollment;
import java.util.List;

/** Contrato de persistencia para inscripciones. */
public interface EnrollmentRepository {
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
    int countByCourseId(Long courseId);
    Enrollment save(Enrollment enrollment);
    List<Enrollment> findByStudentId(Long studentId);
}
