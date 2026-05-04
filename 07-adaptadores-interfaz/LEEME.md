# Módulo 07 — Adaptadores de Interfaz

## ¿Qué vas a aprender?

- Cómo implementar un Controller REST que sigue Clean Architecture
- Cómo implementar un JPA Adapter (adaptador secundario)
- El manejo de errores en la capa de adaptadores
- Cómo estructurar los DTOs de request y response

---

## Ruta de estudio

### Paso 1 — Lee la teoría
1. [`teoria/01_controllers.md`](teoria/01_controllers.md) — El controller como adaptador
2. [`teoria/02_jpa_adapter.md`](teoria/02_jpa_adapter.md) — El adaptador de persistencia
3. [`teoria/03_manejo_errores.md`](teoria/03_manejo_errores.md) — Traducir excepciones de dominio a HTTP

### Paso 2 — Estudia el código

```
src/main/java/com/universidad/cleanarch/m07/
├── domain/
│   └── Student.java
├── application/
│   ├── port/input/GetStudentUseCase.java
│   ├── port/output/StudentRepository.java
│   └── service/GetStudentService.java
└── adapter/
    ├── in/web/
    │   ├── StudentController.java      ← Adaptador primario
    │   ├── dto/StudentResponse.java    ← DTO de salida
    │   └── GlobalExceptionHandler.java ← Manejo de errores HTTP
    └── out/persistence/
        ├── StudentJpaAdapter.java      ← Adaptador secundario
        ├── StudentMapper.java          ← Traductor dominio ↔ JPA
        └── entity/StudentJpaEntity.java
```

---

## Siguiente módulo

[Módulo 08 — Frameworks y Drivers](../08-frameworks-drivers/LEEME.md)
