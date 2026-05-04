package com.universidad.cleanarch.m02.ocp.correcto;

import java.util.List;

/**
 * APLICACIÓN de OCP — Calculador cerrado para modificación.
 *
 * <p>Esta clase NUNCA necesita modificarse para agregar un nuevo tipo de descuento.
 * Simplemente recibe las estrategias disponibles y delega el cálculo.
 *
 * <p>COMPARACIÓN directa con la violación:
 * <ul>
 *   <li>Violación: agregar ALUMNI → modificar {@link com.universidad.cleanarch.m02.ocp.violation.DiscountCalculator}</li>
 *   <li>Correcto: agregar ALUMNI → crear {@code AlumniDiscountStrategy}, nada más</li>
 * </ul>
 */
public class DiscountCalculator {

    private final List<DiscountStrategy> strategies;

    public DiscountCalculator(List<DiscountStrategy> strategies) {
        this.strategies = strategies;
    }

    /**
     * Calcula el descuento aplicable al tipo de usuario y precio dados.
     *
     * <p>Este método nunca necesita cambiar. El comportamiento se extiende
     * agregando nuevas implementaciones de {@link DiscountStrategy}.
     *
     * @return el monto del descuento, o {@code 0.0} si el tipo no tiene descuento
     */
    public double calculate(String userType, double originalPrice) {
        return strategies.stream()
                .filter(strategy -> strategy.userType().equals(userType))
                .findFirst()
                .map(strategy -> strategy.calculate(originalPrice))
                .orElse(0.0);
    }
}
