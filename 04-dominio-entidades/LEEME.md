# Módulo 04 — Dominio y Entidades

## ¿Qué vas a aprender?

- Qué es una Entidad y cómo se diferencia de un simple "POJO con getters"
- Qué son los Objetos de Valor (Value Objects) y cuándo usarlos
- Cómo las entidades contienen y protegen las reglas de negocio
- Por qué usar Java 21 records para objetos de valor

---

## Ruta de estudio

### Paso 1 — Lee la teoría
1. [`teoria/01_entidades.md`](teoria/01_entidades.md) — Entidad vs POJO
2. [`teoria/02_reglas_de_negocio.md`](teoria/02_reglas_de_negocio.md) — Dónde viven las reglas
3. [`teoria/03_objetos_de_valor.md`](teoria/03_objetos_de_valor.md) — Value Objects con Java 21

### Paso 2 — Estudia el código

```
src/main/java/com/universidad/cleanarch/m04/domain/
├── model/
│   ├── Student.java          ← Entidad con reglas de negocio
│   ├── Course.java           ← Entidad con invariantes
│   ├── Professor.java        ← Entidad
│   └── Enrollment.java       ← Entidad de relación
├── valueobject/
│   ├── Email.java            ← Value Object con validación
│   ├── StudentId.java        ← Value Object (typed ID)
│   └── GradePoint.java       ← Value Object con restricciones
└── exception/
    ├── StudentNotFoundException.java
    ├── CourseFullException.java
    └── AlreadyEnrolledException.java
```

---

## Concepto clave

Una Entidad no es solo datos. Es **datos + reglas + invariantes**.

```java
// POJO sin reglas (no es una entidad de dominio real)
class Student { String name; String email; }

// Entidad con reglas
record Student(String name, Email email, GradePoint gpa) {
    // El constructor garantiza que name nunca es null
    // Email garantiza que el formato es válido
    // GradePoint garantiza que el rango es 0.0-4.0
    // Un Student inválido no puede ser creado
}
```

---

## Siguiente módulo

[Módulo 05 — Casos de Uso](../05-casos-de-uso/LEEME.md)
