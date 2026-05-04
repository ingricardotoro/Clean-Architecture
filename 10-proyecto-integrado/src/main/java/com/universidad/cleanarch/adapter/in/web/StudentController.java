package com.universidad.cleanarch.adapter.in.web;

import com.universidad.cleanarch.adapter.in.web.dto.request.RegisterStudentRequest;
import com.universidad.cleanarch.adapter.in.web.dto.response.StudentResponse;
import com.universidad.cleanarch.application.command.RegisterStudentCommand;
import com.universidad.cleanarch.application.port.input.GetAllStudentsUseCase;
import com.universidad.cleanarch.application.port.input.GetStudentUseCase;
import com.universidad.cleanarch.application.port.input.RegisterStudentUseCase;
import com.universidad.cleanarch.domain.model.Student;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CAPA 3 — ADAPTADOR PRIMARIO (REST Controller)
 *
 * <p>Este controller es un adaptador. Su única responsabilidad es:
 * <ol>
 *   <li>Recibir requests HTTP</li>
 *   <li>Convertir DTOs en Commands</li>
 *   <li>Llamar al caso de uso correspondiente</li>
 *   <li>Convertir el resultado en un DTO de respuesta</li>
 * </ol>
 *
 * <p>No contiene lógica de negocio. Si un método tiene más de 5 líneas
 * de lógica, algo está mal.
 */
@RestController
@RequestMapping("/api/students")
@Tag(name = "Estudiantes", description = "Operaciones sobre estudiantes universitarios")
public class StudentController {

    private final RegisterStudentUseCase registerStudentUseCase;
    private final GetStudentUseCase getStudentUseCase;
    private final GetAllStudentsUseCase getAllStudentsUseCase;

    public StudentController(
            RegisterStudentUseCase registerStudentUseCase,
            GetStudentUseCase getStudentUseCase,
            GetAllStudentsUseCase getAllStudentsUseCase) {
        this.registerStudentUseCase = registerStudentUseCase;
        this.getStudentUseCase = getStudentUseCase;
        this.getAllStudentsUseCase = getAllStudentsUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un nuevo estudiante")
    public StudentResponse register(@RequestBody @Valid RegisterStudentRequest request) {
        RegisterStudentCommand command = new RegisterStudentCommand(request.name(), request.email());
        Student student = registerStudentUseCase.execute(command);
        return StudentResponse.from(student);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un estudiante por ID")
    public StudentResponse getById(@PathVariable Long id) {
        Student student = getStudentUseCase.execute(id);
        return StudentResponse.from(student);
    }

    @GetMapping
    @Operation(summary = "Listar todos los estudiantes")
    public List<StudentResponse> getAll() {
        return getAllStudentsUseCase.execute().stream()
                .map(StudentResponse::from)
                .toList();
    }
}
