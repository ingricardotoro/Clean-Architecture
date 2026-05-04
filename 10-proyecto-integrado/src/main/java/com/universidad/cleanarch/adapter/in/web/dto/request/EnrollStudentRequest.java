package com.universidad.cleanarch.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/** DTO de entrada para inscribir un estudiante en un curso vía HTTP. */
public record EnrollStudentRequest(
        @NotNull(message = "El ID del estudiante es obligatorio")
        @Positive(message = "El ID del estudiante debe ser positivo")
        Long studentId,

        @NotNull(message = "El ID del curso es obligatorio")
        @Positive(message = "El ID del curso debe ser positivo")
        Long courseId
) {}
