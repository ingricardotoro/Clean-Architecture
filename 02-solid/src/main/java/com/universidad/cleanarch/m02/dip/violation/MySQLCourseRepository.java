package com.universidad.cleanarch.m02.dip.violation;

/**
 * Simulación de un repositorio MySQL concreto para cursos.
 */
public class MySQLCourseRepository {

    public String findNameById(Long id) {
        System.out.println("Conectando a MySQL para buscar curso ID: " + id);
        if (id == 10L) return "Arquitectura de Software";
        if (id == 11L) return "Patrones de Diseño";
        return null;
    }
}
