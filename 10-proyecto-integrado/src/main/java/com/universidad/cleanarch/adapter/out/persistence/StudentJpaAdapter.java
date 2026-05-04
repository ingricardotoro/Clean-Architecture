package com.universidad.cleanarch.adapter.out.persistence;

import com.universidad.cleanarch.adapter.out.persistence.mapper.StudentMapper;
import com.universidad.cleanarch.adapter.out.persistence.repository.SpringDataStudentRepository;
import com.universidad.cleanarch.application.port.output.StudentRepository;
import com.universidad.cleanarch.domain.model.Student;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * CAPA 3 — ADAPTADOR DE PERSISTENCIA
 * Implementa {@link StudentRepository} usando Spring Data JPA.
 *
 * <p>Este es el punto donde el dominio se conecta con la base de datos.
 * El uso de {@code @Component} aquí es correcto: es una clase de infraestructura.
 * Los casos de uso NO tienen esta anotación.
 */
@Component
public class StudentJpaAdapter implements StudentRepository {

    private final SpringDataStudentRepository jpaRepository;
    private final StudentMapper mapper;

    public StudentJpaAdapter(SpringDataStudentRepository jpaRepository, StudentMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Student> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Student> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }

    @Override
    public Student save(Student student) {
        var entity = mapper.toJpa(student);
        var saved  = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
}
