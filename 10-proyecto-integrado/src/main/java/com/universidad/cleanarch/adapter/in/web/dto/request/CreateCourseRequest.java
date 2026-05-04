package com.universidad.cleanarch.adapter.in.web.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/** DTO de entrada para crear un curso vía HTTP. */
public record CreateCourseRequest(
        @NotBlank(message = "El nombre del curso es obligatorio")
        String name,

        String description,

        @Min(value = 1, message = "La capacidad máxima debe ser mayor a cero")
        int maxCapacity
) {}
