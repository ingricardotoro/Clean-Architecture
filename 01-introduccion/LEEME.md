# Módulo 01 — Introducción a Clean Architecture

## ¿Qué vas a aprender?

Al finalizar este módulo entenderás:
- Qué problema resuelve Clean Architecture
- Por qué el código "que funciona" no es suficiente
- La diferencia entre un sistema difícil y uno fácil de cambiar
- La estructura básica de capas y cómo se relacionan

---

## Ruta de estudio

### Paso 1 — Lee la teoría (en orden)
1. [`teoria/01_que_es_clean_architecture.md`](teoria/01_que_es_clean_architecture.md) — El problema que resuelve
2. [`teoria/02_diagrama_capas.md`](teoria/02_diagrama_capas.md) — El diagrama de los círculos
3. [`teoria/03_errores_comunes.md`](teoria/03_errores_comunes.md) — Qué NO hacer

### Paso 2 — Estudia el código

Abre los dos paquetes y compáralos lado a lado:

```
src/main/java/com/universidad/cleanarch/m01/
│
├── caos/           ← El "antes": código sin estructura
│   └── StudentGodService.java
│
└── orden/          ← El "después": misma funcionalidad, bien organizada
    ├── domain/
    │   └── Student.java
    ├── application/
    │   ├── GetStudentUseCase.java
    │   └── GetStudentService.java
    └── adapter/
        └── StudentConsoleAdapter.java
```

### Paso 3 — Reflexiona

Después de leer ambos paquetes, responde:

1. ¿Cuántas "razones para cambiar" tiene `StudentGodService`?
2. ¿Qué necesitarías modificar en `StudentGodService` si cambias la base de datos?
3. ¿Cuántas clases cambiarían en `orden/` si cambias la base de datos?

---

## Concepto clave del módulo

> Un sistema bien arquitecturado **retrasa** las decisiones de infraestructura
> y mantiene las reglas de negocio independientes de los detalles técnicos.

---

## Siguiente módulo

Antes de entender las capas en profundidad, necesitas dominar los principios que las sostienen: ve al [Módulo 02 — SOLID](../02-solid/LEEME.md).
