package com.universidad.cleanarch.m09.domain;

import com.universidad.cleanarch.m04.domain.valueobject.GradePoint;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

/**
 * Tests del Value Object GradePoint.
 * Demuestra cómo testear Value Objects de forma exhaustiva y rápida.
 */
@DisplayName("GradePoint — Value Object")
class GradePointTest {

    @Test
    @DisplayName("GPA válido (0.0 - 4.0) se crea correctamente")
    void valid_gpa_created_successfully() {
        GradePoint gpa = new GradePoint(3.5);
        assertThat(gpa.value()).isEqualTo(3.5);
    }

    @ParameterizedTest(name = "GPA {0} es inválido")
    @ValueSource(doubles = {-0.1, 4.1, -1.0, 5.0})
    @DisplayName("GPA fuera de rango [0.0, 4.0] lanza excepción")
    void gpa_out_of_range_throws_exception(double invalidGpa) {
        assertThatThrownBy(() -> new GradePoint(invalidGpa))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("GPA < 3.0 está en riesgo")
    void gpa_below_3_is_at_risk() {
        assertThat(new GradePoint(2.9).isAtRisk()).isTrue();
        assertThat(new GradePoint(3.0).isAtRisk()).isFalse();
    }

    @Test
    @DisplayName("GPA >= 3.8 es excelente")
    void gpa_3_8_or_above_is_excellent() {
        assertThat(new GradePoint(3.8).isExcellent()).isTrue();
        assertThat(new GradePoint(3.7).isExcellent()).isFalse();
    }

    @Test
    @DisplayName("Dos GradePoints con el mismo valor son iguales (Value Object)")
    void two_grade_points_with_same_value_are_equal() {
        GradePoint gpa1 = new GradePoint(3.5);
        GradePoint gpa2 = new GradePoint(3.5);
        assertThat(gpa1).isEqualTo(gpa2);
        assertThat(gpa1.hashCode()).isEqualTo(gpa2.hashCode());
    }
}
