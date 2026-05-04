package com.universidad.cleanarch.adapter.out.persistence;

import com.universidad.cleanarch.adapter.out.persistence.mapper.EnrollmentMapper;
import com.universidad.cleanarch.adapter.out.persistence.repository.SpringDataEnrollmentRepository;
import com.universidad.cleanarch.application.port.output.EnrollmentRepository;
import com.universidad.cleanarch.domain.model.Enrollment;
import org.springframework.stereotype.Component;

import java.util.List;

/** Implementa {@link EnrollmentRepository} usando Spring Data JPA. */
@Component
public class EnrollmentJpaAdapter implements EnrollmentRepository {

    private final SpringDataEnrollmentRepository jpaRepository;
    private final EnrollmentMapper mapper;

    public EnrollmentJpaAdapter(SpringDataEnrollmentRepository jpaRepository, EnrollmentMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public boolean existsByStudentIdAndCourseId(Long studentId, Long courseId) {
        return jpaRepository.existsByStudentIdAndCourseId(studentId, courseId);
    }

    @Override
    public int countByCourseId(Long courseId) {
        return jpaRepository.countByCourseId(courseId);
    }

    @Override
    public Enrollment save(Enrollment enrollment) {
        var entity = mapper.toJpa(enrollment);
        var saved  = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public List<Enrollment> findByStudentId(Long studentId) {
        return jpaRepository.findByStudentId(studentId).stream()
                .map(mapper::toDomain)
                .toList();
    }
}
