package com.universidad.cleanarch.adapter.out.persistence.mapper;

import com.universidad.cleanarch.adapter.out.persistence.entity.StudentJpaEntity;
import com.universidad.cleanarch.domain.model.Student;
import org.springframework.stereotype.Component;

/**
 * MAPPER — Traduce entre Student (dominio) y StudentJpaEntity (JPA).
 *
 * <p>El mapper vive en la capa de Adaptadores.
 * Es el único punto donde el dominio y JPA se "tocan".
 */
@Component
public class StudentMapper {

    /** JPA Entity → Entidad de Dominio */
    public Student toDomain(StudentJpaEntity entity) {
        return new Student(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getGpa()
        );
    }

    /** Entidad de Dominio → JPA Entity */
    public StudentJpaEntity toJpa(Student student) {
        return new StudentJpaEntity(
                student.id(),
                student.name(),
                student.email(),
                student.gpa()
        );
    }
}
