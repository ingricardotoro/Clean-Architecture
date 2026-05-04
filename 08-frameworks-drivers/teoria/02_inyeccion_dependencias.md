# Inyección de Dependencias en Clean Architecture

## El rol de la IoC en conectar las capas

La Inyección de Dependencias (DI) es el mecanismo que conecta las capas sin que ellas se conozcan entre sí. El contenedor IoC (Spring en nuestro caso) es el "ensamblador" que une todo.

---

## El grafo de dependencias

```
UniversityApplication (Spring Boot)
    │ crea y conecta
    ▼
BeanConfiguration
    │ instancia y conecta
    ├──► RegisterStudentService   ← usa → StudentRepository (interfaz)
    │                                          │ implementado por
    │                                          ▼
    │                               StudentJpaAdapter
    │                                          │ usa
    │                                          ▼
    │                               SpringDataStudentRepository
    │
    └──► StudentController        ← usa → RegisterStudentUseCase (interfaz)
                                               │ implementado por
                                               ▼
                                       RegisterStudentService
```

---

## ¿Por qué inyección por constructor?

Spring soporta tres tipos de inyección:

```java
// ❌ Inyección por campo — dificulta el testing
@Service
public class RegisterStudentService {
    @Autowired
    private StudentRepository repo; // No puedes pasarlo en tests directamente
}

// ❌ Inyección por setter — el objeto puede estar en estado inválido
@Service
public class RegisterStudentService {
    private StudentRepository repo;
    @Autowired
    public void setRepo(StudentRepository repo) { this.repo = repo; }
}

// ✅ Inyección por constructor — el objeto siempre está completo
public class RegisterStudentService {
    private final StudentRepository repo; // final: inmutable

    public RegisterStudentService(StudentRepository repo) {
        this.repo = Objects.requireNonNull(repo);
    }
    // En tests: new RegisterStudentService(mockRepo) — sin Spring
}
```

La inyección por constructor garantiza que:
- El objeto siempre es válido (no hay estado inválido post-construcción)
- Los tests pueden construir el objeto directamente
- Las dependencias son visibles y explícitas

---

## ¿Qué inyectamos y qué no?

| Clase | ¿Tiene @Service/@Component? | ¿Cómo se inyecta? |
|---|---|---|
| `RegisterStudentService` | NO | Mediante `@Bean` en BeanConfiguration |
| `StudentJpaAdapter` | `@Component` | Spring lo detecta automáticamente |
| `StudentController` | `@RestController` | Spring lo detecta automáticamente |
| `BeanConfiguration` | `@Configuration` | Spring la detecta automáticamente |
