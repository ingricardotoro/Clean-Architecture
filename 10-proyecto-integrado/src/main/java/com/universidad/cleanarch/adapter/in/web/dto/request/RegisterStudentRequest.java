package com.universidad.cleanarch.adapter.in.web.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO de entrada para registrar un estudiante vía HTTP.
 *
 * <p>Las anotaciones de Bean Validation ({@code @NotBlank}, {@code @Email})
 * son de Spring y viven aquí en la capa de Adaptadores.
 * La entidad de dominio NO tiene estas anotaciones.
 */
public record RegisterStudentRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String name,

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email debe tener un formato válido")
        String email
) {}
