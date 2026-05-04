# El Adaptador JPA (Adaptador Secundario)

## El rol del JPA Adapter

El JPA Adapter es un **adaptador secundario** que implementa los puertos de salida usando Spring Data JPA. Su responsabilidad es traducir entre el mundo del dominio y el mundo de JPA.

---

## La estructura del JPA Adapter

```
adapter/out/persistence/
├── StudentJpaAdapter.java     ← Implementa StudentRepository (del application)
├── StudentMapper.java         ← Traduce Student ↔ StudentJpaEntity
├── entity/
│   └── StudentJpaEntity.java  ← La entidad JPA (con @Entity, @Id, etc.)
└── repository/
    └── SpringDataStudentRepo.java ← La interfaz de Spring Data (extends JpaRepository)
```

---

## La entidad JPA: separada de la entidad de dominio

```java
// La entidad JPA tiene todas las anotaciones de persistencia
// Vive en adapter/out/persistence/entity/
@Entity
@Table(name = "students")
public class StudentJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    // getters y setters requeridos por JPA
}

// La entidad de dominio: Java puro, sin anotaciones
// Vive en domain/model/
public record Student(Long id, String name, String email) {}
```

---

## El Mapper: el puente entre los dos mundos

```java
public class StudentMapper {

    public Student toDomain(StudentJpaEntity entity) {
        return new Student(entity.getId(), entity.getName(), entity.getEmail());
    }

    public StudentJpaEntity toJpa(Student student) {
        StudentJpaEntity entity = new StudentJpaEntity();
        entity.setId(student.id());
        entity.setName(student.name());
        entity.setEmail(student.email());
        return entity;
    }
}
```

---

## El Adapter: conecta todo

```java
// Implementa la interfaz del puerto de salida (que está en Application)
public class StudentJpaAdapter implements StudentRepository {

    private final SpringDataStudentRepo jpaRepo;
    private final StudentMapper mapper;

    @Override
    public Optional<Student> findById(Long id) {
        return jpaRepo.findById(id)           // JPA retorna Optional<StudentJpaEntity>
                      .map(mapper::toDomain); // Convertimos a entidad de dominio
    }

    @Override
    public Student save(Student student) {
        StudentJpaEntity entity = mapper.toJpa(student);
        StudentJpaEntity saved  = jpaRepo.save(entity);
        return mapper.toDomain(saved);
    }
}
```

---

## El flujo completo de persistencia

```
[Use Case]
    │
    │ llama a StudentRepository.save(student)   ← Puerto (interfaz)
    ▼
[StudentJpaAdapter.save(student)]               ← Implementación
    │
    │ 1. mapper.toJpa(student) → StudentJpaEntity
    │ 2. jpaRepo.save(entity)  → StudentJpaEntity (con ID asignado)
    │ 3. mapper.toDomain(saved) → Student
    │
    └── retorna Student al Use Case
```

El Use Case recibe el `Student` de dominio. Nunca vio `StudentJpaEntity`.
