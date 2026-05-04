package com.universidad.cleanarch.m03.violation;

// ❌ VIOLACIÓN DE LA REGLA DE DEPENDENCIA
// Este caso de uso (capa de Aplicación) importa directamente desde
// la capa de Infraestructura. Esto viola la Regla de Dependencia.

/**
 * VIOLACIÓN — Un caso de uso que conoce los detalles de persistencia.
 *
 * <p>PROBLEMA: Esta clase de la capa de Aplicación importa directamente
 * la implementación JPA (capa de Adaptadores/Infraestructura).
 *
 * <p>CONSECUENCIAS:
 * <ul>
 *   <li>No se puede testear sin JPA y base de datos</li>
 *   <li>Si cambias el mecanismo de persistencia, cambias este use case</li>
 *   <li>La Regla de Dependencia está rota</li>
 * </ul>
 *
 * <p>La violación está en los imports. Abre {@link com.universidad.cleanarch.m03.correcto}
 * para ver la versión correcta.
 */
public class CourseUseCase {

    // ❌ Importa directamente la implementación concreta de JPA
    // En el código real sería: import com.universidad.cleanarch.adapter.out.persistence.CourseJpaAdapter;
    // Aquí lo simulamos con una clase interna al módulo de violación
    private final FakeCourseJpaAdapter jpaAdapter; // ← Debería ser una interfaz

    public CourseUseCase(FakeCourseJpaAdapter jpaAdapter) {
        this.jpaAdapter = jpaAdapter;
    }

    /**
     * PROBLEMA: Este método depende de la clase concreta del adaptador.
     * Si el adaptador cambia, este método puede romperse.
     */
    public String getCourseInfo(Long courseId) {
        // Usamos directamente el adaptador JPA en lugar de una interfaz
        return jpaAdapter.findRawById(courseId);
    }
}
