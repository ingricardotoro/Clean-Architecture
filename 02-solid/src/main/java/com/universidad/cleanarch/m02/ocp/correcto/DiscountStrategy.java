package com.universidad.cleanarch.m02.ocp.correcto;

/**
 * ABSTRACCIÓN de OCP — El contrato que todos los descuentos deben cumplir.
 *
 * <p>Esta interfaz está CERRADA para modificación: una vez definida,
 * no necesita cambiar para agregar nuevos tipos de descuento.
 *
 * <p>Es ABIERTA para extensión: cualquier nuevo tipo de usuario
 * simplemente implementa esta interfaz sin tocar nada existente.
 */
public interface DiscountStrategy {

    /**
     * Calcula el descuento aplicado al precio original.
     *
     * @param originalPrice precio base sin descuento
     * @return el monto del descuento (no el precio final)
     */
    double calculate(double originalPrice);

    /**
     * Identifica a qué tipo de usuario aplica este descuento.
     */
    String userType();
}
