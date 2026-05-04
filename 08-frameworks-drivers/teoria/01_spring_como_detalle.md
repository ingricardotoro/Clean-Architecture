# Spring Boot como Detalle de Infraestructura

## El malentendido más común

Muchos desarrolladores construyen sus aplicaciones "sobre Spring". Piensan el sistema como "una aplicación Spring que tiene algo de lógica de negocio".

Clean Architecture invierte esa perspectiva: el sistema es **la lógica de negocio**, y Spring es un detalle de cómo se expone y ejecuta esa lógica.

---

## La prueba del "framework swap"

Si tu sistema está bien arquitecturado, deberías poder cambiar de Spring Boot a Quarkus (o cualquier otro framework) modificando solo la capa de infraestructura:

| Qué cambiaría | Qué NO cambiaría |
|---|---|
| `@SpringBootApplication` | Todas las entidades de dominio |
| `@RestController` | Todos los casos de uso |
| `@Entity` / `@Repository` | Los puertos de entrada y salida |
| `BeanConfiguration.java` | La lógica de negocio |
| `application.yml` | Los tests de dominio y aplicación |

Si esta separación no es posible en tu proyecto, Spring está en el lugar equivocado.

---

## El síntoma: @Service en los casos de uso

```java
// ❌ Un caso de uso que sabe que existe Spring
@Service  // ← Spring penetró en la capa de aplicación
public class RegisterStudentService implements RegisterStudentUseCase {
    // ...
}

// PROBLEMA:
// - No puedes testear este servicio sin Spring
// - El servicio está acoplado a Spring (violación de la Regla de Dependencia)
// - Si cambias de Spring, tocas la lógica de aplicación
```

```java
// ✅ Un caso de uso que no sabe que existe Spring
public class RegisterStudentService implements RegisterStudentUseCase {
    // Sin imports de Spring
    // Testeable con new RegisterStudentService(mockRepo)
}

// Spring se entera de su existencia solo en BeanConfiguration (capa externa)
@Bean
public RegisterStudentUseCase registerStudentUseCase(StudentRepository repo) {
    return new RegisterStudentService(repo);
}
```

---

## Comparación: @Component vs @Bean

| Técnica | Dónde vive la anotación | Acoplamiento |
|---|---|---|
| `@Service` en la clase | En la clase de negocio | La clase de negocio depende de Spring |
| `@Bean` en configuración | En la clase de config | Solo la config depende de Spring |

Preferimos `@Bean` en `BeanConfiguration` para las clases de dominio/aplicación.
Los Controllers y Adapters JPA sí pueden tener `@RestController` y `@Repository` (ya están en la capa de infraestructura/adaptadores).
