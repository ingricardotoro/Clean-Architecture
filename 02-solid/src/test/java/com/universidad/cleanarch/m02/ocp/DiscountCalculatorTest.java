package com.universidad.cleanarch.m02.ocp;

import com.universidad.cleanarch.m02.ocp.correcto.DiscountCalculator;
import com.universidad.cleanarch.m02.ocp.correcto.ProfessorDiscountStrategy;
import com.universidad.cleanarch.m02.ocp.correcto.StudentDiscountStrategy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("OCP — DiscountCalculator (Cerrado para modificación)")
class DiscountCalculatorTest {

    private final DiscountCalculator calculator = new DiscountCalculator(
            List.of(new StudentDiscountStrategy(), new ProfessorDiscountStrategy())
    );

    @Test
    @DisplayName("Aplica 20% de descuento a estudiantes")
    void applies_20_percent_discount_to_students() {
        assertThat(calculator.calculate("STUDENT", 100.0)).isEqualTo(20.0);
    }

    @Test
    @DisplayName("Aplica 30% de descuento a profesores")
    void applies_30_percent_discount_to_professors() {
        assertThat(calculator.calculate("PROFESSOR", 100.0)).isEqualTo(30.0);
    }

    @Test
    @DisplayName("Retorna 0 para tipos sin descuento configurado")
    void returns_zero_for_unknown_user_type() {
        assertThat(calculator.calculate("ALUMNI", 100.0)).isEqualTo(0.0);
    }

    @Test
    @DisplayName("Se puede agregar ALUMNI sin modificar el calculador (demostración OCP)")
    void new_strategy_can_be_added_without_modifying_calculator() {
        // DEMOSTRACIÓN de OCP: agregamos ALUMNI sin tocar DiscountCalculator
        // Solo creamos una nueva implementación de DiscountStrategy
        var alumniStrategy = new com.universidad.cleanarch.m02.ocp.correcto.DiscountStrategy() {
            @Override public double calculate(double price) { return price * 0.10; }
            @Override public String userType() { return "ALUMNI"; }
        };

        var calculatorWithAlumni = new DiscountCalculator(List.of(
                new StudentDiscountStrategy(),
                new ProfessorDiscountStrategy(),
                alumniStrategy  // ← Nueva extensión, DiscountCalculator no se toca
        ));

        assertThat(calculatorWithAlumni.calculate("ALUMNI", 100.0)).isEqualTo(10.0);
        assertThat(calculatorWithAlumni.calculate("STUDENT", 100.0)).isEqualTo(20.0);
    }
}
