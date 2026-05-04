# Módulo 08 — Frameworks y Drivers

## ¿Qué vas a aprender?

- Por qué Spring Boot es un "detalle" de infraestructura, no el centro del sistema
- Cómo configurar la inyección de dependencias para respetar la arquitectura
- Por qué NO usar @Service/@Component en los casos de uso
- La configuración de Spring Boot como la "capa más externa"

---

## Ruta de estudio

### Paso 1 — Lee la teoría
1. [`teoria/01_spring_como_detalle.md`](teoria/01_spring_como_detalle.md)
2. [`teoria/02_inyeccion_dependencias.md`](teoria/02_inyeccion_dependencias.md)
3. [`teoria/03_configuracion_spring.md`](teoria/03_configuracion_spring.md)

### Paso 2 — Estudia el código

La clave está en `BeanConfiguration.java`:

```java
@Configuration
public class BeanConfiguration {

    // Spring crea los beans aquí, NO en las clases de dominio/aplicación
    @Bean
    public RegisterStudentUseCase registerStudentUseCase(StudentRepository repo) {
        return new RegisterStudentService(repo);
        // RegisterStudentService no tiene @Service
        // Spring no sabe que existe RegisterStudentService... solo conoce la interfaz
    }

    @Bean
    public StudentRepository studentRepository(StudentJpaAdapter adapter) {
        return adapter;
    }
}
```

---

## El punto central

Sin `@Service` en los casos de uso:
- Los casos de uso no saben que existe Spring
- Puedes crear instancias sin Spring (en tests)
- Si cambias de Spring a Quarkus, solo cambias `BeanConfiguration.java`

---

## Siguiente módulo

[Módulo 09 — Testing por Capas](../09-testing/LEEME.md)
