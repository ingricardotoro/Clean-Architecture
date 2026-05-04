package com.universidad.cleanarch.m02.srp.violation;

/**
 * VIOLACIÓN de SRP — Esta clase tiene TRES razones para cambiar.
 *
 * <p>RAZÓN 1: El equipo de negocio cambia la regla de elegibilidad para becas.
 * <p>RAZÓN 2: El equipo de base de datos cambia el esquema o el motor.
 * <p>RAZÓN 3: El equipo de reportes cambia el formato de salida.
 *
 * <p>Cualquiera de los tres equipos tiene poder para modificar ESTA clase,
 * creando conflictos, riesgo de regresión y dificultad para testear.
 *
 * @see com.universidad.cleanarch.m02.srp.correcto Versión con SRP aplicado
 */
public class StudentReportService {

    // -----------------------------------------------------------------------
    // RESPONSABILIDAD 1: Reglas de negocio
    // Actor: equipo de negocio
    // -----------------------------------------------------------------------

    /**
     * Determina si un estudiante es elegible para beca.
     * Esta lógica cambia cuando el equipo de negocio cambia sus criterios.
     */
    public boolean isEligibleForScholarship(double gpa, double attendanceRate) {
        return gpa >= 3.5 && attendanceRate >= 0.90;
    }

    // -----------------------------------------------------------------------
    // RESPONSABILIDAD 2: Persistencia
    // Actor: equipo de base de datos / infraestructura
    // -----------------------------------------------------------------------

    /**
     * Guarda al estudiante en la base de datos.
     * Esta lógica cambia cuando el equipo de infra cambia el motor de BD.
     *
     * PROBLEMA ADICIONAL: No podemos testear isEligibleForScholarship()
     * sin tener una base de datos real disponible, porque están en la misma clase.
     */
    public void saveStudent(Long id, String name, String email, double gpa) {
        // Simulación de SQL directo
        String sql = String.format(
            "INSERT INTO students (id, name, email, gpa) VALUES (%d, '%s', '%s', %f)",
            id, name, email, gpa
        );
        System.out.println("Ejecutando: " + sql);
        // En el mundo real: executeQuery(sql) con JDBC
    }

    // -----------------------------------------------------------------------
    // RESPONSABILIDAD 3: Generación de reportes
    // Actor: equipo de reportes / UX
    // -----------------------------------------------------------------------

    /**
     * Genera un reporte en texto plano.
     * Esta lógica cambia cuando el equipo de reportes cambia el formato
     * (por ejemplo, de texto plano a HTML, CSV o PDF).
     */
    public String generateReport(Long id, String name, double gpa) {
        // Si mañana necesitan CSV, modifican ESTA clase, rompiendo potencialmente las otras 2
        return String.format(
            "=== REPORTE DE ESTUDIANTE ===\n" +
            "ID:    %d\n" +
            "Nombre: %s\n" +
            "GPA:   %.2f\n" +
            "Beca:  %s\n",
            id, name, gpa, isEligibleForScholarship(gpa, 1.0) ? "ELEGIBLE" : "NO ELEGIBLE"
        );
    }
}
