package com.universidad.cleanarch.m04.domain.valueobject;

/**
 * VALUE OBJECT — Representa una dirección de email válida.
 *
 * <p>Usando Java 21 {@code record}, obtenemos automáticamente:
 * <ul>
 *   <li>Constructor con los campos declarados</li>
 *   <li>{@code equals()} y {@code hashCode()} basados en el valor</li>
 *   <li>{@code toString()} descriptivo</li>
 *   <li>Accessor {@code value()} (en lugar de getters)</li>
 * </ul>
 *
 * <p>INMUTABILIDAD: Los records son inmutables por diseño.
 * Un {@code Email} nunca cambia su valor después de ser creado.
 *
 * <p>AUTOVALIDACIÓN: El constructor compacto garantiza que jamás
 * existe una instancia de {@code Email} con un valor inválido.
 */
public record Email(String value) {

    private static final String EMAIL_REGEX = "^[\\w.+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";

    /** Validación en el constructor compacto — se ejecuta antes de asignar el campo. */
    public Email {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El email no puede ser nulo o vacío");
        }
        if (!value.matches(EMAIL_REGEX)) {
            throw new IllegalArgumentException("El email no tiene un formato válido: " + value);
        }
    }

    @Override
    public String toString() {
        return value;
    }
}
