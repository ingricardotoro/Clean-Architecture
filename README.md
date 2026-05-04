# Universidad :: Clean Architecture en Java 21

Proyecto educativo universitario sobre **Clean Architecture** (Arquitectura Limpia), basado en los principios de Robert C. Martin (Uncle Bob).

El aprendizaje se articula alrededor de un proyecto real: **UniversityMS** — un sistema de gestión universitaria con API REST funcional.

---

## Estructura del proyecto

```
uni-clean-arch/
│
├── 01-introduccion/           ¿Qué es Clean Architecture? El caos vs el orden.
├── 02-solid/                  Los 5 principios SOLID: fundamento de todo.
├── 03-capas-dependencias/     Las capas concéntricas y la Regla de Dependencia.
├── 04-dominio-entidades/      El corazón del sistema: entidades y reglas de negocio.
├── 05-casos-de-uso/           La lógica de la aplicación: qué puede hacer el sistema.
├── 06-puertos-adaptadores/    Los contratos entre capas: Puertos e interfaces.
├── 07-adaptadores-interfaz/   Cómo el mundo exterior habla con el sistema.
├── 08-frameworks-drivers/     Spring Boot, JPA como detalles de infraestructura.
├── 09-testing/                Cómo testear cada capa de forma independiente.
└── 10-proyecto-integrado/     UniversityMS: todo junto, funcionando.
```

---

## Cómo navegar cada módulo

Cada módulo tiene la misma estructura:

```
XX-nombre-modulo/
├── teoria/          📖 Explicaciones, diagramas y errores comunes (Markdown)
├── src/             💻 Código Java educativo con comentarios explicativos
└── LEEME.md         🗺️  Guía de estudio del módulo: qué leer primero
```

**Flujo recomendado:** `teoria/` → `LEEME.md` → `src/`

---

## Proyecto central: UniversityMS

Sistema de gestión universitaria con las siguientes entidades:

| Entidad | Descripción |
|---|---|
| `Student` | Estudiante matriculado en la universidad |
| `Course` | Materia o asignatura ofrecida |
| `Professor` | Docente que dicta un curso |
| `Enrollment` | Inscripción de un estudiante en un curso |

### API REST disponible (módulo 10)

| Método | Endpoint | Descripción |
|---|---|---|
| `POST` | `/api/students` | Registrar un estudiante |
| `GET` | `/api/students/{id}` | Consultar un estudiante |
| `GET` | `/api/students` | Listar todos los estudiantes |
| `POST` | `/api/courses` | Crear un curso |
| `GET` | `/api/courses` | Listar todos los cursos |
| `POST` | `/api/enrollments` | Inscribir un estudiante en un curso |
| `GET` | `/api/enrollments/student/{studentId}` | Cursos de un estudiante |

Acceder a la documentación interactiva: `http://localhost:8080/swagger-ui.html`

---

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Lenguaje | Java 21 (records, sealed classes, pattern matching) |
| Framework | Spring Boot 3.2.x |
| Persistencia | Spring Data JPA + H2 (base de datos en memoria) |
| Testing | JUnit 5 + Mockito + AssertJ |
| Build | Maven 3.x (multi-módulo) |
| Documentación API | SpringDoc OpenAPI (Swagger UI) |

---

## Cómo ejecutar el proyecto integrado

```bash
# Compilar todos los módulos
mvn clean install

# Ejecutar el proyecto integrado (módulo 10)
cd 10-proyecto-integrado
mvn spring-boot:run
```

La API estará disponible en `http://localhost:8080`.

---

## Prerrequisitos

- Java 21+
- Maven 3.8+
- IDE con soporte Java (IntelliJ IDEA, Eclipse, VS Code + Java Extension Pack)

---

## Ruta de aprendizaje sugerida

```
Semana 1: Módulos 01, 02, 03  (Fundamentos)
Semana 2: Módulos 04, 05, 06  (Las capas internas)
Semana 3: Módulos 07, 08      (Las capas externas)
Semana 4: Módulos 09, 10      (Testing + Proyecto final)
```

---

> "La arquitectura de software es la forma que le damos a un sistema para que los programadores puedan trabajar en él fácilmente."
> — Robert C. Martin, *Clean Architecture*
