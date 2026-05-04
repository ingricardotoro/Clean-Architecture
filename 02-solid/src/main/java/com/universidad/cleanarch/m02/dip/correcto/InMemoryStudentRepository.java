package com.universidad.cleanarch.m02.dip.correcto;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * IMPLEMENTACIÓN EN MEMORIA — Para tests y demostraciones.
 *
 * <p>Esta clase demuestra el poder de DIP: sin cambiar ni una línea de
 * {@link EnrollStudentService}, podemos usar esta implementación en lugar
 * de MySQL, MongoDB, o cualquier otro almacenamiento.
 *
 * <p>En el proyecto integrado (módulo 10), tendremos:
 * <ul>
 *   <li>Producción: {@code StudentJpaAdapter} (con H2/PostgreSQL)</li>
 *   <li>Tests: similar a este {@code InMemoryStudentRepository}</li>
 * </ul>
 */
public class InMemoryStudentRepository implements StudentRepository {

    private final Map<Long, String> students = new HashMap<>();

    public InMemoryStudentRepository() {
        students.put(1L, "Ana García");
        students.put(2L, "Carlos López");
        students.put(3L, "María Rodríguez");
    }

    @Override
    public Optional<String> findNameById(Long id) {
        return Optional.ofNullable(students.get(id));
    }

    /** Permite agregar estudiantes en los tests para controlar el estado. */
    public void addStudent(Long id, String name) {
        students.put(id, name);
    }
}
