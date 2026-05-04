package com.universidad.cleanarch.m01.orden.domain;

/**
 * ENTIDAD DE DOMINIO — La clase más pura del sistema.
 *
 * <p>Observa que esta clase:
 * <ul>
 *   <li>No importa nada de Spring, JPA, ni ningún framework</li>
 *   <li>Es Java puro: solo depende del JDK</li>
 *   <li>Puede ser testeada sin levantar ninguna infraestructura</li>
 *   <li>Contiene reglas de negocio relacionadas con el estudiante</li>
 * </ul>
 *
 * <p>Usamos un {@code record} de Java 21 porque un estudiante es un objeto
 * de valor inmutable. Su identidad está definida por todos sus campos.
 *
 * <p>COMPARACIÓN con {@link com.universidad.cleanarch.m01.caos.StudentGodService}:
 * Esta clase tiene UNA sola razón para cambiar: si las reglas de negocio
 * del estudiante cambian. Nada más.
 */
public record Student(
        Long id,
        String name,
        String email,
        double gpa
) {

    /**
     * Constructor compacto de Java 21 para validaciones de negocio.
     * La validación vive en el dominio porque ES una regla de negocio.
     *
     * REGLA: Un estudiante siempre debe tener nombre y email válido.
     */
    public Student {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del estudiante es obligatorio");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("El email del estudiante debe ser válido");
        }
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("El GPA debe estar entre 0.0 y 4.0");
        }
    }

    /**
     * Regla de negocio: un estudiante está en riesgo si su GPA es menor a 3.0.
     * Esta lógica pertenece al dominio, no al controller ni a la base de datos.
     *
     * @return {@code true} si el estudiante está en riesgo académico
     */
    public boolean isAtRisk() {
        return gpa < 3.0;
    }

    /**
     * Regla de negocio: un estudiante tiene rendimiento excelente si su GPA
     * es mayor o igual a 3.8.
     */
    public boolean hasExcellentPerformance() {
        return gpa >= 3.8;
    }
}
