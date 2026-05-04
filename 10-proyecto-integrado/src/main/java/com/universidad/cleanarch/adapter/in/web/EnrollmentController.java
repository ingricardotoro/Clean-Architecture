package com.universidad.cleanarch.adapter.in.web;

import com.universidad.cleanarch.adapter.in.web.dto.request.EnrollStudentRequest;
import com.universidad.cleanarch.adapter.in.web.dto.response.EnrollmentResponse;
import com.universidad.cleanarch.application.command.EnrollStudentCommand;
import com.universidad.cleanarch.application.port.input.EnrollStudentUseCase;
import com.universidad.cleanarch.application.port.input.GetStudentEnrollmentsUseCase;
import com.universidad.cleanarch.domain.model.Enrollment;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CAPA 3 — ADAPTADOR PRIMARIO
 * Controller REST para operaciones de inscripción.
 */
@RestController
@RequestMapping("/api/enrollments")
@Tag(name = "Inscripciones", description = "Operaciones de inscripción de estudiantes en cursos")
public class EnrollmentController {

    private final EnrollStudentUseCase enrollStudentUseCase;
    private final GetStudentEnrollmentsUseCase getStudentEnrollmentsUseCase;

    public EnrollmentController(
            EnrollStudentUseCase enrollStudentUseCase,
            GetStudentEnrollmentsUseCase getStudentEnrollmentsUseCase) {
        this.enrollStudentUseCase = enrollStudentUseCase;
        this.getStudentEnrollmentsUseCase = getStudentEnrollmentsUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Inscribir un estudiante en un curso")
    public EnrollmentResponse enroll(@RequestBody @Valid EnrollStudentRequest request) {
        EnrollStudentCommand command = new EnrollStudentCommand(request.studentId(), request.courseId());
        Enrollment enrollment = enrollStudentUseCase.execute(command);
        return EnrollmentResponse.from(enrollment);
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Obtener todas las inscripciones de un estudiante")
    public List<EnrollmentResponse> getByStudent(@PathVariable Long studentId) {
        return getStudentEnrollmentsUseCase.execute(studentId).stream()
                .map(EnrollmentResponse::from)
                .toList();
    }
}
