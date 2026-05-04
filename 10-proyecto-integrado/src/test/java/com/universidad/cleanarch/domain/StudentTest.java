package com.universidad.cleanarch.domain;

import com.universidad.cleanarch.domain.model.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

/**
 * Tests de la entidad de dominio Student.
 *
 * <p>OBSERVA: No hay @SpringBootTest ni @ExtendWith(MockitoExtension.class).
 * Estos tests son Java puro. Se ejecutan en milisegundos.
 */
@DisplayName("Student — Entidad de Dominio")
class StudentTest {

    @Test
    @DisplayName("Un estudiante con GPA < 3.0 está en riesgo académico")
    void student_with_gpa_below_3_is_at_risk() {
        Student student = new Student(1L, "Ana García", "ana@uni.edu", 2.8);
        assertThat(student.isAtRisk()).isTrue();
    }

    @Test
    @DisplayName("Un estudiante con GPA >= 3.0 no está en riesgo")
    void student_with_gpa_3_or_above_is_not_at_risk() {
        Student student = new Student(1L, "Carlos", "carlos@uni.edu", 3.0);
        assertThat(student.isAtRisk()).isFalse();
    }

    @Test
    @DisplayName("Un estudiante con GPA >= 3.5 es elegible para beca")
    void student_with_gpa_above_3_5_is_eligible_for_scholarship() {
        Student student = new Student(1L, "María", "maria@uni.edu", 3.7);
        assertThat(student.isEligibleForScholarship()).isTrue();
    }

    @Test
    @DisplayName("Un estudiante con GPA < 3.5 no es elegible para beca")
    void student_with_gpa_below_3_5_is_not_eligible_for_scholarship() {
        Student student = new Student(1L, "Juan", "juan@uni.edu", 3.2);
        assertThat(student.isEligibleForScholarship()).isFalse();
    }

    @Test
    @DisplayName("No se puede crear un estudiante con nombre vacío")
    void cannot_create_student_with_blank_name() {
        assertThatThrownBy(() -> new Student(1L, "", "ana@uni.edu", 3.0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("nombre");
    }

    @Test
    @DisplayName("No se puede crear un estudiante con email inválido")
    void cannot_create_student_with_invalid_email() {
        assertThatThrownBy(() -> new Student(1L, "Ana", "no-es-email", 3.0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("email");
    }

    @Test
    @DisplayName("No se puede crear un estudiante con GPA mayor a 4.0")
    void cannot_create_student_with_gpa_above_4() {
        assertThatThrownBy(() -> new Student(1L, "Ana", "ana@uni.edu", 4.1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("GPA");
    }

    @Test
    @DisplayName("withGpa crea una nueva instancia con el GPA actualizado")
    void with_gpa_creates_new_instance() {
        Student original = new Student(1L, "Ana", "ana@uni.edu", 3.0);
        Student updated = original.withGpa(3.8);

        assertThat(updated.gpa()).isEqualTo(3.8);
        assertThat(original.gpa()).isEqualTo(3.0); // El original no cambia (inmutabilidad)
    }
}
