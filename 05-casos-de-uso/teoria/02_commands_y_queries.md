# Commands y Queries: los inputs de los casos de uso

## El patrón CQS (Command-Query Separation)

Bertrand Meyer propuso separar las operaciones en dos tipos:

- **Commands**: modifican el estado del sistema. No retornan valor (o retornan lo que se creó).
- **Queries**: consultan el estado. No modifican nada.

En Clean Architecture, esto se refleja en cómo nombramos y estructuramos los casos de uso.

---

## Commands

Un **Command** es el objeto de entrada para una operación que cambia el sistema.

```java
// Registrar un estudiante — CAMBIA el sistema
public record RegisterStudentCommand(
    String name,
    String email
) {
    public RegisterStudentCommand {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Nombre requerido");
        if (email == null || email.isBlank())
            throw new IllegalArgumentException("Email requerido");
    }
}

// Inscribir en un curso — CAMBIA el sistema
public record EnrollStudentCommand(
    Long studentId,
    Long courseId
) {
    public EnrollStudentCommand {
        if (studentId == null || studentId <= 0)
            throw new IllegalArgumentException("StudentId inválido");
        if (courseId == null || courseId <= 0)
            throw new IllegalArgumentException("CourseId inválido");
    }
}
```

**¿Por qué usar records para commands?**
- Inmutables: no se pueden modificar después de creados
- Autovalidados: el constructor verifica la entrada
- Expresivos: el nombre dice exactamente qué operación se pide

---

## Queries

Una **Query** solo lee datos. No cambia el sistema.

```java
// Consultar cursos de un estudiante — NO cambia nada
public interface GetStudentCoursesUseCase {
    List<Course> execute(Long studentId);   // ← Input simple, sin Command
}

// Consultar un estudiante por ID
public interface GetStudentUseCase {
    Student execute(Long studentId);
}
```

Para queries simples, el input puede ser un tipo primitivo. Para queries complejas (múltiples filtros), se puede usar un objeto Query:

```java
// Query con múltiples parámetros
public record FindStudentsByGpaQuery(
    double minGpa,
    double maxGpa,
    int page,
    int size
) {}
```

---

## ¿Por qué separar Commands de los datos del Controller?

```java
// ❌ Si el controller pasa el objeto de Spring directamente al use case
public Enrollment enroll(@RequestBody EnrollRequest request) {
    // EnrollRequest tiene anotaciones de Jackson, Bean Validation...
    // El use case conocería el framework HTTP
    enrollUseCase.execute(request); // request es una clase del adapter
}

// ✅ El controller convierte el DTO del adapter en un Command del use case
public Enrollment enroll(@RequestBody EnrollRequest request) {
    EnrollStudentCommand command = new EnrollStudentCommand(
        request.studentId(),
        request.courseId()
    );
    return enrollUseCase.execute(command); // command es puro, sin framework
}
```

El Command vive en la capa de Aplicación. El DTO vive en la capa de Adaptadores. Son dos cosas distintas.
