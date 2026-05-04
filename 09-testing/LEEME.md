# Módulo 09 — Testing por Capas

## ¿Qué vas a aprender?

- La pirámide de tests y por qué importa
- Cómo testear el dominio: rápido, sin mocks, sin framework
- Cómo testear los casos de uso: con mocks de los puertos de salida
- Cómo testear los adaptadores: con un contexto mínimo de Spring

---

## Ruta de estudio

### Paso 1 — Lee la teoría
1. [`teoria/01_piramide_de_tests.md`](teoria/01_piramide_de_tests.md)
2. [`teoria/02_testear_el_dominio.md`](teoria/02_testear_el_dominio.md)
3. [`teoria/03_testear_casos_de_uso.md`](teoria/03_testear_casos_de_uso.md)

### Paso 2 — Estudia los tests

```
src/test/java/com/universidad/cleanarch/m09/
├── domain/
│   ├── StudentTest.java          ← Tests de entidad (sin framework)
│   ├── CourseTest.java
│   └── EnrollmentTest.java
├── application/
│   ├── RegisterStudentServiceTest.java  ← Tests de use case (con Mockito)
│   └── EnrollStudentServiceTest.java
└── adapter/
    └── StudentJpaAdapterTest.java       ← Tests de adaptador (con @DataJpaTest)
```

---

## Concepto clave: la ventaja de Clean Architecture en tests

Con Clean Architecture, los tests de dominio y aplicación son:
- **Rápidos**: sin Spring, sin BD, sin red
- **Deterministas**: sin efectos secundarios externos
- **Simples**: pocas dependencias = pocos mocks

Solo los tests de adaptadores necesitan infraestructura.

---

## Siguiente módulo

[Módulo 10 — Proyecto Integrado](../10-proyecto-integrado/LEEME.md)
