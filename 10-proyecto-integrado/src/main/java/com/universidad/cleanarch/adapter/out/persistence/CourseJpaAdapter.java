package com.universidad.cleanarch.adapter.out.persistence;

import com.universidad.cleanarch.adapter.out.persistence.mapper.CourseMapper;
import com.universidad.cleanarch.adapter.out.persistence.repository.SpringDataCourseRepository;
import com.universidad.cleanarch.application.port.output.CourseRepository;
import com.universidad.cleanarch.domain.model.Course;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/** Implementa {@link CourseRepository} usando Spring Data JPA. */
@Component
public class CourseJpaAdapter implements CourseRepository {

    private final SpringDataCourseRepository jpaRepository;
    private final CourseMapper mapper;

    public CourseJpaAdapter(SpringDataCourseRepository jpaRepository, CourseMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Course> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Course> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Course save(Course course) {
        var entity = mapper.toJpa(course);
        var saved  = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
}
