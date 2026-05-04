# Manejo de Errores: del Dominio al HTTP

## El problema

Las excepciones de dominio (`StudentNotFoundException`, `CourseFullException`) son excepciones de negocio. No saben nada de HTTP. Pero la API REST necesita retornar códigos HTTP apropiados (404, 409, 400, etc.).

¿Quién hace la traducción? El **adaptador**, no el dominio.

---

## La solución: GlobalExceptionHandler

Spring MVC tiene un mecanismo llamado `@ControllerAdvice` que intercepta excepciones no manejadas y las convierte en respuestas HTTP:

```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    // La excepción de dominio "no encontrado" → HTTP 404
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleStudentNotFound(StudentNotFoundException ex) {
        ErrorResponse error = new ErrorResponse("NOT_FOUND", ex.getMessage());
        return ResponseEntity.status(404).body(error);
    }

    // La excepción de dominio "curso lleno" → HTTP 409 Conflict
    @ExceptionHandler(CourseFullException.class)
    public ResponseEntity<ErrorResponse> handleCourseFull(CourseFullException ex) {
        ErrorResponse error = new ErrorResponse("COURSE_FULL", ex.getMessage());
        return ResponseEntity.status(409).body(error);
    }

    // Errores de validación de Spring → HTTP 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
            .map(e -> e.getField() + ": " + e.getDefaultMessage())
            .collect(Collectors.joining(", "));
        return ResponseEntity.status(400).body(new ErrorResponse("VALIDATION_ERROR", message));
    }

    // Fallback para errores no esperados → HTTP 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex) {
        return ResponseEntity.status(500).body(
            new ErrorResponse("INTERNAL_ERROR", "Ocurrió un error inesperado")
        );
    }
}
```

---

## El flujo de errores

```
[Dominio]                     [Adaptador]                  [HTTP]
    │
    │ throws StudentNotFoundException
    │
    ▼
[Application Service]
    │ no captura (burbujea)
    ▼
[Controller]
    │ no captura (burbujea)
    ▼
[GlobalExceptionHandler]
    │ captura y traduce
    ▼
                                                    HTTP 404 Not Found
                                                    {
                                                      "code": "NOT_FOUND",
                                                      "message": "No se encontró..."
                                                    }
```

---

## ¿Por qué no capturar en el Controller?

```java
// ❌ Capturar en cada Controller es repetitivo y propenso a olvidos
@GetMapping("/{id}")
public ResponseEntity<?> getById(@PathVariable Long id) {
    try {
        Student student = getStudentUseCase.execute(id);
        return ResponseEntity.ok(StudentResponse.from(student));
    } catch (StudentNotFoundException e) {
        return ResponseEntity.notFound().build();
        // Si olvidas este catch en otro controller → 500 inesperado
    }
}

// ✅ GlobalExceptionHandler maneja todos los errores en un solo lugar
@GetMapping("/{id}")
public StudentResponse getById(@PathVariable Long id) {
    Student student = getStudentUseCase.execute(id);
    return StudentResponse.from(student);
    // Si se lanza StudentNotFoundException → GlobalExceptionHandler retorna 404
}
```
