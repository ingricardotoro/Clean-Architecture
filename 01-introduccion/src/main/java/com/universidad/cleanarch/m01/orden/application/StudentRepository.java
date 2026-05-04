package com.universidad.cleanarch.m01.orden.application;

import com.universidad.cleanarch.m01.orden.domain.Student;
import java.util.Optional;

/**
 * PUERTO DE SALIDA (Output Port) — Contrato de persistencia.
 *
 * <p>Esta interfaz define LO QUE NECESITA la aplicación del mundo exterior:
 * "necesito poder buscar estudiantes". Es parte de la capa de Aplicación.
 *
 * <p>Observa que:
 * <ul>
 *   <li>Está en la capa de APLICACIÓN, no en infraestructura</li>
 *   <li>No extiende {@code JpaRepository} ni ninguna interfaz de framework</li>
 *   <li>Solo trabaja con objetos del Dominio ({@link Student})</li>
 *   <li>La implementación real (con JPA) vive en la capa de Adaptadores</li>
 * </ul>
 *
 * <p>CONCEPTO: Un puerto de salida es el "contrato" que la infraestructura
 * debe cumplir para ser utilizada por la aplicación. La aplicación NO
 * implementa este contrato, sino que lo define y lo usa.
 *
 * <p>PRINCIPIO: Dependency Inversion — la aplicación no depende de la
 * implementación concreta, sino de la abstracción que ella misma define.
 */
public interface StudentRepository {

    /**
     * Busca un estudiante por su ID. Retorna {@code Optional.empty()} si no existe.
     */
    Optional<Student> findById(Long id);

    /**
     * Persiste un estudiante (crear o actualizar).
     */
    Student save(Student student);
}
