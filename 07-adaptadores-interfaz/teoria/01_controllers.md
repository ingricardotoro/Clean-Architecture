# El Controller como Adaptador Primario

## El rol del Controller en Clean Architecture

Un Controller NO es parte de la lógica de negocio. Es un **adaptador** que traduce entre el mundo HTTP y el mundo de los casos de uso.

Las responsabilidades del Controller son EXACTAMENTE:
1. Recibir la solicitud HTTP
2. Validar el formato de la entrada (no las reglas de negocio)
3. Convertir el DTO de request en un Command de la aplicación
4. Llamar al caso de uso correspondiente
5. Convertir el resultado en un DTO de response
6. Retornar la respuesta HTTP

**Nada más.**

---

## Un Controller bien diseñado

```java
@RestController
@RequestMapping("/api/students")
public class StudentController {

    // DEPENDE del puerto (interfaz), no del servicio concreto
    private final RegisterStudentUseCase registerStudentUseCase;
    private final GetStudentUseCase getStudentUseCase;

    // Inyección por constructor (sin @Autowired — Spring lo hace automáticamente)
    public StudentController(
            RegisterStudentUseCase registerStudentUseCase,
            GetStudentUseCase getStudentUseCase) {
        this.registerStudentUseCase = registerStudentUseCase;
        this.getStudentUseCase = getStudentUseCase;
    }

    @PostMapping
    public ResponseEntity<StudentResponse> register(
            @RequestBody @Valid RegisterStudentRequest request) {

        // PASO 1: Request DTO → Command (traducción al lenguaje de la aplicación)
        RegisterStudentCommand command = new RegisterStudentCommand(
            request.name(), request.email()
        );

        // PASO 2: Ejecutar el caso de uso (única línea de "lógica" aquí)
        Student student = registerStudentUseCase.execute(command);

        // PASO 3: Domain Entity → Response DTO
        StudentResponse response = StudentResponse.from(student);

        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getById(@PathVariable Long id) {
        Student student = getStudentUseCase.execute(id);
        return ResponseEntity.ok(StudentResponse.from(student));
    }
}
```

---

## Señales de que un Controller hace demasiado

- Más de 3-4 líneas de lógica por método
- `if/else` basados en reglas de negocio
- Acceso directo a repositorios (sin pasar por casos de uso)
- Imports de clases de dominio que no son DTOs

---

## Los DTOs del Controller

Los DTOs (Data Transfer Objects) son objetos simples que pertenecen a la capa de Adaptadores:

```java
// REQUEST DTO: lo que llega del HTTP (puede tener @Valid, @JsonProperty)
public record RegisterStudentRequest(
    @NotBlank String name,
    @Email String email
) {}

// RESPONSE DTO: lo que sale al HTTP
public record StudentResponse(Long id, String name, String email) {
    // Factory method para convertir desde el dominio
    public static StudentResponse from(Student student) {
        return new StudentResponse(student.id(), student.name(), student.email());
    }
}
```

**IMPORTANTE**: Los campos de los DTOs pueden tener nombres diferentes a los de las entidades de dominio. Por ejemplo, la API puede exponer `full_name` mientras el dominio usa `name`. El Controller hace esa traducción.
