package com.universidad.cleanarch.m03.violation;

/**
 * Simulación de un adaptador JPA concreto.
 * En el ejemplo de violación, el use case depende de ESTA clase directamente.
 *
 * <p>El problema: si esta clase cambia de nombre, cambia de API,
 * o la reemplazas por un adaptador MongoDB, debes modificar {@link CourseUseCase}.
 */
public class FakeCourseJpaAdapter {

    public String findRawById(Long id) {
        // Simula una consulta JPA
        if (id == 1L) return "Arquitectura de Software (JPA raw result)";
        return null;
    }
}
