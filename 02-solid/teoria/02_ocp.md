# O — Open/Closed Principle (OCP)

> "Las entidades de software deben estar abiertas para extensión, pero cerradas para modificación."
> — Bertrand Meyer (popularizado por Uncle Bob)

## El concepto

Una clase está **abierta** si puedes extender su comportamiento.
Una clase está **cerrada** si extenderla no requiere modificar su código existente.

OCP es el principio que te permite agregar funcionalidad nueva sin tocar (y potencialmente romper) código que ya funciona.

---

## El síntoma: el switch/if infinito

Cada vez que agregas un nuevo tipo, tienes que modificar todas las clases que conocen ese tipo:

```java
// ❌ VIOLACIÓN: Cada nuevo tipo de descuento requiere modificar este método
public class DiscountCalculator {

    public double calculate(String userType, double price) {
        if (userType.equals("STUDENT")) {
            return price * 0.20; // 20% de descuento
        } else if (userType.equals("PROFESSOR")) {
            return price * 0.30; // 30% de descuento
        } else if (userType.equals("STAFF")) {
            return price * 0.15; // 15% de descuento
        }
        // Mañana llega un nuevo tipo "ALUMNI" y DEBES modificar esta clase
        return 0;
    }
}
```

**Problema:** Para agregar `ALUMNI`, modificas una clase que ya funciona. Riesgo de romper `STUDENT` y `PROFESSOR`.

---

## La solución: abstraer el comportamiento variable

```java
// ✅ CORRECTO: La estrategia está abierta para extensión

// La abstracción (cerrada para modificación)
public interface DiscountStrategy {
    double calculate(double price);
    String userType();
}

// Extensión sin tocar nada existente
public record StudentDiscount() implements DiscountStrategy {
    public double calculate(double price) { return price * 0.20; }
    public String userType() { return "STUDENT"; }
}

public record ProfessorDiscount() implements DiscountStrategy {
    public double calculate(double price) { return price * 0.30; }
    public String userType() { return "PROFESSOR"; }
}

// Para agregar ALUMNI: solo creas esta clase. Nada más.
public record AlumniDiscount() implements DiscountStrategy {
    public double calculate(double price) { return price * 0.10; }
    public String userType() { return "ALUMNI"; }
}

// El calculador no necesita modificarse nunca
public class DiscountCalculator {
    private final List<DiscountStrategy> strategies;

    public double calculate(String userType, double price) {
        return strategies.stream()
            .filter(s -> s.userType().equals(userType))
            .findFirst()
            .map(s -> s.calculate(price))
            .orElse(0.0);
    }
}
```

---

## En el contexto de Clean Architecture

OCP es la razón por la que los **puertos** son interfaces:

```java
// El puerto está CERRADO para modificación
public interface StudentRepository {
    Optional<Student> findById(Long id);
    Student save(Student student);
}

// Las implementaciones están ABIERTAS para extensión:
// Hoy: JpaStudentAdapter
// Mañana: MongoStudentAdapter
// Pasado: InMemoryStudentAdapter (para tests)
// Ninguna de estas extensiones modifica el puerto.
```

---

## Código de este módulo

- `violation/DiscountCalculator.java` — Viola OCP: switch con tipos hardcodeados
- `correcto/DiscountStrategy.java` — La abstracción
- `correcto/StudentDiscountStrategy.java` — Una extensión concreta
- `correcto/ProfessorDiscountStrategy.java` — Otra extensión concreta
- `correcto/DiscountCalculator.java` — El calculador cerrado para modificación
