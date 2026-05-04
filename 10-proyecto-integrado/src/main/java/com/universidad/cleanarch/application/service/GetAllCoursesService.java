package com.universidad.cleanarch.application.service;

import com.universidad.cleanarch.application.port.input.GetAllCoursesUseCase;
import com.universidad.cleanarch.application.port.output.CourseRepository;
import com.universidad.cleanarch.domain.model.Course;
import java.util.List;

/** Caso de uso: listar todos los cursos. */
public class GetAllCoursesService implements GetAllCoursesUseCase {

    private final CourseRepository courseRepository;

    public GetAllCoursesService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Course> execute() {
        return courseRepository.findAll();
    }
}
