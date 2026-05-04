# Módulo 06 — Puertos y Adaptadores (Arquitectura Hexagonal)

## ¿Qué vas a aprender?

- La relación entre Clean Architecture y la Arquitectura Hexagonal
- Qué son los adaptadores primarios (driving) y secundarios (driven)
- Cómo los adaptadores son intercambiables sin tocar la aplicación
- El patrón Mapper para traducir entre capas

---

## Ruta de estudio

### Paso 1 — Lee la teoría
1. [`teoria/01_hexagonal_vs_clean.md`](teoria/01_hexagonal_vs_clean.md)
2. [`teoria/02_adaptadores_primarios_secundarios.md`](teoria/02_adaptadores_primarios_secundarios.md)
3. [`teoria/03_mappers.md`](teoria/03_mappers.md)

### Paso 2 — Estudia el código

```
src/main/java/com/universidad/cleanarch/m06/
├── domain/
├── application/port/input/
├── application/port/output/
├── application/service/
└── adapter/
    ├── in/           ← Adaptadores primarios (DRIVING)
    │   ├── web/      ← Adaptador REST
    │   └── console/  ← Adaptador de consola (mismo use case, distinto canal)
    └── out/          ← Adaptadores secundarios (DRIVEN)
        ├── memory/   ← Adaptador en memoria
        └── fake/     ← Adaptador fake para demos
```

**El punto central de este módulo**: el mismo `GetStudentService`
funciona con el adaptador web Y el de consola, sin modificar nada.

---

## Siguiente módulo

[Módulo 07 — Adaptadores de Interfaz](../07-adaptadores-interfaz/LEEME.md)
