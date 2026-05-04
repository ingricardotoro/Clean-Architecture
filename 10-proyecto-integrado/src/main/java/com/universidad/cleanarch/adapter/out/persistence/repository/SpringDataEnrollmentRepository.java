package com.universidad.cleanarch.adapter.out.persistence.repository;

import com.universidad.cleanarch.adapter.out.persistence.entity.EnrollmentJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/** Repositorio de Spring Data JPA para inscripciones. */
public interface SpringDataEnrollmentRepository extends JpaRepository<EnrollmentJpaEntity, Long> {
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
    int countByCourseId(Long courseId);
    List<EnrollmentJpaEntity> findByStudentId(Long studentId);
}
