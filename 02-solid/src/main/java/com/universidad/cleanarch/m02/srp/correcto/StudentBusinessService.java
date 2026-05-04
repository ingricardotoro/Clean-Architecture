package com.universidad.cleanarch.m02.srp.correcto;

/**
 * APLICACIÓN de SRP — Responsabilidad 1: Solo reglas de negocio.
 *
 * <p>Esta clase tiene UNA sola razón para cambiar: cuando el equipo de negocio
 * cambia las reglas de elegibilidad o clasificación de estudiantes.
 *
 * <p>Ventajas inmediatas:
 * <ul>
 *   <li>Es testeable sin base de datos ni framework</li>
 *   <li>Un cambio de negocio no arriesga romper la persistencia ni los reportes</li>
 *   <li>Es fácil de reusar en cualquier contexto (API, CLI, batch)</li>
 * </ul>
 */
public class StudentBusinessService {

    /**
     * Determina si un estudiante es elegible para beca.
     *
     * <p>REGLA DE NEGOCIO: El estudiante debe tener GPA >= 3.5
     * y asistencia >= 90% para ser elegible.
     */
    public boolean isEligibleForScholarship(double gpa, double attendanceRate) {
        return gpa >= 3.5 && attendanceRate >= 0.90;
    }

    /**
     * Clasifica el rendimiento académico del estudiante.
     *
     * <p>REGLA DE NEGOCIO: La clasificación es responsabilidad del negocio,
     * no de la capa de presentación ni de la base de datos.
     */
    public AcademicStatus classifyPerformance(double gpa) {
        if (gpa >= 3.8) return AcademicStatus.EXCELLENT;
        if (gpa >= 3.0) return AcademicStatus.GOOD;
        if (gpa >= 2.0) return AcademicStatus.AVERAGE;
        return AcademicStatus.AT_RISK;
    }

    public enum AcademicStatus {
        EXCELLENT, GOOD, AVERAGE, AT_RISK
    }
}
