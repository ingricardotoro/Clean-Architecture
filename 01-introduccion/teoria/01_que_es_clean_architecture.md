# ¿Qué es Clean Architecture?

## El problema que resuelve

Imagina que construyes un edificio. Si en el año 1 mezclas los caños de agua con el cableado eléctrico porque "así es más rápido", en el año 5 cambiar la instalación eléctrica implica romper paredes enteras.

En software sucede exactamente lo mismo.

**Clean Architecture** es un conjunto de principios que organiza el código de manera que:
- Los cambios en tecnología (base de datos, framework, UI) no contaminen la lógica de negocio
- El sistema sea testeable sin necesidad de levantar toda la infraestructura
- Cada parte del código tenga una razón clara para existir y una sola razón para cambiar

---

## Historia y contexto

Robert C. Martin (conocido como **Uncle Bob**) publicó **Clean Architecture** en 2017, sintetizando décadas de experiencia y varios patrones previos:

| Arquitectura | Autor | Año | Aporte principal |
|---|---|---|---|
| Layered Architecture | — | 1990s | Separar capas horizontales |
| Hexagonal Architecture | Alistair Cockburn | 2005 | Puertos y Adaptadores |
| Onion Architecture | Jeffrey Palermo | 2008 | Dependencias hacia adentro |
| **Clean Architecture** | Robert C. Martin | 2012 | Síntesis de todas las anteriores |

Todas estas arquitecturas comparten la misma idea central: **las reglas de negocio no deben depender de los detalles técnicos**.

---

## El concepto central: la Regla de Dependencia

```
┌──────────────────────────────────────────────┐
│  Frameworks & Drivers (Spring, JPA, HTTP)    │  ← Capa más externa
│  ┌────────────────────────────────────────┐  │
│  │  Interface Adapters (Controllers, JPA) │  │
│  │  ┌──────────────────────────────────┐  │  │
│  │  │  Application (Use Cases)         │  │  │
│  │  │  ┌────────────────────────────┐  │  │  │
│  │  │  │  Domain (Entities)         │  │  │  │  ← Capa más interna
│  │  │  └────────────────────────────┘  │  │  │
│  │  └──────────────────────────────────┘  │  │
│  └────────────────────────────────────────┘  │
└──────────────────────────────────────────────┘

        Las dependencias solo apuntan hacia ADENTRO →
```

**La Regla de Dependencia:** El código de una capa interna NUNCA puede conocer nada sobre una capa externa. Una entidad de dominio no importa ni menciona Spring, JPA, ni HTTP.

---

## ¿Por qué es importante?

### Escenario A: Sin arquitectura

```java
// Esta clase hace TODO. Es un God Object.
public class StudentService {
    // Lógica de negocio mezclada con SQL...
    public Student getStudent(Long id) {
        Connection conn = DriverManager.getConnection("jdbc:mysql://...");
        // Si mañana cambias a PostgreSQL, cambias ESTA clase.
        // Si mañana cambias la regla de negocio, cambias ESTA clase.
        // Si el framework cambia, cambias ESTA clase.
        // Todo tiene una razón para cambiar. Es frágil.
    }
}
```

### Escenario B: Con Clean Architecture

```java
// Solo conoce al dominio. No sabe nada de SQL ni de HTTP.
public class GetStudentService implements GetStudentUseCase {
    private final StudentRepository repository; // ← Una interfaz, no una implementación

    public Student execute(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(id));
    }
}
// Si cambias de MySQL a PostgreSQL: cambias SOLO el adaptador de persistencia.
// La lógica de negocio no se toca.
```

---

## Analogía: el contrato del arquitecto

Un **arquitecto de software** diseña los planos del sistema (las interfaces, los contratos). Los **constructores** (frameworks, bases de datos) implementan esos planos.

El arquitecto no dice "usa cemento marca X". Dice "esta pared debe soportar 500 kg". El constructor elige el material. Si mañana hay un cemento mejor, solo cambia el constructor, no los planos.

---

## Beneficios concretos

1. **Testabilidad**: Puedes probar la lógica de negocio sin levantar Spring ni la base de datos.
2. **Independencia de frameworks**: Spring es un detalle, no el centro del sistema.
3. **Independencia de la UI**: La lógica no sabe si la consume una API REST, una consola, o una app móvil.
4. **Independencia de la base de datos**: Cambiar de MySQL a MongoDB no toca las reglas de negocio.
5. **Mantenibilidad**: Cada clase tiene una sola responsabilidad y una sola razón para cambiar.

---

## Siguiente paso

Lee [`02_diagrama_capas.md`](02_diagrama_capas.md) para entender visualmente cómo se organizan las capas y qué va en cada una.
