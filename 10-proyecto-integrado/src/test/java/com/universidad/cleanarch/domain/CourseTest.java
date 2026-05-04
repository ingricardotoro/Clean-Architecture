package com.universidad.cleanarch.domain;

import com.universidad.cleanarch.domain.model.Course;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Course — Entidad de Dominio")
class CourseTest {

    @Test
    @DisplayName("Un curso está lleno cuando las inscripciones igualan la capacidad máxima")
    void course_is_full_when_enrollments_equal_max_capacity() {
        Course course = new Course(1L, "Arquitectura", "Desc", 30);
        assertThat(course.isFull(30)).isTrue();
    }

    @Test
    @DisplayName("Un curso no está lleno cuando las inscripciones son menores a la capacidad")
    void course_is_not_full_below_max_capacity() {
        Course course = new Course(1L, "Arquitectura", "Desc", 30);
        assertThat(course.isFull(29)).isFalse();
    }

    @Test
    @DisplayName("Los lugares disponibles se calculan correctamente")
    void available_spots_calculated_correctly() {
        Course course = new Course(1L, "Arquitectura", "Desc", 30);
        assertThat(course.availableSpots(20)).isEqualTo(10);
    }

    @Test
    @DisplayName("Los lugares disponibles nunca son negativos")
    void available_spots_never_negative() {
        Course course = new Course(1L, "Arquitectura", "Desc", 30);
        assertThat(course.availableSpots(35)).isEqualTo(0);
    }

    @Test
    @DisplayName("No se puede crear un curso con capacidad cero")
    void cannot_create_course_with_zero_capacity() {
        assertThatThrownBy(() -> new Course(1L, "Arquitectura", "Desc", 0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
