package com.universidad.cleanarch.application.port.input;

import com.universidad.cleanarch.application.command.CreateCourseCommand;
import com.universidad.cleanarch.domain.model.Course;

/** Puerto de entrada: crear un nuevo curso. */
public interface CreateCourseUseCase {
    Course execute(CreateCourseCommand command);
}
