package com.universidad.cleanarch.adapter.out.persistence.repository;

import com.universidad.cleanarch.adapter.out.persistence.entity.CourseJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/** Repositorio de Spring Data JPA para cursos. */
public interface SpringDataCourseRepository extends JpaRepository<CourseJpaEntity, Long> {
}
