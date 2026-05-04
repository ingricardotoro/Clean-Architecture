# Reglas de Negocio en el Dominio

## ¿Dónde viven las reglas de negocio?

Esta es una de las preguntas más importantes en el diseño de sistemas. La respuesta de Clean Architecture es: **en el dominio**, no en el controller, no en la base de datos, no en el framework.

---

## Tipos de reglas de negocio

### Tipo 1: Reglas de validación de entidad

Son condiciones que el objeto siempre debe cumplir.

```java
// Viven en el constructor del record (invariantes)
public record GradePoint(double value) {
    public GradePoint {
        if (value < 0.0 || value > 4.0) {
            throw new IllegalArgumentException(
                "El GPA debe estar entre 0.0 y 4.0, se recibió: " + value
            );
        }
    }
}
```

### Tipo 2: Reglas de comportamiento

Son lógicas que determinan qué puede hacer el objeto o qué condiciones cumple.

```java
public record Student(Long id, String name, Email email, GradePoint gpa) {

    // REGLA: Un estudiante está en riesgo si su GPA < 3.0
    public boolean isAtRisk() {
        return gpa.value() < 3.0;
    }

    // REGLA: Un estudiante es elegible para beca si GPA >= 3.5
    public boolean isEligibleForScholarship() {
        return gpa.value() >= 3.5;
    }
}
```

### Tipo 3: Reglas de proceso (en los Use Cases)

Son reglas que involucran múltiples entidades. Viven en los casos de uso.

```java
// En EnrollStudentService (Application):
// REGLA: No se puede inscribir a un estudiante en un curso lleno
if (course.isFull(currentEnrollments)) {
    throw new CourseFullException(courseId);
}

// REGLA: No se puede inscribir dos veces en el mismo curso
if (enrollmentRepository.existsByStudentAndCourse(studentId, courseId)) {
    throw new AlreadyEnrolledException(studentId, courseId);
}
```

---

## Por qué NO poner las reglas en el controller

```java
// ❌ INCORRECTO: Reglas de negocio en el controller
@PostMapping("/enroll")
public ResponseEntity<?> enroll(@RequestBody EnrollRequest req) {
    // Esta lógica no se puede reusar desde un job batch
    // Esta lógica no se puede testear sin levantar HTTP
    if (req.studentGpa() < 2.0) {
        return ResponseEntity.badRequest().body("GPA insuficiente");
    }
    // ...
}

// ✅ CORRECTO: Las reglas en el dominio, el controller solo delega
@PostMapping("/enroll")
public ResponseEntity<?> enroll(@RequestBody EnrollRequest req) {
    // El controller no tiene lógica de negocio
    // La validación ocurre en Student y en EnrollStudentService
    enrollStudentUseCase.execute(new EnrollStudentCommand(
        req.studentId(), req.courseId()
    ));
    return ResponseEntity.ok().build();
}
```

---

## Por qué NO poner las reglas en la base de datos

```sql
-- ❌ Regla de negocio como constraint SQL
ALTER TABLE students ADD CONSTRAINT chk_gpa CHECK (gpa BETWEEN 0.0 AND 4.0);

-- PROBLEMA: Esta regla no existe en el código. Solo existe en la BD.
-- Si cambias de base de datos, pierdes la regla.
-- No puedes testear esta regla sin una BD real.
-- La regla está duplicada (en SQL y en Java), y pueden desincronizarse.
```

Las reglas en la base de datos pueden ser un complemento (para integridad referencial), pero **no deben ser el único lugar** donde viven. El dominio debe ser la fuente de verdad.
