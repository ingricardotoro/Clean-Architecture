# D — Dependency Inversion Principle (DIP)

> "Los módulos de alto nivel no deben depender de módulos de bajo nivel.
> Ambos deben depender de abstracciones.
> Las abstracciones no deben depender de los detalles.
> Los detalles deben depender de las abstracciones."
> — Robert C. Martin

## El concepto

Este es el principio que más directamente da forma a Clean Architecture.

**Módulo de alto nivel:** contiene la lógica de negocio (casos de uso, entidades).
**Módulo de bajo nivel:** contiene los detalles técnicos (base de datos, HTTP, email).

El problema clásico es que el módulo de negocio (valioso) depende del módulo técnico (reemplazable). DIP invierte esa dependencia.

---

## Sin DIP: la dependencia va hacia el detalle

```
[EnrollStudentService]  ──depende──►  [MySQLStudentRepository]
     (alto nivel)                          (bajo nivel)
```

```java
// ❌ VIOLACIÓN: El caso de uso crea y depende de una implementación concreta

public class EnrollStudentService {

    // Depende directamente de la implementación de MySQL
    private final MySQLStudentRepository studentRepository = new MySQLStudentRepository();
    private final MySQLCourseRepository  courseRepository  = new MySQLCourseRepository();

    public Enrollment enroll(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId); // ← MySQL hardcodeado
        Course  course  = courseRepository.findById(courseId);   // ← MySQL hardcodeado

        // Si cambias de MySQL a MongoDB, debes modificar ESTE servicio
        // Si quieres testear, necesitas una base de datos MySQL real
        return new Enrollment(student, course);
    }
}
```

---

## Con DIP: la dependencia va hacia la abstracción

```
[EnrollStudentService]  ──depende──►  [StudentRepository (interfaz)]
     (alto nivel)                          (abstracción)
                                               ▲
                                               │ implementa
                                     [MySQLStudentAdapter]
                                          (bajo nivel)
```

```java
// ✅ CORRECTO: El caso de uso depende de una abstracción que él mismo define

// La abstracción: definida en la capa de aplicación
public interface StudentRepository {
    Optional<Student> findById(Long id);
}

public interface CourseRepository {
    Optional<Course> findById(Long id);
}

// El caso de uso: solo conoce abstracciones
public class EnrollStudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository  courseRepository;

    // Las implementaciones son INYECTADAS desde afuera (la capa de infraestructura)
    public EnrollStudentService(
            StudentRepository studentRepository,
            CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository  = courseRepository;
    }

    public Enrollment enroll(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException(courseId));
        return new Enrollment(student, course);
    }
}

// Las implementaciones concretas: en la capa de infraestructura
public class MySQLStudentAdapter implements StudentRepository { /* ... */ }
public class MongoStudentAdapter  implements StudentRepository { /* ... */ }

// Para tests: implementación en memoria (sin base de datos real)
public class InMemoryStudentRepository implements StudentRepository {
    private final Map<Long, Student> store = new HashMap<>();

    @Override
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }
}
```

---

## Por qué la interfaz vive en la capa de aplicación (no en infraestructura)

Este es el punto que más confunde. La interfaz `StudentRepository` está en la capa de **Aplicación**, no en la de **Infraestructura**. ¿Por qué?

```
┌─────────────────────────────────────────────┐
│  Infraestructura                             │
│  ┌──────────────────────────────────────┐   │
│  │  Adaptadores                         │   │
│  │  ┌────────────────────────────────┐  │   │
│  │  │  Aplicación                    │  │   │
│  │  │  ┌──────────────────────────┐  │  │   │
│  │  │  │  StudentRepository (IF)  │  │  │   │  ← Aquí, en Aplicación
│  │  │  └──────────────────────────┘  │  │   │
│  │  └────────────────────────────────┘  │   │
│  │  MySQLStudentAdapter implements ...  │   │  ← Implementación aquí
│  └──────────────────────────────────────┘   │
└─────────────────────────────────────────────┘
```

Porque la interfaz es **definida por quien la usa** (aplicación), no por quien la implementa (infraestructura). Eso es lo que "invierte" la dependencia: la infraestructura depende de la aplicación, no al revés.

---

## Código de este módulo

- `violation/EnrollStudentService.java` — Viola DIP: crea implementaciones concretas
- `correcto/StudentRepository.java` — Abstracción definida por la aplicación
- `correcto/EnrollStudentService.java` — Depende solo de abstracciones
- `correcto/InMemoryStudentRepository.java` — Implementación para tests
