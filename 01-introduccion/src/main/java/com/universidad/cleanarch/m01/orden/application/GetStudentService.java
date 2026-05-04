package com.universidad.cleanarch.m01.orden.application;

import com.universidad.cleanarch.m01.orden.domain.Student;

/**
 * SERVICIO DE APLICACIÓN — Implementación del caso de uso.
 *
 * <p>Esta clase implementa {@link GetStudentUseCase} (el contrato de entrada)
 * y usa {@link StudentRepository} (el contrato de salida).
 *
 * <p>COMPARA con {@link com.universidad.cleanarch.m01.caos.StudentGodService}:
 * <ul>
 *   <li>Sin imports de Spring: no hay {@code @Service}, no hay {@code @Autowired}</li>
 *   <li>Sin imports de JPA: no sabe que existe una base de datos</li>
 *   <li>Sin SQL: no sabe cómo se persiste la información</li>
 *   <li>Testeable con un simple mock de {@link StudentRepository}</li>
 * </ul>
 *
 * <p>RESPONSABILIDAD ÚNICA: Este servicio solo orquesta la búsqueda de un
 * estudiante y aplica la lógica de si se encontró o no.
 * Nada más. Una sola razón para cambiar.
 *
 * <p>NOTA EDUCATIVA: La inyección de dependencias (quién crea este objeto y
 * le pasa el {@code StudentRepository}) la maneja la capa de infraestructura
 * (ver módulo 08 y el proyecto integrado del módulo 10). Esta clase no sabe
 * ni le importa cómo fue creada.
 */
public class GetStudentService implements GetStudentUseCase {

    // Depende de la ABSTRACCIÓN (interfaz), no de la implementación concreta.
    // Esto es el principio D de SOLID: Dependency Inversion.
    private final StudentRepository studentRepository;

    public GetStudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Busca un estudiante por ID.
     *
     * <p>Si el estudiante no existe, lanza una excepción de negocio.
     * La capa de adaptadores decidirá cómo presentar ese error (HTTP 404,
     * mensaje de consola, etc.). Este servicio no toma esa decisión.
     */
    @Override
    public Student execute(Long studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));
    }
}
