# Cruzando los Límites entre Capas

## El problema: ¿cómo pasan los datos entre capas?

Si la capa de Aplicación no puede conocer la capa de Adaptadores, ¿cómo le pasa datos?
Si el Dominio no puede conocer la Aplicación, ¿cómo usa los resultados?

La respuesta: los datos siempre fluyen hacia adentro, y siempre en forma de **objetos simples** definidos por la capa que los recibe.

---

## Flujo de una solicitud HTTP

```
1. HTTP Request llega al Controller (Adapter In)
   └── El controller convierte: JSON → Command (objeto de aplicación)

2. Command entra al Use Case (Application)
   └── El use case opera con Domain Entities
   └── Llama al puerto de salida (interfaz en Application)

3. Puerto de salida es implementado por el JPA Adapter (Adapter Out)
   └── El adapter traduce: Domain Entity ↔ JPA Entity

4. Resultado sube de vuelta:
   Domain Entity → Use Case → Controller → Response DTO → JSON
```

---

## Los objetos en cada frontera

### Frontera HTTP → Application

```java
// Lo que viene de HTTP (definido en Adapter)
public record RegisterStudentRequest(String name, String email) {}

// Lo que necesita el Use Case (definido en Application)
public record RegisterStudentCommand(String name, String email) {}

// El Controller traduce entre ambos
RegisterStudentCommand command = new RegisterStudentCommand(
    request.name(),
    request.email()
);
```

### Frontera Application → Persistence

```java
// Lo que maneja el Use Case (Domain Entity)
Student student = new Student(null, "Ana", "ana@uni.edu", 3.8);

// Lo que almacena JPA (JPA Entity - definido en Adapter)
StudentJpaEntity entity = new StudentJpaEntity();
entity.setName(student.name());
// ...

// El Adapter traduce en ambas direcciones
```

---

## ¿Por qué no pasar la entidad JPA directamente?

```java
// ❌ INCORRECTO: El use case retorna una entidad JPA
public StudentJpaEntity register(String name, String email) {
    StudentJpaEntity entity = new StudentJpaEntity(name, email);
    return jpaRepo.save(entity);
    // Ahora el Controller depende de JPA para mostrar datos
    // Si cambias de JPA, cambias el controller
}

// ✅ CORRECTO: El use case retorna una entidad de Dominio
public Student register(String name, String email) {
    Student student = new Student(null, name, email, 0.0);
    return studentRepository.save(student); // studentRepository es una interfaz
    // El Controller solo conoce Student (Dominio puro)
}
```

---

## Resumen: objetos por capa

| Capa | Tipo de objeto | Ejemplo |
|---|---|---|
| Domain | Entities, Value Objects | `Student`, `Email` |
| Application | Commands, Queries, Ports | `EnrollStudentCommand`, `StudentRepository` |
| Adapter In | Request/Response DTOs | `RegisterStudentRequest`, `StudentResponse` |
| Adapter Out | JPA Entities, Mappers | `StudentJpaEntity`, `StudentMapper` |
| Infrastructure | Config, @Beans | `BeanConfiguration` |

Cada capa tiene sus propios objetos. Las fronteras son cruzadas por objetos **simples** (sin lógica de negocio ni dependencias de framework).
