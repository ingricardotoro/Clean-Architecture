# Puertos de Entrada y Salida

## ¿Qué es un puerto?

Un puerto es una **interfaz** que define un contrato entre capas. Es el punto de conexión donde una capa habla con otra sin conocer sus detalles internos.

El término "puerto" viene de la arquitectura hexagonal (Alistair Cockburn) y Clean Architecture lo adopta como concepto central.

---

## Puerto de Entrada (Input Port)

Define **lo que el sistema puede hacer**. Es el contrato que el mundo exterior debe usar para interactuar con la aplicación.

```
Mundo exterior ──► [Puerto de Entrada] ──► Lógica de Aplicación
(Controller, CLI, Batch)    (Interfaz)          (Service)
```

```java
// PUERTO DE ENTRADA: el contrato de lo que la aplicación puede hacer
// Vive en: application/port/input/
public interface EnrollStudentUseCase {
    Enrollment execute(EnrollStudentCommand command);
}

// El Service IMPLEMENTA el puerto (es el destino)
public class EnrollStudentService implements EnrollStudentUseCase {
    @Override
    public Enrollment execute(EnrollStudentCommand command) { ... }
}

// El Controller USA el puerto (sin conocer EnrollStudentService)
public class StudentController {
    private final EnrollStudentUseCase enrollStudentUseCase; // ← Interfaz, no la clase
}
```

---

## Puerto de Salida (Output Port)

Define **lo que la aplicación necesita del mundo exterior**. Es el contrato que la infraestructura debe cumplir para ser usada por la aplicación.

```
Lógica de Aplicación ──► [Puerto de Salida] ──► Infraestructura
(Service)                   (Interfaz)            (JPA Adapter, API externa)
```

```java
// PUERTO DE SALIDA: lo que la aplicación NECESITA
// Vive en: application/port/output/ (o application/)
public interface StudentRepository {
    Optional<Student> findById(Long id);
    Student save(Student student);
    boolean existsByEmail(String email);
}

// El JPA Adapter IMPLEMENTA el puerto (es el proveedor)
public class StudentJpaAdapter implements StudentRepository {
    @Override
    public Optional<Student> findById(Long id) { /* JPA aquí */ }
}

// El Service USA el puerto (sin conocer StudentJpaAdapter)
public class RegisterStudentService {
    private final StudentRepository studentRepository; // ← Interfaz, no la clase
}
```

---

## El diagrama completo de puertos

```
┌─────────────────────────────────────────────────────────────┐
│                                                             │
│  [HTTP Controller]                                          │
│       │ usa                                                 │
│       ▼                                                     │
│  [EnrollStudentUseCase] ← Puerto de Entrada (interfaz)      │
│       │ implementa                                          │
│       ▼                                                     │
│  [EnrollStudentService] ← Implementación                    │
│       │ usa                                                 │
│       ▼                                                     │
│  [StudentRepository]    ← Puerto de Salida (interfaz)       │
│       │ implementa                                          │
│       ▼                                                     │
│  [StudentJpaAdapter]    ← Implementación                    │
│       │ usa                                                 │
│       ▼                                                     │
│  [Spring Data JPA + H2] ← Infraestructura real              │
│                                                             │
└─────────────────────────────────────────────────────────────┘

Dirección de las dependencias (imports): siempre hacia arriba ↑
```

---

## Resumen

| Tipo | Ubicación | ¿Quién la define? | ¿Quién la implementa? | ¿Quién la usa? |
|---|---|---|---|---|
| Input Port | `application/port/input/` | Application | Application (Service) | Adapter (Controller) |
| Output Port | `application/port/output/` | Application | Adapter (JPA Adapter) | Application (Service) |
