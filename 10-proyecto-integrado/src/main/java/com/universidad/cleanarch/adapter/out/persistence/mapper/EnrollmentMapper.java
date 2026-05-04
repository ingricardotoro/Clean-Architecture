package com.universidad.cleanarch.adapter.out.persistence.mapper;

import com.universidad.cleanarch.adapter.out.persistence.entity.EnrollmentJpaEntity;
import com.universidad.cleanarch.domain.model.Enrollment;
import org.springframework.stereotype.Component;

/** Mapper entre Enrollment (dominio) y EnrollmentJpaEntity. */
@Component
public class EnrollmentMapper {

    public Enrollment toDomain(EnrollmentJpaEntity entity) {
        return new Enrollment(
                entity.getId(),
                entity.getStudentId(),
                entity.getCourseId(),
                entity.getEnrollmentDate(),
                Enrollment.EnrollmentStatus.valueOf(entity.getStatus())
        );
    }

    public EnrollmentJpaEntity toJpa(Enrollment enrollment) {
        return new EnrollmentJpaEntity(
                enrollment.id(),
                enrollment.studentId(),
                enrollment.courseId(),
                enrollment.enrollmentDate(),
                enrollment.status().name()
        );
    }
}
