package com.universidad.cleanarch.adapter.in.web;

import com.universidad.cleanarch.adapter.in.web.dto.request.CreateCourseRequest;
import com.universidad.cleanarch.adapter.in.web.dto.response.CourseResponse;
import com.universidad.cleanarch.application.command.CreateCourseCommand;
import com.universidad.cleanarch.application.port.input.CreateCourseUseCase;
import com.universidad.cleanarch.application.port.input.GetAllCoursesUseCase;
import com.universidad.cleanarch.domain.model.Course;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CAPA 3 — ADAPTADOR PRIMARIO
 * Controller REST para operaciones sobre cursos.
 */
@RestController
@RequestMapping("/api/courses")
@Tag(name = "Cursos", description = "Operaciones sobre cursos universitarios")
public class CourseController {

    private final CreateCourseUseCase createCourseUseCase;
    private final GetAllCoursesUseCase getAllCoursesUseCase;

    public CourseController(
            CreateCourseUseCase createCourseUseCase,
            GetAllCoursesUseCase getAllCoursesUseCase) {
        this.createCourseUseCase = createCourseUseCase;
        this.getAllCoursesUseCase = getAllCoursesUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear un nuevo curso")
    public CourseResponse create(@RequestBody @Valid CreateCourseRequest request) {
        CreateCourseCommand command = new CreateCourseCommand(
                request.name(), request.description(), request.maxCapacity()
        );
        Course course = createCourseUseCase.execute(command);
        return CourseResponse.from(course);
    }

    @GetMapping
    @Operation(summary = "Listar todos los cursos")
    public List<CourseResponse> getAll() {
        return getAllCoursesUseCase.execute().stream()
                .map(CourseResponse::from)
                .toList();
    }
}
