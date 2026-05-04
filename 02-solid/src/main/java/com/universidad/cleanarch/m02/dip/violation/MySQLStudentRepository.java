package com.universidad.cleanarch.m02.dip.violation;

/**
 * Simulación de un repositorio MySQL concreto.
 * En la violación de DIP, el servicio de alto nivel depende directamente de esta clase.
 */
public class MySQLStudentRepository {

    /** Simula una consulta a MySQL. */
    public String findNameById(Long id) {
        // En el mundo real: JDBC + SQL
        System.out.println("Conectando a MySQL para buscar estudiante ID: " + id);
        if (id == 1L) return "Ana García";
        if (id == 2L) return "Carlos López";
        return null;
    }
}
