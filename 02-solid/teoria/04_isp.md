# I — Interface Segregation Principle (ISP)

> "Los clientes no deberían verse obligados a depender de interfaces que no utilizan."
> — Robert C. Martin

## El concepto

Una interfaz "gorda" obliga a sus implementadores a definir métodos que no necesitan. Esto crea acoplamiento innecesario y señal de que la interfaz tiene demasiadas responsabilidades.

La solución es dividir interfaces grandes en interfaces más pequeñas y específicas. Cada cliente usa solo lo que necesita.

---

## El síntoma: implementar métodos que lanzar excepciones

Cuando una clase implementa una interfaz y lanza `UnsupportedOperationException` en algunos métodos, es una señal clara de violación de ISP:

```java
// ❌ VIOLACIÓN: Interfaz "gorda" que nadie puede cumplir completamente

public interface StudentOperations {
    Student findById(Long id);
    List<Student> findAll();
    Student save(Student student);
    void delete(Long id);
    List<Student> findByGpaAbove(double gpa);
    byte[] exportToPdf();                    // ← ¿Esto pertenece a un repositorio?
    void sendWelcomeEmail(Student student);  // ← ¿Y esto?
    String generateReport(Student student);  // ← ¿Y esto?
}

// Un repositorio JPA NO puede exportar PDF ni enviar emails
public class StudentJpaRepository implements StudentOperations {
    @Override public Student findById(Long id) { /* OK */ return null; }
    @Override public List<Student> findAll() { /* OK */ return null; }
    @Override public Student save(Student s) { /* OK */ return null; }
    @Override public void delete(Long id) { /* OK */ }
    @Override public List<Student> findByGpaAbove(double gpa) { /* OK */ return null; }

    @Override
    public byte[] exportToPdf() {
        throw new UnsupportedOperationException("No aplica a repositorio");
        // ← ISP y LSP violados al mismo tiempo
    }

    @Override
    public void sendWelcomeEmail(Student student) {
        throw new UnsupportedOperationException("No aplica a repositorio");
    }

    @Override
    public String generateReport(Student student) {
        throw new UnsupportedOperationException("No aplica a repositorio");
    }
}
```

---

## La solución: interfaces específicas por responsabilidad

```java
// ✅ CORRECTO: Cada interfaz tiene una responsabilidad específica

// Solo lo que necesita la persistencia
public interface StudentRepository {
    Optional<Student> findById(Long id);
    List<Student> findAll();
    Student save(Student student);
    void deleteById(Long id);
}

// Solo lo que necesita la búsqueda avanzada
public interface StudentQueryRepository {
    List<Student> findByGpaAbove(double gpa);
    List<Student> findByNameContaining(String name);
}

// Solo lo que necesita el servicio de reportes
public interface StudentReportPort {
    byte[] exportToPdf(List<Student> students);
    String generateSummary(Student student);
}

// Solo lo que necesita el servicio de notificaciones
public interface StudentNotificationPort {
    void sendWelcomeEmail(Student student);
    void sendAlertEmail(Student student, String message);
}

// Cada implementador solo cumple lo que puede cumplir
public class StudentJpaAdapter implements StudentRepository, StudentQueryRepository {
    // Implementa solo los métodos de persistencia y consulta
    // No sabe nada de PDFs ni emails
}

public class PdfReportAdapter implements StudentReportPort {
    // Solo genera PDFs. No sabe nada de persistencia.
}
```

---

## En el contexto de Clean Architecture

ISP es la razón por la que los **puertos** (interfaces) en Clean Architecture son pequeños y específicos:

```java
// Un puerto por operación o grupo cohesivo de operaciones
public interface EnrollStudentUseCase {
    Enrollment execute(EnrollStudentCommand command);
}

public interface GetStudentCoursesUseCase {
    List<Course> execute(Long studentId);
}

// No existe un "StudentUseCase" con 20 métodos
```

Esto permite que los controllers solo dependan de los casos de uso que realmente usan, sin arrastrar dependencias innecesarias.

---

## Código de este módulo

- `violation/UniversityService.java` — Interfaz gorda con múltiples responsabilidades
- `correcto/StudentRepository.java` — Puerto específico de persistencia
- `correcto/StudentNotifier.java` — Puerto específico de notificaciones
- `correcto/StudentReportPort.java` — Puerto específico de reportes
