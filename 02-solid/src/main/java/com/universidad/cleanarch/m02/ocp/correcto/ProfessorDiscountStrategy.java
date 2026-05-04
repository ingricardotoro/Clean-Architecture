package com.universidad.cleanarch.m02.ocp.correcto;

/**
 * Estrategia de descuento para profesores.
 * Extensión sin modificación — el {@link DiscountCalculator} no necesita cambiar.
 */
public record ProfessorDiscountStrategy() implements DiscountStrategy {

    @Override
    public double calculate(double originalPrice) {
        return originalPrice * 0.30; // 30%
    }

    @Override
    public String userType() {
        return "PROFESSOR";
    }
}
