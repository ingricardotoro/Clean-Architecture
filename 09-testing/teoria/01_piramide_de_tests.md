# La Pirámide de Tests

## El modelo

```
            /\
           /  \
          / E2E\         ← Pocos, lentos, costosos
         /──────\           (testean el sistema completo)
        /        \
       / Integra- \      ← Medianos, moderadamente lentos
      / ción       \        (testean la interacción entre componentes)
     /──────────────\
    /                \
   /   Unitarios      \  ← Muchos, rápidos, baratos
  /────────────────────\   (testean una unidad aislada)
```

La base es amplia (muchos tests unitarios) y la cima es estrecha (pocos tests E2E).

---

## ¿Por qué Clean Architecture mejora la pirámide?

### Sin Clean Architecture

```
           /\
          /  \
         / E2E\    ← Necesitas muchos porque la lógica
        /──────\      no se puede testear sin el stack completo
       /        \
      / Integración\
     /──────────────\
    /                \   ← Pocos unitarios posibles porque
   /   Unitarios      \     todo está acoplado a Spring/JPA
  /────────────────────\
```

### Con Clean Architecture

```
           /\
          /  \
         / E2E\    ← Menos necesarios: la lógica está cubierta por unitarios
        /──────\
       /        \
      / Integración\  ← Solo para los adaptadores JPA
     /──────────────\
    /                \
   /   Unitarios      \  ← MUCHOS: Dominio + Casos de Uso sin framework
  /────────────────────\
```

---

## Tests por capa

### Dominio — Tests Unitarios Puros

```java
// Sin @ExtendWith, sin Mockito, sin Spring
// Solo new + assert
class StudentTest {
    @Test
    void student_with_gpa_below_3_is_at_risk() {
        Student student = new Student(1L, "Ana", "ana@uni.edu");
        Student withLowGpa = student.withGpa(new GradePoint(2.5));
        assertThat(withLowGpa.isAtRisk()).isTrue();
    }
}
```

### Casos de Uso — Tests Unitarios con Mockito

```java
@ExtendWith(MockitoExtension.class)
class RegisterStudentServiceTest {

    @Mock StudentRepository studentRepository;
    @InjectMocks RegisterStudentService service;

    @Test
    void register_fails_when_email_already_exists() {
        // given
        when(studentRepository.existsByEmail("ana@uni.edu")).thenReturn(true);

        // when / then
        assertThatThrownBy(() ->
            service.execute(new RegisterStudentCommand("Ana", "ana@uni.edu"))
        ).isInstanceOf(IllegalStateException.class);
    }
}
```

### Adaptadores JPA — Tests de Integración

```java
@DataJpaTest
class StudentJpaAdapterTest {
    // Spring levanta solo el contexto JPA (sin controllers, sin servicios)
    // Usa H2 en memoria automáticamente
}
```

---

## La clave: velocidad de feedback

| Tipo | Tiempo típico | ¿Necesita Spring? |
|---|---|---|
| Test de dominio | < 5ms | No |
| Test de caso de uso | < 10ms | No |
| Test de adaptador (@DataJpaTest) | ~2 seg | Solo contexto JPA |
| Test E2E (@SpringBootTest) | ~10 seg | Sí, completo |

Un suite de 200 tests unitarios se ejecuta en < 2 segundos. Eso cambia el flujo de desarrollo.
