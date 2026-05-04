package com.universidad.cleanarch.m02.dip.violation;

/**
 * VIOLACIÓN de DIP — El módulo de alto nivel depende de módulos de bajo nivel.
 *
 * <p>PROBLEMA: Este servicio de negocio (alto nivel) crea y depende directamente
 * de implementaciones concretas de infraestructura (bajo nivel).
 *
 * <p>CONSECUENCIAS:
 * <ol>
 *   <li>Para testear este servicio, NECESITAS una base de datos MySQL real</li>
 *   <li>Si cambias de MySQL a PostgreSQL, debes modificar ESTE servicio</li>
 *   <li>No puedes usar otro tipo de almacenamiento sin tocar la lógica de negocio</li>
 * </ol>
 *
 * @see com.universidad.cleanarch.m02.dip.correcto Versión con DIP aplicado
 */
public class EnrollStudentService {

    // PROBLEMA: Creamos una instancia concreta directamente.
    // Alto nivel depende de bajo nivel.
    private final MySQLStudentRepository studentRepository = new MySQLStudentRepository();
    private final MySQLCourseRepository  courseRepository  = new MySQLCourseRepository();

    /**
     * PROBLEMA: Este método no se puede testear sin MySQL.
     * No existe forma de "simular" los repositorios.
     */
    public String enroll(Long studentId, Long courseId) {
        String studentName = studentRepository.findNameById(studentId);
        String courseName  = courseRepository.findNameById(courseId);

        if (studentName == null) return "ERROR: Estudiante no encontrado";
        if (courseName == null)  return "ERROR: Curso no encontrado";

        return String.format("Estudiante '%s' inscrito en '%s'", studentName, courseName);
    }
}
