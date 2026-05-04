# Adaptadores Primarios y Secundarios

## Adaptadores Primarios (Driving Adapters)

Son los que **inician** acciones en la aplicación. "Conducen" el comportamiento del sistema.

- REST Controller (HTTP request → Use Case)
- CLI (comando de consola → Use Case)
- Job batch (evento programado → Use Case)
- Test (test method → Use Case)

```java
// Adaptador primario: REST Controller
// Traduce: HTTP Request → Command → Use Case → HTTP Response
public class StudentController {
    private final RegisterStudentUseCase registerStudentUseCase;

    public StudentResponse register(@RequestBody RegisterStudentRequest req) {
        RegisterStudentCommand command = new RegisterStudentCommand(req.name(), req.email());
        Student student = registerStudentUseCase.execute(command);
        return StudentResponse.from(student);
    }
}

// Adaptador primario: CLI
// Misma funcionalidad, distinto canal
public class StudentCLI {
    private final RegisterStudentUseCase registerStudentUseCase;

    public void register(String name, String email) {
        RegisterStudentCommand command = new RegisterStudentCommand(name, email);
        Student student = registerStudentUseCase.execute(command);
        System.out.println("Estudiante registrado: " + student.name());
    }
}
```

---

## Adaptadores Secundarios (Driven Adapters)

Son los que **responden** a pedidos de la aplicación. La aplicación los "conduce".

- JPA Adapter (Use Case → consulta JPA → devuelve entidad de dominio)
- Email Adapter (Use Case → envía email → confirma envío)
- External API Adapter (Use Case → llama API → devuelve resultado)

```java
// Adaptador secundario: JPA
// Traduce: Dominio → JPA Entity → BD → JPA Entity → Dominio
public class StudentJpaAdapter implements StudentRepository {
    private final SpringDataStudentRepository jpaRepo;
    private final StudentMapper mapper;

    @Override
    public Optional<Student> findById(Long id) {
        return jpaRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public Student save(Student student) {
        StudentJpaEntity entity = mapper.toJpa(student);
        StudentJpaEntity saved = jpaRepo.save(entity);
        return mapper.toDomain(saved);
    }
}
```

---

## Regla de oro

> Un adaptador primario llama a un puerto de entrada.
> Un adaptador secundario implementa un puerto de salida.

Nunca al revés.
