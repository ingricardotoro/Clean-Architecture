# Configuración de Spring Boot

## La clase @Configuration como ensamblador

`BeanConfiguration` es la clase que conecta todas las piezas. Es el único lugar donde se sabe qué implementación concreta se usa para cada puerto.

```java
@Configuration
public class BeanConfiguration {

    // ┌─────────────────────────────────────────────────────────┐
    // │  SECCIÓN 1: Puertos de Salida → Sus Implementaciones    │
    // └─────────────────────────────────────────────────────────┘

    // No es necesario si StudentJpaAdapter tiene @Component
    // Pero así lo hacemos explícito para claridad educativa
    @Bean
    public StudentRepository studentRepository(StudentJpaAdapter adapter) {
        return adapter; // El adaptador JPA implementa el puerto
    }

    @Bean
    public CourseRepository courseRepository(CourseJpaAdapter adapter) {
        return adapter;
    }

    // ┌─────────────────────────────────────────────────────────┐
    // │  SECCIÓN 2: Casos de Uso → Sus Implementaciones         │
    // └─────────────────────────────────────────────────────────┘

    @Bean
    public RegisterStudentUseCase registerStudentUseCase(StudentRepository repo) {
        return new RegisterStudentService(repo);
    }

    @Bean
    public EnrollStudentUseCase enrollStudentUseCase(
            StudentRepository studentRepo,
            CourseRepository courseRepo,
            EnrollmentRepository enrollRepo) {
        return new EnrollStudentService(studentRepo, courseRepo, enrollRepo);
    }

    @Bean
    public GetStudentUseCase getStudentUseCase(StudentRepository repo) {
        return new GetStudentService(repo);
    }
}
```

---

## application.yml: configuración de la infraestructura

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:universitydb
    driver-class-name: org.h2.Driver
    username: sa
    password: ""

  jpa:
    hibernate:
      ddl-auto: create-drop  # En desarrollo: recrea la BD en cada arranque
    show-sql: true           # Para ver las queries generadas
    database-platform: org.hibernate.dialect.H2Dialect

  h2:
    console:
      enabled: true          # Consola web en /h2-console

springdoc:
  swagger-ui:
    path: /swagger-ui.html
```

---

## data.sql: datos de prueba

```sql
-- Se ejecuta automáticamente al arrancar la aplicación
INSERT INTO professors (id, name, email) VALUES (1, 'Dr. García', 'garcia@uni.edu');
INSERT INTO professors (id, name, email) VALUES (2, 'Dra. López', 'lopez@uni.edu');

INSERT INTO courses (id, name, description, max_capacity) VALUES
    (1, 'Arquitectura de Software', 'Diseño de sistemas escalables', 30),
    (2, 'Patrones de Diseño', 'GoF y arquitecturales', 25),
    (3, 'Testing', 'TDD y estrategias de prueba', 20);
```
