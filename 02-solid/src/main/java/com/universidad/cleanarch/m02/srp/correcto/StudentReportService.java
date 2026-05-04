package com.universidad.cleanarch.m02.srp.correcto;

/**
 * APLICACIÓN de SRP — Responsabilidad 2: Solo generación de reportes.
 *
 * <p>Esta clase tiene UNA sola razón para cambiar: cuando el equipo de reportes
 * cambia el formato de presentación de la información de estudiantes.
 *
 * <p>Observa que recibe los datos como parámetros (no los busca).
 * Eso es SRP también: no mezcla "obtener datos" con "presentar datos".
 */
public class StudentReportService {

    /**
     * Genera un reporte en texto plano.
     *
     * <p>Si mañana necesitan HTML o CSV, modifican SOLO esta clase.
     * La lógica de negocio ({@link StudentBusinessService}) no se toca.
     */
    public String generateTextReport(Long id, String name, double gpa, boolean eligible) {
        return String.format(
            "=== REPORTE DE ESTUDIANTE ===%n" +
            "ID:     %d%n" +
            "Nombre: %s%n" +
            "GPA:    %.2f%n" +
            "Beca:   %s%n",
            id, name, gpa, eligible ? "ELEGIBLE" : "NO ELEGIBLE"
        );
    }

    /**
     * Genera un reporte en formato CSV.
     * Esto se puede agregar SIN tocar {@link StudentBusinessService}.
     */
    public String generateCsvReport(Long id, String name, double gpa, boolean eligible) {
        return String.format("id,name,gpa,scholarship%n%d,%s,%.2f,%b%n",
                id, name, gpa, eligible);
    }
}
