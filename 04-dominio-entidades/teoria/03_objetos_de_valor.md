# Objetos de Valor (Value Objects)

## ¿Qué es un Objeto de Valor?

A diferencia de las Entidades (que tienen identidad), los Objetos de Valor se definen por su **contenido**. Dos objetos de valor con el mismo contenido son indistinguibles.

Características:
- **Sin identidad propia**: no tienen ID
- **Inmutables**: no cambian después de ser creados
- **Autovalidados**: garantizan su propia validez
- **Comparados por valor**: `email1.equals(email2)` es `true` si tienen el mismo string

---

## Java 21 Records como Value Objects perfectos

Los `record` de Java son la implementación ideal de Value Objects:

```java
// Java 21 record = Value Object con equals/hashCode/toString automáticos
public record Email(String value) {
    public Email {
        if (value == null || !value.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Email inválido: " + value);
        }
    }
}

Email e1 = new Email("ana@uni.edu");
Email e2 = new Email("ana@uni.edu");
e1.equals(e2);  // true — mismo valor, equivalentes
e1.value();     // "ana@uni.edu" — Java genera el accessor automáticamente
```

---

## Ventajas de usar Value Objects en el dominio

### Sin Value Objects: "Primitive Obsession"

```java
// ❌ SIN Value Objects: los primitivos no se validan solos
public record Student(Long id, String name, String email, double gpa) {}

// Cualquier código puede pasar valores inválidos:
new Student(1L, "", "esto no es un email", 99.0); // Se crea sin error
```

### Con Value Objects: seguridad en el tipo

```java
// ✅ CON Value Objects: imposible crear un estado inválido
public record Student(Long id, String name, Email email, GradePoint gpa) {}

new Student(1L, "Ana", new Email("no-es-email"), new GradePoint(99.0));
// ↑ Lanza IllegalArgumentException en la construcción de Email y GradePoint
// Un Student inválido no puede existir en el sistema
```

---

## Value Objects en nuestro proyecto

| Value Object | Valida | Beneficio |
|---|---|---|
| `Email` | Formato de email | Imposible tener email inválido en el sistema |
| `GradePoint` | Rango 0.0-4.0 | Imposible tener GPA fuera de rango |
| `StudentId` | ID positivo | Tipado fuerte, no confundir con CourseId |

---

## Typed IDs: evitar confundir IDs

```java
// ❌ SIN typed IDs: fácil de confundir
void enroll(Long studentId, Long courseId) { ... }

// Si alguien llama:
enroll(courseId, studentId); // Compilador no detecta el error

// ✅ CON typed IDs: el compilador te protege
void enroll(StudentId studentId, CourseId courseId) { ... }

enroll(new CourseId(5L), new StudentId(1L)); // ERROR DE COMPILACIÓN
```
