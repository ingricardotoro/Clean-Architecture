package com.universidad.cleanarch.m02.isp.correcto;

import java.util.List;

/**
 * APLICACIÓN de ISP — Puerto específico para reportes.
 *
 * <p>Solo contiene lo que es relevante para generar reportes de estudiantes.
 * Una biblioteca de PDF puede implementar esto sin saber nada de emails ni de JPA.
 */
public interface StudentReportPort {
    String generateTextReport(Student student);
    byte[] generatePdfReport(List<Student> students);
}
