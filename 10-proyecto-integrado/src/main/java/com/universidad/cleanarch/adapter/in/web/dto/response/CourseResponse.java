package com.universidad.cleanarch.adapter.in.web.dto.response;

import com.universidad.cleanarch.domain.model.Course;

/** DTO de salida para representar un curso en la respuesta HTTP. */
public record CourseResponse(Long id, String name, String description, int maxCapacity) {

    public static CourseResponse from(Course course) {
        return new CourseResponse(course.id(), course.name(), course.description(), course.maxCapacity());
    }
}
