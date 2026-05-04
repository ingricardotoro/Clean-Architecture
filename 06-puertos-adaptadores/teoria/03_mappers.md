# Mappers: Traductores entre Capas

## ¿Para qué sirven los Mappers?

Los Mappers convierten objetos de una capa en objetos de otra sin contaminar ninguna de las dos. Son la "traducción" que ocurre al cruzar los límites entre capas.

---

## Los tres tipos de Mappers

### 1. Domain ↔ JPA Entity (Adapter Out)

```java
// Convierte entre la entidad de dominio y la entidad JPA
public class StudentMapper {

    // Domain → JPA: para persistir
    public StudentJpaEntity toJpa(Student student) {
        StudentJpaEntity entity = new StudentJpaEntity();
        entity.setId(student.id());
        entity.setName(student.name());
        entity.setEmail(student.email());
        return entity;
    }

    // JPA → Domain: para retornar a la aplicación
    public Student toDomain(StudentJpaEntity entity) {
        return new Student(entity.getId(), entity.getName(), entity.getEmail());
    }
}
```

### 2. Request DTO → Command (Adapter In)

```java
// En el Controller: convierte el DTO HTTP en el Command de aplicación
RegisterStudentCommand toCommand(RegisterStudentRequest request) {
    return new RegisterStudentCommand(request.name(), request.email());
}
```

### 3. Domain → Response DTO (Adapter In)

```java
// En el Controller: convierte la entidad de dominio en la respuesta HTTP
StudentResponse toResponse(Student student) {
    return new StudentResponse(student.id(), student.name(), student.email());
}
```

---

## Principio: cada capa tiene sus propios objetos

| Capa | Objetos | Conversión |
|---|---|---|
| Domain | `Student`, `Course` | — |
| Application | `RegisterStudentCommand` | — |
| Adapter In | `RegisterStudentRequest`, `StudentResponse` | Mapper: Request→Command, Domain→Response |
| Adapter Out | `StudentJpaEntity` | Mapper: Domain→JPA, JPA→Domain |

No hay un único "Student" para todo el sistema. Hay un Student de dominio, un StudentJpaEntity para persistencia, y un StudentResponse para la API. Cada uno tiene su razón de existir.

---

## ¿Por qué no usar el mismo objeto para todo?

```java
// ❌ Si usas el mismo objeto para todo:
@Entity
public class Student {        // Tiene @Entity para JPA
    @JsonProperty("full_name") // Tiene anotaciones de Jackson
    private String name;

    @NotNull                   // Tiene Bean Validation de Spring
    private String email;
}
// Cambias Jackson → cambias la entidad de dominio
// Cambias JPA → cambias la entidad de dominio
// Las responsabilidades se mezclan. SRP violado.
```

```java
// ✅ Objetos separados por responsabilidad:
record Student(Long id, String name, String email) {}  // Dominio puro

@Entity class StudentJpaEntity { @Id Long id; String name; String email; }  // JPA

record StudentResponse(Long id, String name, String email) {}  // HTTP response
```
