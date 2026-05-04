# Módulo 02 — Principios SOLID

## ¿Por qué SOLID antes de Clean Architecture?

Clean Architecture no es una idea aislada. Es la consecuencia natural de aplicar correctamente los principios SOLID. Si no entiendes SOLID, la arquitectura limpia se convierte en un conjunto de carpetas vacías sin significado.

Los principios SOLID son el **lenguaje** de la arquitectura limpia.

---

## Ruta de estudio

### Paso 1 — Lee la teoría (un principio a la vez)

| Principio | Archivo | Pregunta clave |
|---|---|---|
| **S** — Single Responsibility | [`teoria/01_srp.md`](teoria/01_srp.md) | ¿Cuántas razones para cambiar tiene esta clase? |
| **O** — Open/Closed | [`teoria/02_ocp.md`](teoria/02_ocp.md) | ¿Puedo extender sin modificar? |
| **L** — Liskov Substitution | [`teoria/03_lsp.md`](teoria/03_lsp.md) | ¿Puedo sustituir sin sorpresas? |
| **I** — Interface Segregation | [`teoria/04_isp.md`](teoria/04_isp.md) | ¿Tengo métodos que no uso? |
| **D** — Dependency Inversion | [`teoria/05_dip.md`](teoria/05_dip.md) | ¿Dependo de abstracciones o de concretos? |

### Paso 2 — Estudia el código por pares

Cada principio tiene dos versiones en paralelo:

```
src/main/java/com/universidad/cleanarch/m02/
│
├── srp/
│   ├── violation/    ← Código que VIOLA el principio
│   └── correcto/     ← Código que APLICA el principio
│
├── ocp/ ...
├── lsp/ ...
├── isp/ ...
└── dip/ ...
```

**Metodología:** Lee primero `violation/`, identifica el problema, luego lee `correcto/` y verifica que lo resuelve.

### Paso 3 — Tests

```
src/test/java/com/universidad/cleanarch/m02/
```

Los tests demuestran que la versión correcta es testeable y la versión con violación a menudo no lo es.

---

## Conexión con Clean Architecture

| Principio SOLID | ¿Dónde aparece en Clean Architecture? |
|---|---|
| SRP | Cada capa tiene una sola responsabilidad |
| OCP | Los Use Cases se extienden con nuevas implementaciones, no se modifican |
| LSP | Los adaptadores son intercambiables si respetan el contrato del puerto |
| ISP | Los puertos son interfaces específicas, no "super-interfaces" |
| DIP | Las capas internas dependen de abstracciones definidas por ellas mismas |

---

## Siguiente módulo

Con SOLID claro, ve al [Módulo 03 — Capas y Dependencias](../03-capas-dependencias/LEEME.md).
