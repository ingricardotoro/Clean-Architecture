# Errores Comunes en Clean Architecture

Conocer los errores típicos es tan importante como conocer los principios. Aquí están los más frecuentes:

---

## Error 1: La entidad de dominio como entidad JPA

### El problema

```java
// ❌ INCORRECTO: La entidad de dominio está acoplada a JPA
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity                      // ← Esto es JPA (infraestructura)
public class Student {       // ← Esto debería ser dominio puro

    @Id
    private Long id;

    @Column(nullable = false)
    private String name;
}
```

**¿Por qué es un error?**
- Si cambias de JPA a MongoDB, debes modificar tu entidad de DOMINIO.
- Tus reglas de negocio dependen de un detalle de infraestructura.
- No puedes testear `Student` sin el contexto de JPA.

### La solución

```java
// ✅ CORRECTO: Dos clases separadas con responsabilidades distintas

// Dominio (capa 1): pura Java, sin anotaciones de framework
public record Student(Long id, String name, String email) {}

// Infraestructura (capa 3/4): con anotaciones JPA
@Entity
@Table(name = "students")
public class StudentJpaEntity {
    @Id private Long id;
    @Column private String name;
    @Column private String email;
}
```

---

## Error 2: El caso de uso retorna entidades JPA

### El problema

```java
// ❌ INCORRECTO: El caso de uso retorna una entidad de la capa de infraestructura
import com.universidad.cleanarch.adapter.out.persistence.entity.StudentJpaEntity;

public interface GetStudentUseCase {
    StudentJpaEntity execute(Long id);  // ← Capa 2 dependiendo de capa 3/4
}
```

### La solución

```java
// ✅ CORRECTO: El caso de uso retorna un objeto del dominio
import com.universidad.cleanarch.domain.model.Student;

public interface GetStudentUseCase {
    Student execute(Long id);  // ← Dominio puro
}
```

---

## Error 3: El repositorio en el dominio importa JPA

### El problema

```java
// ❌ INCORRECTO: El puerto de salida (en capa 2) extiende JPA
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // Ahora el dominio/aplicación depende de Spring Data
}
```

### La solución

```java
// ✅ CORRECTO: El puerto es una interfaz Java pura
// Vive en la capa de Application (no en Infrastructure)
public interface StudentRepository {
    Optional<Student> findById(Long id);
    List<Student> findAll();
    Student save(Student student);
    void deleteById(Long id);
}

// La implementación con JPA vive en la capa de adaptadores
public class StudentJpaAdapter implements StudentRepository {
    private final StudentJpaRepository jpaRepository;
    // ...
}
```

---

## Error 4: El controller tiene lógica de negocio

### El problema

```java
// ❌ INCORRECTO: Lógica de negocio dentro del controller
@RestController
public class StudentController {

    @PostMapping("/enroll")
    public ResponseEntity<?> enroll(@RequestBody EnrollRequest request) {
        // Verificar cupo disponible
        Course course = courseRepo.findById(request.courseId()).orElseThrow();
        if (course.getEnrolledCount() >= course.getMaxCapacity()) {
            return ResponseEntity.badRequest().body("Curso lleno");
        }
        // Verificar que el estudiante no está ya inscrito
        boolean alreadyEnrolled = enrollmentRepo.existsByStudentAndCourse(...);
        if (alreadyEnrolled) { ... }
        // ... más lógica
    }
}
```

**¿Por qué es un error?**
- Esta lógica no se puede reusar desde otro canal (consola, jobs batch, etc.)
- No se puede testear sin levantar el servidor HTTP
- El controller tiene demasiadas responsabilidades

### La solución

```java
// ✅ CORRECTO: El controller solo delega
@RestController
public class StudentController {

    private final EnrollStudentUseCase enrollStudentUseCase;

    @PostMapping("/enroll")
    public ResponseEntity<EnrollmentResponse> enroll(@RequestBody EnrollRequest request) {
        EnrollStudentCommand command = new EnrollStudentCommand(
            request.studentId(),
            request.courseId()
        );
        Enrollment result = enrollStudentUseCase.execute(command);
        return ResponseEntity.ok(EnrollmentResponse.from(result));
    }
}
```

---

## Error 5: Ignorar la Regla de Dependencia "porque es solo un import"

### El problema

```java
// ❌ INCORRECTO: Un servicio de aplicación importa una clase de infraestructura
// "Total, es solo una clase utilitaria..."
import org.springframework.stereotype.Service;
import com.universidad.cleanarch.infrastructure.config.AppConfig;

@Service  // ← Anotación de Spring en la capa de aplicación
public class EnrollStudentService implements EnrollStudentUseCase {
```

**¿Por qué importa?**
- Cada import hacia afuera es una cadena que te ata a un framework.
- Si un día quieres usar Quarkus en lugar de Spring, tienes que tocar tus casos de uso.

### La solución

```java
// ✅ CORRECTO: El servicio de aplicación es Java puro
// La anotación @Service se agrega en la configuración (BeanConfiguration.java)
public class EnrollStudentService implements EnrollStudentUseCase {
    // Sin imports de Spring, JPA, ni ningún framework
}
```

---

## Resumen de los errores

| Error | Síntoma | Solución |
|---|---|---|
| Entidad de dominio = Entidad JPA | `@Entity` en el dominio | Dos clases: una de dominio, una de JPA |
| Use Case retorna JPA entity | Import de `*adapter*` en `application` | Usar objetos del dominio |
| Repository extiende JpaRepository | Import de Spring en el dominio | Puerto como interfaz Java pura |
| Lógica de negocio en Controller | Controller con más de 10 líneas de lógica | Delegar al Use Case |
| Spring en la capa de aplicación | `@Service`, `@Component` en use cases | Configurar beans externamente |

---

> "La forma de medir la calidad de una arquitectura es cuánto se puede posponer las decisiones técnicas sin bloquear el negocio."
> — Robert C. Martin
