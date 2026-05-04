package com.universidad.cleanarch.m04.domain.valueobject;

/**
 * VALUE OBJECT — Representa el GPA (Grade Point Average) de un estudiante.
 *
 * <p>Garantiza que el GPA siempre esté en el rango [0.0, 4.0].
 * Es imposible crear un {@code GradePoint} fuera de ese rango.
 *
 * <p>COMPARACIÓN POR VALOR: Dos {@code GradePoint} con el mismo valor son iguales.
 * No tienen identidad propia — solo importa el número.
 */
public record GradePoint(double value) {

    public static final double MIN = 0.0;
    public static final double MAX = 4.0;

    public GradePoint {
        if (value < MIN || value > MAX) {
            throw new IllegalArgumentException(
                String.format("El GPA debe estar entre %.1f y %.1f, se recibió: %.2f", MIN, MAX, value)
            );
        }
    }

    /** GPA de inicio para un estudiante nuevo sin calificaciones. */
    public static GradePoint initial() {
        return new GradePoint(0.0);
    }

    /** Un estudiante está en riesgo si su GPA < 3.0. */
    public boolean isAtRisk() {
        return value < 3.0;
    }

    /** Un estudiante tiene rendimiento excelente si su GPA >= 3.8. */
    public boolean isExcellent() {
        return value >= 3.8;
    }

    /** Determina si este GPA cumple el mínimo para una beca (>= 3.5). */
    public boolean meetsScholarshipRequirement() {
        return value >= 3.5;
    }

    @Override
    public String toString() {
        return String.format("%.2f", value);
    }
}
