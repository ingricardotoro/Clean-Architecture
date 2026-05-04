# Módulo 05 — Casos de Uso

## ¿Qué vas a aprender?

- Qué es un caso de uso y cómo se diferencia de un "servicio"
- El patrón Command/Query para estructurar los inputs
- Cómo los casos de uso coordinan entidades y puertos
- La diferencia entre puertos de entrada y puertos de salida

---

## Ruta de estudio

### Paso 1 — Lee la teoría
1. [`teoria/01_que_son_los_casos_de_uso.md`](teoria/01_que_son_los_casos_de_uso.md)
2. [`teoria/02_commands_y_queries.md`](teoria/02_commands_y_queries.md)
3. [`teoria/03_puertos_entrada_salida.md`](teoria/03_puertos_entrada_salida.md)

### Paso 2 — Estudia el código

```
src/main/java/com/universidad/cleanarch/m05/
├── domain/
│   ├── Student.java
│   ├── Course.java
│   └── Enrollment.java
├── application/
│   ├── port/
│   │   ├── input/
│   │   │   ├── RegisterStudentUseCase.java    ← Contrato de entrada
│   │   │   ├── EnrollStudentUseCase.java      ← Contrato de entrada
│   │   │   └── GetStudentCoursesUseCase.java  ← Contrato de entrada
│   │   └── output/
│   │       ├── StudentRepository.java         ← Puerto de salida
│   │       ├── CourseRepository.java          ← Puerto de salida
│   │       └── EnrollmentRepository.java      ← Puerto de salida
│   ├── command/
│   │   ├── RegisterStudentCommand.java        ← Input del Use Case
│   │   └── EnrollStudentCommand.java          ← Input del Use Case
│   └── service/
│       ├── RegisterStudentService.java        ← Implementación
│       └── EnrollStudentService.java          ← Implementación
```

---

## Concepto clave

Un caso de uso responde la pregunta: **"¿Qué puede hacer el usuario con el sistema?"**

No es un "StudentService" con 20 métodos. Es una clase con UN método: `execute()`.

```java
public interface EnrollStudentUseCase {
    Enrollment execute(EnrollStudentCommand command);
}
```

---

## Siguiente módulo

[Módulo 06 — Puertos y Adaptadores](../06-puertos-adaptadores/LEEME.md)
