# Módulo 10 — UniversityMS: Proyecto Integrado

## ¿Qué es este módulo?

Este es el proyecto completo y funcional. Aplica todo lo aprendido en los módulos anteriores: dominio, casos de uso, puertos, adaptadores, configuración y testing.

Es una API REST con Spring Boot 3 que gestiona estudiantes, cursos, profesores e inscripciones de una universidad.

---

## Cómo ejecutar

```bash
cd 10-proyecto-integrado
mvn spring-boot:run
```

- API REST: `http://localhost:8080/api`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Consola H2: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:universitydb`)

---

## Estructura del proyecto

```
src/main/java/com/universidad/cleanarch/
│
├── domain/                              ← CAPA 1: El núcleo del sistema
│   ├── model/
│   │   ├── Student.java                 ← Entidad
│   │   ├── Course.java                  ← Entidad
│   │   ├── Professor.java               ← Entidad
│   │   └── Enrollment.java              ← Entidad de relación
│   └── exception/
│       ├── StudentNotFoundException.java
│       ├── CourseNotFoundException.java
│       ├── CourseFullException.java
│       └── AlreadyEnrolledException.java
│
├── application/                         ← CAPA 2: Lógica de la aplicación
│   ├── port/
│   │   ├── input/                       ← Contratos de entrada (Use Cases)
│   │   │   ├── RegisterStudentUseCase.java
│   │   │   ├── GetStudentUseCase.java
│   │   │   ├── GetAllStudentsUseCase.java
│   │   │   ├── CreateCourseUseCase.java
│   │   │   ├── GetAllCoursesUseCase.java
│   │   │   ├── EnrollStudentUseCase.java
│   │   │   └── GetStudentEnrollmentsUseCase.java
│   │   └── output/                      ← Contratos de salida (Repositorios)
│   │       ├── StudentRepository.java
│   │       ├── CourseRepository.java
│   │       └── EnrollmentRepository.java
│   ├── command/
│   │   ├── RegisterStudentCommand.java
│   │   ├── CreateCourseCommand.java
│   │   └── EnrollStudentCommand.java
│   └── service/                         ← Implementaciones
│       ├── RegisterStudentService.java
│       ├── GetStudentService.java
│       ├── GetAllStudentsService.java
│       ├── CreateCourseService.java
│       ├── GetAllCoursesService.java
│       ├── EnrollStudentService.java
│       └── GetStudentEnrollmentsService.java
│
├── adapter/                             ← CAPA 3: Adaptadores
│   ├── in/web/                          ← Adaptadores primarios (REST)
│   │   ├── StudentController.java
│   │   ├── CourseController.java
│   │   ├── EnrollmentController.java
│   │   ├── GlobalExceptionHandler.java
│   │   └── dto/
│   │       ├── request/
│   │       │   ├── RegisterStudentRequest.java
│   │       │   ├── CreateCourseRequest.java
│   │       │   └── EnrollStudentRequest.java
│   │       └── response/
│   │           ├── StudentResponse.java
│   │           ├── CourseResponse.java
│   │           └── EnrollmentResponse.java
│   └── out/persistence/                 ← Adaptadores secundarios (JPA)
│       ├── StudentJpaAdapter.java
│       ├── CourseJpaAdapter.java
│       ├── EnrollmentJpaAdapter.java
│       ├── mapper/
│       │   ├── StudentMapper.java
│       │   ├── CourseMapper.java
│       │   └── EnrollmentMapper.java
│       ├── entity/
│       │   ├── StudentJpaEntity.java
│       │   ├── CourseJpaEntity.java
│       │   └── EnrollmentJpaEntity.java
│       └── repository/
│           ├── SpringDataStudentRepository.java
│           ├── SpringDataCourseRepository.java
│           └── SpringDataEnrollmentRepository.java
│
└── infrastructure/                      ← CAPA 4: Frameworks y Drivers
    ├── config/
    │   ├── BeanConfiguration.java       ← Conecta los beans
    │   └── OpenApiConfiguration.java    ← Configura Swagger
    └── UniversityApplication.java       ← @SpringBootApplication
```

---

## API disponible

### Estudiantes
| Método | URL | Descripción |
|---|---|---|
| `POST` | `/api/students` | Registrar estudiante |
| `GET` | `/api/students/{id}` | Obtener por ID |
| `GET` | `/api/students` | Listar todos |

### Cursos
| Método | URL | Descripción |
|---|---|---|
| `POST` | `/api/courses` | Crear curso |
| `GET` | `/api/courses` | Listar todos |

### Inscripciones
| Método | URL | Descripción |
|---|---|---|
| `POST` | `/api/enrollments` | Inscribir estudiante en curso |
| `GET` | `/api/enrollments/student/{id}` | Inscripciones de un estudiante |
