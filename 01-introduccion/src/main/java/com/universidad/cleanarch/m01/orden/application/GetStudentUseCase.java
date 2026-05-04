package com.universidad.cleanarch.m01.orden.application;

import com.universidad.cleanarch.m01.orden.domain.Student;

/**
 * PUERTO DE ENTRADA (Input Port) — Contrato del caso de uso.
 *
 * <p>Esta interfaz define QUÉ puede hacer el sistema: "obtener un estudiante por ID".
 * Es parte de la capa de Aplicación.
 *
 * <p>Observa que:
 * <ul>
 *   <li>Solo conoce objetos del Dominio ({@link Student})</li>
 *   <li>No sabe cómo se obtiene el estudiante (¿base de datos? ¿API? ¿memoria?)</li>
 *   <li>No sabe cómo se presentará el resultado (¿JSON? ¿consola? ¿HTML?)</li>
 * </ul>
 *
 * <p>CONCEPTO: Un puerto de entrada es el "contrato" que el mundo exterior
 * (un Controller HTTP, una CLI, un job batch) debe cumplir para interactuar
 * con la lógica de la aplicación.
 */
public interface GetStudentUseCase {

    /**
     * Obtiene un estudiante por su identificador único.
     *
     * @param studentId identificador del estudiante
     * @return el estudiante encontrado
     * @throws StudentNotFoundException si no existe un estudiante con ese ID
     */
    Student execute(Long studentId);
}
