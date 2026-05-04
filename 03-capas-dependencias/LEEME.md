# Módulo 03 — Capas y Regla de Dependencia

## ¿Qué vas a aprender?

- Qué contiene exactamente cada capa del diagrama concéntrico
- La Regla de Dependencia: por qué las dependencias solo pueden apuntar hacia adentro
- Cómo cruzar los límites entre capas sin violar las reglas
- Qué ocurre cuando se viola esta regla

---

## Ruta de estudio

### Paso 1 — Lee la teoría
1. [`teoria/01_capas.md`](teoria/01_capas.md) — Qué va en cada capa
2. [`teoria/02_dependency_rule.md`](teoria/02_dependency_rule.md) — La regla fundamental
3. [`teoria/03_cruzando_fronteras.md`](teoria/03_cruzando_fronteras.md) — Cómo fluyen los datos entre capas

### Paso 2 — Estudia el código

```
src/main/java/com/universidad/cleanarch/m03/
│
├── violation/          ← Viola la Regla de Dependencia
│   └── CourseUseCase.java    (importa de infraestructura → ERROR)
│
└── correcto/
    ├── domain/         ← Capa 1: sin imports externos
    │   └── Course.java
    ├── application/    ← Capa 2: solo conoce domain
    │   ├── CourseRepository.java
    │   └── GetCoursesService.java
    └── adapter/        ← Capa 3: conoce application y domain
        └── CourseJpaAdapter.java
```

---

## Concepto clave: la dirección de las dependencias

```
domain ←── application ←── adapter ←── infrastructure

El dominio NO sabe que existe application.
application NO sabe que existe adapter.
adapter NO sabe que existe infrastructure directamente.
```

Si en algún import ves que una capa interna importa de una externa → VIOLACIÓN.

---

## Siguiente módulo

[Módulo 04 — Dominio y Entidades](../04-dominio-entidades/LEEME.md)
