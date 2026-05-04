package com.universidad.cleanarch.adapter;

import com.universidad.cleanarch.adapter.out.persistence.StudentJpaAdapter;
import com.universidad.cleanarch.adapter.out.persistence.entity.StudentJpaEntity;
import com.universidad.cleanarch.adapter.out.persistence.mapper.StudentMapper;
import com.universidad.cleanarch.adapter.out.persistence.repository.SpringDataStudentRepository;
import com.universidad.cleanarch.domain.model.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.*;

/**
 * Tests del adaptador JPA para estudiantes.
 *
 * <p>@DataJpaTest levanta SOLO el contexto JPA (sin controllers, sin use cases).
 * Usa H2 en memoria automáticamente.
 * Es más lento que los tests unitarios pero más rápido que @SpringBootTest.
 */
@DataJpaTest
@Import(StudentMapper.class)
@DisplayName("StudentJpaAdapter — Tests de Integración JPA")
class StudentJpaAdapterTest {

    @Autowired
    SpringDataStudentRepository jpaRepository;

    @Autowired
    StudentMapper mapper;

    @Test
    @DisplayName("Guarda y recupera un estudiante correctamente")
    void saves_and_retrieves_student() {
        StudentJpaAdapter adapter = new StudentJpaAdapter(jpaRepository, mapper);

        // given
        Student student = new Student(null, "Ana García", "ana@test.edu", 3.8);

        // when
        Student saved = adapter.save(student);

        // then
        assertThat(saved.id()).isNotNull();
        assertThat(saved.name()).isEqualTo("Ana García");
        assertThat(saved.email()).isEqualTo("ana@test.edu");
        assertThat(saved.gpa()).isEqualTo(3.8);
    }

    @Test
    @DisplayName("existsByEmail retorna true si el email está en uso")
    void email_exists_returns_true_when_email_is_registered() {
        StudentJpaAdapter adapter = new StudentJpaAdapter(jpaRepository, mapper);

        // given: guardamos un estudiante
        jpaRepository.save(new StudentJpaEntity(null, "Carlos", "carlos@test.edu", 3.0));

        // when / then
        assertThat(adapter.existsByEmail("carlos@test.edu")).isTrue();
        assertThat(adapter.existsByEmail("otro@test.edu")).isFalse();
    }

    @Test
    @DisplayName("findById retorna empty si el estudiante no existe")
    void find_by_id_returns_empty_when_not_found() {
        StudentJpaAdapter adapter = new StudentJpaAdapter(jpaRepository, mapper);

        assertThat(adapter.findById(999L)).isEmpty();
    }
}
