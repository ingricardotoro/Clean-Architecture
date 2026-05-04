package com.universidad.cleanarch.m02.dip.correcto;

/**
 * APLICACIÓN de DIP — El módulo de alto nivel depende solo de abstracciones.
 *
 * <p>COMPARACIÓN con la violación:
 * <ul>
 *   <li>Violación: crea {@code new MySQLStudentRepository()} internamente</li>
 *   <li>Correcto: recibe un {@link StudentRepository} inyectado desde afuera</li>
 * </ul>
 *
 * <p>VENTAJAS:
 * <ol>
 *   <li>Testeable sin base de datos: usar {@link InMemoryStudentRepository}</li>
 *   <li>Cambiar de MySQL a PostgreSQL: cambiar la implementación inyectada, nada más</li>
 *   <li>La lógica de negocio no conoce ni se preocupa por los detalles de persistencia</li>
 * </ol>
 */
public class EnrollStudentService {

    // Depende de ABSTRACCIONES, no de implementaciones concretas.
    // Las implementaciones se inyectan desde la capa de infraestructura.
    private final StudentRepository studentRepository;
    private final CourseRepository  courseRepository;

    public EnrollStudentService(
            StudentRepository studentRepository,
            CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository  = courseRepository;
    }

    /**
     * Este método ahora es completamente testeable.
     * Puedes pasarle cualquier implementación de los repositorios,
     * incluyendo una {@link InMemoryStudentRepository} para tests.
     */
    public String enroll(Long studentId, Long courseId) {
        String studentName = studentRepository.findNameById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado: " + studentId));

        String courseName = courseRepository.findNameById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado: " + courseId));

        return String.format("Estudiante '%s' inscrito en '%s'", studentName, courseName);
    }
}
