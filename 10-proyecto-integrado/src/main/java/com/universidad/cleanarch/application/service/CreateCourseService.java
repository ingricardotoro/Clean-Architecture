package com.universidad.cleanarch.application.service;

import com.universidad.cleanarch.application.command.CreateCourseCommand;
import com.universidad.cleanarch.application.port.input.CreateCourseUseCase;
import com.universidad.cleanarch.application.port.output.CourseRepository;
import com.universidad.cleanarch.domain.model.Course;

/** Caso de uso: crear un nuevo curso. */
public class CreateCourseService implements CreateCourseUseCase {

    private final CourseRepository courseRepository;

    public CreateCourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Course execute(CreateCourseCommand command) {
        Course newCourse = new Course(null, command.name(), command.description(), command.maxCapacity());
        return courseRepository.save(newCourse);
    }
}
