# El Diagrama de Capas

## Los cuatro círculos concéntricos

Clean Architecture define cuatro capas organizadas de adentro hacia afuera:

```
                    ┌─────────────────────────────────────────────┐
                    │                                             │
                    │  4. FRAMEWORKS & DRIVERS                    │
                    │  (Spring, JPA, H2, HTTP, Consola)           │
                    │                                             │
                    │   ┌─────────────────────────────────────┐  │
                    │   │                                     │  │
                    │   │  3. INTERFACE ADAPTERS               │  │
                    │   │  (Controllers, Presenters,           │  │
                    │   │   Gateways, JPA Repositories)        │  │
                    │   │                                     │  │
                    │   │   ┌───────────────────────────────┐ │  │
                    │   │   │                               │ │  │
                    │   │   │  2. APPLICATION               │ │  │
                    │   │   │  (Use Cases / Interactors)    │ │  │
                    │   │   │                               │ │  │
                    │   │   │   ┌─────────────────────────┐ │ │  │
                    │   │   │   │                         │ │ │  │
                    │   │   │   │  1. DOMAIN              │ │ │  │
                    │   │   │   │  (Entities, Value Objs) │ │ │  │
                    │   │   │   │                         │ │ │  │
                    │   │   │   └─────────────────────────┘ │ │  │
                    │   │   └───────────────────────────────┘ │  │
                    │   └─────────────────────────────────────┘  │
                    └─────────────────────────────────────────────┘

    Dirección de las dependencias: ──── siempre hacia ADENTRO ────►
```

---

## ¿Qué va en cada capa?

### Capa 1: Domain (Entities)

**¿Qué es?** El núcleo del sistema. Contiene las reglas de negocio más fundamentales.

**Regla:** No depende de NADA externo. Es Java puro.

```
com.universidad.cleanarch.domain/
├── model/
│   ├── Student.java      ← Entidad: tiene identidad y ciclo de vida
│   ├── Course.java
│   └── Enrollment.java
└── exception/
    ├── StudentNotFoundException.java
    └── CourseFullException.java
```

**Ejemplo en nuestro proyecto:**
> Un `Student` tiene un `Email` que debe ser válido. Esa regla vive en el dominio.
> No es una regla del framework. No es una regla de la base de datos. Es una regla del negocio.

---

### Capa 2: Application (Use Cases)

**¿Qué es?** Orquesta las entidades para cumplir los objetivos del sistema. Cada caso de uso representa una acción que el usuario puede realizar.

**Regla:** Solo conoce el dominio (capa 1). No conoce Spring, HTTP, ni JPA.

```
com.universidad.cleanarch.application/
├── port/
│   ├── input/              ← Lo que el sistema puede hacer (contratos)
│   │   ├── EnrollStudentUseCase.java
│   │   └── RegisterStudentUseCase.java
│   └── output/             ← Lo que el sistema necesita (contratos)
│       ├── StudentRepository.java
│       └── CourseRepository.java
└── service/                ← Implementaciones de los contratos de entrada
    ├── EnrollStudentService.java
    └── RegisterStudentService.java
```

---

### Capa 3: Interface Adapters

**¿Qué es?** Traduce datos entre el formato del exterior (HTTP, SQL) y el formato del dominio/casos de uso.

**Regla:** Conoce el dominio y la aplicación. Traduce, no procesa lógica de negocio.

```
com.universidad.cleanarch.adapter/
├── in/
│   └── web/                ← Adapta HTTP → Use Case
│       ├── StudentController.java
│       └── dto/
│           ├── request/RegisterStudentRequest.java
│           └── response/StudentResponse.java
└── out/
    └── persistence/        ← Adapta Use Case → JPA
        ├── StudentJpaAdapter.java
        └── entity/StudentJpaEntity.java
```

---

### Capa 4: Frameworks & Drivers

**¿Qué es?** Los detalles técnicos: Spring Boot, JPA, H2, HTTP.

**Regla:** Aquí vive la configuración. Las capas internas no saben que existe.

```
com.universidad.cleanarch.infrastructure/
├── config/
│   └── BeanConfiguration.java   ← Inyección de dependencias
└── UniversityApplication.java   ← Punto de entrada Spring Boot
```

---

## La Regla de Dependencia en código

```java
// ✅ CORRECTO: Application conoce Domain (apunta hacia adentro)
import com.universidad.cleanarch.domain.model.Student;

public class EnrollStudentService {
    // ...
}

// ❌ INCORRECTO: Domain conoce Application (apunta hacia afuera)
// Esto viola la Regla de Dependencia
import com.universidad.cleanarch.application.service.EnrollStudentService;

public class Student {
    // Un Student nunca debería saber que existe EnrollStudentService
}
```

---

## El flujo de una solicitud

```
HTTP Request
    │
    ▼
[StudentController]      ← Capa 3: recibe la solicitud HTTP
    │ llama a
    ▼
[EnrollStudentUseCase]   ← Capa 2: ejecuta la lógica de aplicación
    │ usa
    ▼
[Student, Enrollment]    ← Capa 1: aplica reglas de negocio
    │ persiste via
    ▼
[StudentRepository]      ← Puerto (contrato en capa 2)
    │ implementado por
    ▼
[StudentJpaAdapter]      ← Capa 3: traduce a JPA
    │ usa
    ▼
[Spring Data JPA + H2]   ← Capa 4: infraestructura real
```

---

## Siguiente paso

Lee [`03_errores_comunes.md`](03_errores_comunes.md) para conocer las trampas más frecuentes al implementar esta arquitectura.
