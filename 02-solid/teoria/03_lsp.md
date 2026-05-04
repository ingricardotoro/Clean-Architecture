# L — Liskov Substitution Principle (LSP)

> "Los objetos de un programa deberían ser reemplazables por instancias de sus subtipos sin alterar la corrección del programa."
> — Barbara Liskov (1987)

## El concepto

Si tienes una clase `B` que extiende `A`, entonces deberías poder usar `B` en cualquier lugar donde se espera `A` **sin que el programa se comporte de manera inesperada**.

LSP es la garantía de que la herencia o la implementación de interfaces no crea sorpresas.

---

## El síntoma: la subclase que lanza excepciones inesperadas

El ejemplo clásico: el rectángulo y el cuadrado.

```java
// ❌ VIOLACIÓN: Cuadrado extiende Rectángulo pero rompe su contrato

public class Rectangle {
    protected int width;
    protected int height;

    public void setWidth(int width)   { this.width = width; }
    public void setHeight(int height) { this.height = height; }
    public int area() { return width * height; }
}

public class Square extends Rectangle {

    // PROBLEMA: Overriding que rompe el contrato del padre
    @Override
    public void setWidth(int width) {
        this.width = width;
        this.height = width;  // ← Un cuadrado fuerza ambos lados iguales
    }

    @Override
    public void setHeight(int height) {
        this.width = height;  // ← Esto sorprendería a quien usa Rectangle
        this.height = height;
    }
}

// Código que usa Rectangle (espera cierto comportamiento)
void printArea(Rectangle r) {
    r.setWidth(5);
    r.setHeight(3);
    // Se espera área = 15. Pero si r es un Square, área = 9.
    // ¡LSP violado!
    System.out.println(r.area());
}
```

---

## Un ejemplo más cercano a la arquitectura universitaria

```java
// ❌ VIOLACIÓN: La subclase introduce restricciones que el padre no tiene

public interface UserRepository {
    Optional<User> findById(Long id);
    User save(User user);
    void delete(Long id);          // ← Parte del contrato
}

public class ReadOnlyUserRepository implements UserRepository {
    @Override
    public Optional<User> findById(Long id) { /* OK */ return Optional.empty(); }

    @Override
    public User save(User user) {
        throw new UnsupportedOperationException("Este repositorio es de solo lectura");
        // ← ROMPE el contrato: quien espera UserRepository no anticipa esta excepción
    }

    @Override
    public void delete(Long id) {
        throw new UnsupportedOperationException("Este repositorio es de solo lectura");
    }
}
```

**Problema:** Cualquier código que use `UserRepository` puede romperse si recibe un `ReadOnlyUserRepository`.

---

## La solución: diseñar la jerarquía correctamente

```java
// ✅ CORRECTO: La jerarquía refleja el verdadero contrato

public interface ReadableUserRepository {
    Optional<User> findById(Long id);
    List<User> findAll();
}

public interface WritableUserRepository extends ReadableUserRepository {
    User save(User user);
    void delete(Long id);
}

// Implementación de solo lectura: cumple su contrato al 100%
public class CachedUserRepository implements ReadableUserRepository {
    @Override
    public Optional<User> findById(Long id) { /* ... */ return Optional.empty(); }

    @Override
    public List<User> findAll() { /* ... */ return List.of(); }
    // NO tiene save ni delete. No los promete. No los rompe.
}

// Implementación completa: también cumple su contrato al 100%
public class JpaUserRepository implements WritableUserRepository {
    @Override public Optional<User> findById(Long id) { /* ... */ return Optional.empty(); }
    @Override public List<User> findAll() { /* ... */ return List.of(); }
    @Override public User save(User user) { /* ... */ return user; }
    @Override public void delete(Long id) { /* ... */ }
}
```

---

## En el contexto de Clean Architecture

LSP garantiza que los **adaptadores son intercambiables**:

```java
// El caso de uso depende del puerto (interfaz)
public class EnrollStudentService {
    private final StudentRepository repository; // ← Solo conoce el contrato

    // En producción: repository = JpaStudentAdapter
    // En tests: repository = InMemoryStudentAdapter
    // AMBAS deben cumplir el contrato de StudentRepository sin sorpresas
}
```

Si un adaptador viola LSP (lanza excepciones que el contrato no define, o retorna nulos donde se esperan objetos), el caso de uso fallará en producción pero no en tests, o viceversa.

---

## Código de este módulo

- `violation/Bird.java` + `Penguin.java` — Violación clásica de LSP con herencia
- `correcto/FlyingBird.java` + `NonFlyingBird.java` — Jerarquía correcta
