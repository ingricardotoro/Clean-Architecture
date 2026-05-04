package com.universidad.cleanarch.m02.ocp.violation;

/**
 * VIOLACIÓN de OCP — Cada nuevo tipo de usuario requiere modificar este método.
 *
 * <p>PROBLEMA: El método {@code calculate} conoce todos los tipos de usuarios.
 * Cuando el negocio pide agregar un nuevo tipo (ALUMNI, STAFF, ONLINE_STUDENT),
 * debes modificar esta clase que ya funciona, arriesgando romper los casos existentes.
 *
 * <p>SEÑAL DE ALERTA: Un {@code if-else} o {@code switch} que crece con el tiempo
 * es frecuentemente un síntoma de violación de OCP.
 *
 * @see com.universidad.cleanarch.m02.ocp.correcto Versión con OCP aplicado
 */
public class DiscountCalculator {

    /**
     * Calcula el descuento para un usuario.
     *
     * <p>PROBLEMA: Para agregar ALUMNI, modificas este método.
     * Para cambiar el descuento de STUDENT, modificas este método.
     * Cualquier cambio en cualquier tipo impacta TODA la clase.
     */
    public double calculate(String userType, double originalPrice) {
        if ("STUDENT".equals(userType)) {
            return originalPrice * 0.20;       // 20% de descuento

        } else if ("PROFESSOR".equals(userType)) {
            return originalPrice * 0.30;       // 30% de descuento

        } else if ("STAFF".equals(userType)) {
            return originalPrice * 0.15;       // 15% de descuento

            // ← Para agregar ALUMNI aquí, modificas una clase que ya funciona
            // ← Para agregar ONLINE_STUDENT, modificas una clase que ya funciona
            // ← Cada modificación arriesga romper los casos anteriores
        }

        return 0.0; // Sin descuento
    }
}
