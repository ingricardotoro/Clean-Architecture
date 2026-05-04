package com.universidad.cleanarch.adapter.out.persistence.mapper;

import com.universidad.cleanarch.adapter.out.persistence.entity.CourseJpaEntity;
import com.universidad.cleanarch.domain.model.Course;
import org.springframework.stereotype.Component;

/** Mapper entre Course (dominio) y CourseJpaEntity. */
@Component
public class CourseMapper {

    public Course toDomain(CourseJpaEntity entity) {
        return new Course(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getMaxCapacity()
        );
    }

    public CourseJpaEntity toJpa(Course course) {
        return new CourseJpaEntity(
                course.id(),
                course.name(),
                course.description(),
                course.maxCapacity()
        );
    }
}
