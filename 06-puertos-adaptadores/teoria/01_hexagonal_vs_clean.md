# Arquitectura Hexagonal vs Clean Architecture

## Son la misma idea con diferente presentación

Alistair Cockburn inventó la **Arquitectura Hexagonal** (o Ports & Adapters) en 2005.
Robert C. Martin publicó **Clean Architecture** en 2012.

Ambas buscan lo mismo: aislar la lógica de negocio de los detalles técnicos.

---

## Arquitectura Hexagonal

El hexágono representa la aplicación. Sus lados son los "puertos". Los adaptadores se conectan a los puertos.

```
                    [Consola]    [Tests]
                        │           │
                        │ (Adapter) │ (Adapter)
                        ▼           ▼
[Web API] ──► ┌───────────────────────┐ ◄── [Batch Job]
   (Adapter)  │                       │  (Adapter)
              │    LA APLICACIÓN      │
              │    (el hexágono)      │
              │                       │
[Postman] ──► └───────────────────────┘ ──► [Base de Datos]
   (Adapter)         ▲       │            (Adapter)
                     │       └──────────► [Email Service]
                  [Tests]                  (Adapter)
```

**Puertos primarios (izquierda)**: lo que inicia acciones en la aplicación.
**Puertos secundarios (derecha)**: lo que la aplicación usa para hacer su trabajo.

---

## Cómo se mapean a Clean Architecture

| Hexagonal | Clean Architecture |
|---|---|
| Hexágono | Capas Domain + Application |
| Puerto primario | Input Port (`application/port/input/`) |
| Puerto secundario | Output Port (`application/port/output/`) |
| Adaptador primario | Adapter In (`adapter/in/web/`, `adapter/in/cli/`) |
| Adaptador secundario | Adapter Out (`adapter/out/persistence/`, `adapter/out/email/`) |

---

## La ventaja principal: intercambiabilidad

Porque los adaptadores solo conocen los puertos (interfaces), puedes intercambiarlos:

```java
// Hoy: la aplicación se usa vía HTTP
StudentController controller = new StudentController(getStudentService);

// Mañana: la misma aplicación vía línea de comandos
StudentCLI cli = new StudentCLI(getStudentService);

// En tests: la misma aplicación vía test directo
StudentUseCase service = new GetStudentService(inMemoryRepo);
```

`getStudentService` es el MISMO objeto en los tres casos. Solo cambia el adaptador.
