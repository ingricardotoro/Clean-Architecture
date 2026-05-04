package com.universidad.cleanarch.application.port.input;

import com.universidad.cleanarch.domain.model.Course;
import java.util.List;

/** Puerto de entrada: obtener todos los cursos. */
public interface GetAllCoursesUseCase {
    List<Course> execute();
}
