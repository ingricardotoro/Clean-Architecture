# La Regla de Dependencia

## La regla más importante de Clean Architecture

> "Las dependencias del código fuente deben apuntar solo hacia adentro,
> hacia las políticas de más alto nivel."
> — Robert C. Martin

Esta es **LA** regla. Todas las demás son consecuencias de esta.

---

## ¿Qué significa "apuntar hacia adentro"?

```
    ┌─────────────────────────────────┐
    │  Infrastructure (Spring, JPA)   │
    │  ┌───────────────────────────┐  │
    │  │  Adapters                 │  │
    │  │  ┌─────────────────────┐  │  │
    │  │  │  Application        │  │  │
    │  │  │  ┌───────────────┐  │  │  │
    │  │  │  │  Domain       │  │  │  │
    │  │  │  └───────────────┘  │  │  │
    │  │  └─────────────────────┘  │  │
    │  └───────────────────────────┘  │
    └─────────────────────────────────┘

Infraestructura ──► Adapters ──► Application ──► Domain
```

Significa que la flecha de dependencia (`import`) solo puede ir de derecha a izquierda en el diagrama, o de afuera hacia adentro en el círculo.

---

## Verificación con imports

Puedes verificar la Regla de Dependencia mirando los imports de cada clase:

### ✅ Imports CORRECTOS

```java
// En Application: puede importar Domain
import com.universidad.cleanarch.domain.model.Student;

// En Adapter: puede importar Application y Domain
import com.universidad.cleanarch.application.port.input.EnrollStudentUseCase;
import com.universidad.cleanarch.domain.model.Student;

// En Infrastructure: puede importar todo
import org.springframework.boot.SpringApplication;
import com.universidad.cleanarch.adapter.in.web.StudentController;
```

### ❌ Imports PROHIBIDOS

```java
// En Domain: NO puede importar nada externo
import org.springframework.stereotype.Component;  // ← VIOLACIÓN

// En Application: NO puede importar Adapters ni Infrastructure
import com.universidad.cleanarch.adapter.out.persistence.StudentJpaAdapter;  // ← VIOLACIÓN
import org.springframework.data.jpa.repository.JpaRepository;  // ← VIOLACIÓN

// En Adapter: NO puede importar Infrastructure (solo la usa indirectamente)
import org.springframework.boot.SpringApplication;  // ← Raro, señal de problemas
```

---

## La "Inversión de Control" como mecanismo

Entonces, ¿cómo hace la aplicación para usar la base de datos si no puede importarla?

La respuesta es la **Inversión de Control** (IoC):

```java
// La interfaz está en Application (capa interna)
public interface StudentRepository {
    Optional<Student> findById(Long id);
}

// La implementación está en Adapter (capa externa)
// La implementación conoce a Application, no al revés
public class StudentJpaAdapter implements StudentRepository { ... }

// La conexión la hace Infrastructure (aún más externa)
@Bean
public StudentRepository studentRepository(StudentJpaAdapter adapter) {
    return adapter;
}
```

El flujo de control va hacia afuera, pero las dependencias del código fuente van hacia adentro. Son opuestos. Eso es la inversión.

---

## Una regla para memorizar

**"Ningún nombre en la capa X puede aparecer en el código fuente de la capa Y,
si Y está más adentro que X."**

Si ves `import com.*.adapter.*` en una clase de `application/`, hay una violación.
Si ves `import com.*.infrastructure.*` en una clase de `domain/`, hay una violación.
