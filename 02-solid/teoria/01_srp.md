# S — Single Responsibility Principle (SRP)

> "Una clase debe tener una, y solo una, razón para cambiar."
> — Robert C. Martin

## El concepto

SRP no dice que una clase debe hacer solo UNA cosa. Dice que debe tener UNA sola **razón para cambiar**. La distinción es sutil pero fundamental.

Una "razón para cambiar" equivale a un **actor** que puede solicitar ese cambio:
- El equipo de negocio pide cambiar las reglas
- El equipo de base de datos cambia el esquema
- El equipo de UX cambia el formato de los reportes

Si una clase responde a tres actores distintos, tiene tres razones para cambiar.

---

## El síntoma: "God Class"

Una clase que lo hace todo es una **God Class**. Violaciones típicas:

```java
// ❌ VIOLACIÓN: Esta clase responde a 3 actores diferentes
public class StudentService {

    // ACTOR 1: Equipo de negocio
    public boolean isEligibleForScholarship(Student s) {
        return s.gpa() >= 3.5 && s.attendanceRate() >= 0.90;
    }

    // ACTOR 2: Equipo de base de datos
    public void saveToDatabase(Student s) {
        // SQL directo...
    }

    // ACTOR 3: Equipo de reportes
    public String generateReport(Student s) {
        return "Nombre: " + s.name() + " | GPA: " + s.gpa();
    }
}
```

**Problema:** Si el equipo de base de datos cambia el esquema SQL, modificas `StudentService`. Si el equipo de reportes quiere otro formato, modificas `StudentService`. Si cambia la regla de beca, modificas `StudentService`. Tres actores, tres razones, muchos conflictos en control de versiones.

---

## La solución: separar por responsabilidad

```java
// ✅ CORRECTO: Cada clase tiene una sola razón para cambiar

// Solo responde al equipo de negocio
public class StudentEligibilityService {
    public boolean isEligibleForScholarship(Student s) { ... }
}

// Solo responde al equipo de base de datos
public class StudentRepository {
    public void save(Student s) { ... }
}

// Solo responde al equipo de reportes
public class StudentReportGenerator {
    public String generate(Student s) { ... }
}
```

---

## En el contexto de Clean Architecture

SRP es la razón por la que cada capa tiene su propio conjunto de clases:

- Una `Entidad` solo cambia cuando cambian las reglas de negocio fundamentales
- Un `UseCase` solo cambia cuando cambia el flujo de una operación
- Un `Controller` solo cambia cuando cambia la interfaz HTTP
- Un `JpaAdapter` solo cambia cuando cambia la persistencia

Si una clase en Clean Architecture tiene más de una razón para cambiar, está en la capa equivocada.

---

## Cómo detectar una violación de SRP

Hazte estas preguntas sobre cualquier clase:

1. ¿Podría ser modificada por diferentes equipos (negocio, DB, UI, infra)?
2. ¿Tiene más de una sección con imports de distintos dominios técnicos?
3. ¿Si la describes en una frase, necesitas usar "y" o "también"?

Si respondiste sí a cualquiera → hay una violación de SRP.

---

## Código de este módulo

- `violation/StudentReportService.java` — Viola SRP: negocio + reportes en una clase
- `correcto/StudentBusinessService.java` — Solo reglas de negocio
- `correcto/StudentReportService.java` — Solo lógica de reportes
