package com.universidad.cleanarch.m01.caos;

import java.sql.*;
import java.util.logging.Logger;

/**
 * EJEMPLO DE CÓDIGO SIN ARQUITECTURA — "GOD CLASS"
 *
 * <p>Este es el "antes". Esta clase existe para demostrar los problemas
 * de un sistema sin arquitectura definida. Analiza cuántas responsabilidades
 * tiene y cuántas razones para cambiar puedes identificar.
 *
 * <p>PROBLEMAS que puedes identificar en esta clase:
 * <ol>
 *   <li>Conecta directamente a la base de datos (responsabilidad de infraestructura)</li>
 *   <li>Contiene lógica de negocio mezclada con SQL (responsabilidad de dominio)</li>
 *   <li>Formatea la salida para la consola (responsabilidad de presentación)</li>
 *   <li>Maneja el logging (responsabilidad de infraestructura)</li>
 *   <li>Valida datos de entrada (responsabilidad de dominio)</li>
 * </ol>
 *
 * <p>PREGUNTAS para reflexionar:
 * <ul>
 *   <li>¿Qué pasa si cambias de MySQL a PostgreSQL?</li>
 *   <li>¿Qué pasa si ahora la salida debe ser JSON en lugar de texto?</li>
 *   <li>¿Puedes testear la lógica de negocio sin una base de datos real?</li>
 *   <li>¿Cuántas clases distintas necesitas modificar para un cambio simple?</li>
 * </ul>
 *
 * @see com.universidad.cleanarch.m01.orden Versión refactorizada con arquitectura limpia
 */
public class StudentGodService {

    // PROBLEMA: Detalles de infraestructura hardcodeados en el servicio
    private static final String DB_URL = "jdbc:mysql://localhost:3306/university";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "password123";

    private static final Logger logger = Logger.getLogger(StudentGodService.class.getName());

    /**
     * PROBLEMA: Un método hace demasiadas cosas a la vez.
     * Busca en la base de datos, aplica reglas de negocio, y formatea la salida.
     * Si cualquiera de esas responsabilidades cambia, este método cambia.
     */
    public String getStudentInfo(Long studentId) {
        // PROBLEMA: Conexión a base de datos directa en el servicio de negocio
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

            String sql = "SELECT id, name, email, gpa FROM students WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setLong(1, studentId);
            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) {
                // PROBLEMA: Lógica de negocio mezclada con manejo de infraestructura
                logger.warning("Student not found: " + studentId);
                return "ERROR: Estudiante no encontrado";
            }

            String name  = rs.getString("name");
            String email = rs.getString("email");
            double gpa   = rs.getDouble("gpa");

            // PROBLEMA: Regla de negocio (GPA mínimo) mezclada con SQL y presentación
            String status = gpa >= 3.0 ? "ACTIVO" : "EN RIESGO";

            // PROBLEMA: Formato de presentación (consola) hardcodeado aquí
            // Si mañana necesitas JSON, modificas ESTA clase
            return String.format(
                "=== ESTUDIANTE ===\n" +
                "ID:     %d\n" +
                "Nombre: %s\n" +
                "Email:  %s\n" +
                "GPA:    %.2f\n" +
                "Estado: %s\n",
                studentId, name, email, gpa, status
            );

        } catch (SQLException e) {
            // PROBLEMA: Manejo de excepciones de infraestructura en lógica de negocio
            logger.severe("Database error: " + e.getMessage());
            return "ERROR: Fallo de base de datos";
        }
    }

    /**
     * PROBLEMA: Registrar un estudiante mezcla validación, persistencia y notificación.
     * Toda razón para cambiar cualquiera de esas cosas impacta este método.
     */
    public boolean registerStudent(String name, String email, String password) {
        // PROBLEMA: Validación de datos mezclada con persistencia
        if (name == null || name.isBlank()) {
            System.out.println("ERROR: El nombre es requerido");
            return false;
        }
        if (!email.contains("@")) {
            System.out.println("ERROR: Email inválido");
            return false;
        }

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

            // PROBLEMA: Password sin hashear guardado en la base de datos
            String sql = "INSERT INTO students (name, email, password) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, password); // ← Bug de seguridad también

            int rows = stmt.executeUpdate();

            // PROBLEMA: Lógica de notificación mezclada con persistencia
            if (rows > 0) {
                // Imagina que aquí envías un email... también en este mismo método
                System.out.println("Email de bienvenida enviado a: " + email);
                return true;
            }

        } catch (SQLException e) {
            logger.severe("Error registering student: " + e.getMessage());
        }
        return false;
    }
}
