# Entidades de Dominio

## ¿Qué es una Entidad?

Una Entidad es un objeto del dominio que tiene:
1. **Identidad única**: existe una forma de distinguirla de otras entidades del mismo tipo
2. **Ciclo de vida**: puede ser creada, modificada, y destruida
3. **Reglas de negocio**: encapsula las reglas que siempre deben cumplirse (invariantes)

La clave no son los datos, sino las **invariantes**: condiciones que el objeto debe cumplir en todo momento.

---

## Entidad vs POJO

```java
// ❌ POJO sin protección — Cualquier código externo puede crear un estado inválido
class Student {
    public Long id;
    public String name;
    public String email;
    public double gpa;
    // ¿Quién garantiza que name no sea null?
    // ¿Quién garantiza que gpa esté entre 0 y 4?
    // ¿Quién garantiza que email tenga @?
    // Nadie. Cualquier clase puede violar estas reglas.
}

// ✅ ENTIDAD CON INVARIANTES — El objeto se protege a sí mismo
public record Student(Long id, String name, Email email, GradePoint gpa) {
    public Student {
        Objects.requireNonNull(name, "El nombre es obligatorio");
        if (name.isBlank()) throw new IllegalArgumentException("El nombre no puede ser vacío");
        Objects.requireNonNull(email, "El email es obligatorio");
        Objects.requireNonNull(gpa, "El GPA es obligatorio");
        // Si llega aquí, el Student está en un estado válido garantizado
    }
}
```

---

## La identidad de una Entidad

Dos estudiantes pueden tener el mismo nombre, pero son personas distintas.
Su identidad está definida por su ID, no por sus atributos.

```java
Student ana1 = new Student(1L, "Ana García", email1, gpa1);
Student ana2 = new Student(2L, "Ana García", email1, gpa1);

// Mismos datos, distintas personas
ana1.equals(ana2); // false — son entidades distintas por ID
```

Contraste con los Objetos de Valor (ver módulo siguiente):
```java
Email email1 = new Email("ana@uni.edu");
Email email2 = new Email("ana@uni.edu");

email1.equals(email2); // true — mismo valor, son equivalentes
```

---

## Invariantes: las reglas que siempre deben cumplirse

Un invariante es una condición que NUNCA puede violarse, sin importar cómo se use el objeto.

**Invariantes del estudiante:**
- El nombre siempre es no nulo y no vacío
- El email siempre tiene formato válido
- El GPA siempre está entre 0.0 y 4.0
- El estudiante siempre tiene un ID después de ser persistido

**Cómo las protegemos:**
```java
public record Student(Long id, String name, Email email, GradePoint gpa) {
    // El constructor compacto de Java 21 ejecuta estas validaciones
    // ANTES de crear el objeto. Un Student inválido no puede existir.
    public Student {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Nombre inválido");
    }
}
```

---

## Las entidades de nuestro proyecto

| Entidad | Identidad | Invariantes principales |
|---|---|---|
| `Student` | ID único | Nombre no vacío, email válido, GPA 0-4 |
| `Course` | ID único | Nombre no vacío, capacidad > 0 |
| `Professor` | ID único | Nombre no vacío, email válido |
| `Enrollment` | Combinación Student+Course | El estudiante existe, el curso existe, el curso no está lleno |
