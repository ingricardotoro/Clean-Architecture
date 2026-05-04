package com.universidad.cleanarch.m02.isp.violation;

import java.util.List;

/**
 * VIOLACIÓN de ISP — Interfaz "gorda" con múltiples responsabilidades.
 *
 * <p>PROBLEMA: Cualquier clase que implemente esta interfaz está OBLIGADA
 * a implementar métodos que quizás no tienen sentido para ella.
 * Un repositorio JPA no puede enviar emails ni generar PDFs.
 *
 * @see com.universidad.cleanarch.m02.isp.correcto Versión con ISP aplicado
 */
public interface UniversityService {

    // Operaciones de persistencia
    Student findById(Long id);
    List<Student> findAll();
    Student save(Student student);
    void delete(Long id);

    // Operaciones de notificación (¡nada que ver con persistencia!)
    void sendWelcomeEmail(Student student);
    void sendAlertEmail(Student student, String message);

    // Operaciones de reportes (¡tampoco tiene que ver con persistencia!)
    String generateTextReport(Student student);
    byte[] generatePdfReport(List<Student> students);
}
