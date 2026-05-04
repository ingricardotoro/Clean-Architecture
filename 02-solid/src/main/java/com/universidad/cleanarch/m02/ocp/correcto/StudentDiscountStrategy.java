package com.universidad.cleanarch.m02.ocp.correcto;

/**
 * Estrategia de descuento para estudiantes.
 * Implementa {@link DiscountStrategy} sin modificar ninguna clase existente.
 *
 * <p>Para agregar este tipo, solo creamos esta clase. Nada más cambia.
 */
public record StudentDiscountStrategy() implements DiscountStrategy {

    @Override
    public double calculate(double originalPrice) {
        return originalPrice * 0.20; // 20%
    }

    @Override
    public String userType() {
        return "STUDENT";
    }
}
