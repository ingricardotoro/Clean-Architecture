package com.universidad.cleanarch.m02.isp.correcto;

/**
 * APLICACIÓN de ISP — Puerto específico para notificaciones.
 *
 * <p>Solo contiene lo que es relevante para notificar estudiantes.
 * Una implementación de email o SMS puede cumplir este contrato sin cargar
 * con responsabilidades de persistencia.
 */
public interface StudentNotifier {
    void sendWelcomeEmail(Student student);
    void sendAlertEmail(Student student, String message);
}
