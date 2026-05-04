# ¿Qué son los Casos de Uso?

## Definición

Un caso de uso es una **acción específica que un usuario puede realizar con el sistema**. Representa las **reglas de negocio de la aplicación** (distintas de las reglas de la entidad).

En Clean Architecture, un caso de uso:
- Tiene UN solo propósito
- Tiene UN método de entrada (`execute`, `handle`, `invoke`)
- Orquesta entidades para cumplir ese propósito
- Delega la persistencia a través de puertos

---

## "StudentService" vs Casos de Uso

El problema del `StudentService` tradicional:

```java
// ❌ "Fat Service" — 20 responsabilidades en una clase
@Service
public class StudentService {
    public Student register(String name, String email) { ... }
    public Student findById(Long id) { ... }
    public List<Student> findAll() { ... }
    public Student updateEmail(Long id, String email) { ... }
    public void delete(Long id) { ... }
    public Enrollment enroll(Long studentId, Long courseId) { ... }
    public void cancelEnrollment(Long enrollmentId) { ... }
    public List<Course> getEnrolledCourses(Long studentId) { ... }
    // ... y sigue creciendo
}
```

**Problemas:**
- Crece indefinidamente
- Difícil de testear (muchas dependencias)
- Difícil de entender (¿qué hace exactamente?)
- Viola SRP: cambia por muchas razones

```java
// ✅ UN caso de uso, UN propósito
public interface RegisterStudentUseCase {
    Student execute(RegisterStudentCommand command);
}

public interface EnrollStudentUseCase {
    Enrollment execute(EnrollStudentCommand command);
}

public interface GetStudentCoursesUseCase {
    List<Course> execute(Long studentId);
}
```

**Ventajas:**
- Cada clase es pequeña y enfocada
- Fácil de testear (pocas dependencias)
- El nombre expresa exactamente qué hace
- Agregar una nueva funcionalidad = agregar una nueva clase

---

## La estructura de un caso de uso

```
Input  ──►  UseCase  ──►  Domain Entities
                    ──►  Output Ports (para persistir)
              ──►  Output (el resultado)
```

```java
public class EnrollStudentService implements EnrollStudentUseCase {

    private final StudentRepository studentRepo;   // Puerto de salida
    private final CourseRepository courseRepo;     // Puerto de salida
    private final EnrollmentRepository enrollRepo; // Puerto de salida

    @Override
    public Enrollment execute(EnrollStudentCommand command) {
        // 1. Cargar entidades (a través de puertos)
        Student student = studentRepo.findById(command.studentId())
            .orElseThrow(() -> new StudentNotFoundException(command.studentId()));

        Course course = courseRepo.findById(command.courseId())
            .orElseThrow(() -> new CourseNotFoundException(command.courseId()));

        // 2. Verificar reglas de negocio
        int currentEnrollments = enrollRepo.countByCourseId(command.courseId());
        if (course.isFull(currentEnrollments)) {
            throw new CourseFullException(command.courseId());
        }

        // 3. Ejecutar la operación de dominio
        Enrollment enrollment = Enrollment.create(student.id(), course.id());

        // 4. Persistir (a través del puerto)
        return enrollRepo.save(enrollment);
    }
}
```
