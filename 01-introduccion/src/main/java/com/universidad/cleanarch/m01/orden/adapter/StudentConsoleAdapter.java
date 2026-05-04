package com.universidad.cleanarch.m01.orden.adapter;

import com.universidad.cleanarch.m01.orden.application.GetStudentUseCase;
import com.universidad.cleanarch.m01.orden.application.StudentNotFoundException;
import com.universidad.cleanarch.m01.orden.domain.Student;

/**
 * ADAPTADOR DE INTERFAZ (Interface Adapter) — Adapta la capa de aplicación
 * al mundo de la consola.
 *
 * <p>Esta clase representa la capa 3 del diagrama. Su única responsabilidad
 * es "traducir" entre el mundo exterior (en este caso, la consola) y
 * el caso de uso {@link GetStudentUseCase}.
 *
 * <p>COMPARA con el módulo 10: allí, en lugar de un adaptador de consola,
 * tendremos un {@code StudentController} que adapta la capa de aplicación
 * al mundo HTTP (REST API). La lógica de negocio no cambia. Solo cambia el adaptador.
 *
 * <p>ESTA ES LA POTENCIA DE CLEAN ARCHITECTURE:
 * Si mañana necesitas una app móvil, un CLI, o una API GraphQL,
 * solo agregas un nuevo adaptador. El dominio y los casos de uso
 * permanecen intactos.
 */
public class StudentConsoleAdapter {

    // IMPORTANTE: Depende del caso de uso (interfaz), no del servicio concreto.
    // No sabe que existe GetStudentService. Solo sabe del contrato.
    private final GetStudentUseCase getStudentUseCase;

    public StudentConsoleAdapter(GetStudentUseCase getStudentUseCase) {
        this.getStudentUseCase = getStudentUseCase;
    }

    /**
     * Muestra la información de un estudiante en la consola.
     *
     * <p>El adaptador se encarga de:
     * <ol>
     *   <li>Parsear la entrada del usuario (String → Long)</li>
     *   <li>Llamar al caso de uso</li>
     *   <li>Formatear la salida para la consola</li>
     *   <li>Manejar los errores de forma apropiada para este canal</li>
     * </ol>
     *
     * <p>En un controller HTTP, los pasos serían los mismos pero el formato
     * sería JSON y los errores serían códigos HTTP (404, 400, etc.).
     */
    public void showStudent(String studentIdInput) {
        try {
            Long studentId = Long.parseLong(studentIdInput);
            Student student = getStudentUseCase.execute(studentId);
            printStudent(student);
        } catch (NumberFormatException e) {
            System.out.println("ERROR: El ID debe ser un número entero.");
        } catch (StudentNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // Responsabilidad de presentación: SOLO este adaptador sabe cómo
    // mostrar un Student en la consola.
    private void printStudent(Student student) {
        System.out.println("=== ESTUDIANTE ===");
        System.out.printf("ID:     %d%n", student.id());
        System.out.printf("Nombre: %s%n", student.name());
        System.out.printf("Email:  %s%n", student.email());
        System.out.printf("GPA:    %.2f%n", student.gpa());
        System.out.printf("Estado: %s%n", student.isAtRisk() ? "EN RIESGO" : "ACTIVO");
    }
}
