# Las Cuatro Capas de Clean Architecture

## Principio organizador

Las capas se organizan por **nivel de abstracción y estabilidad**:
- Las capas internas son más **abstractas y estables** (cambian poco)
- Las capas externas son más **concretas y volátiles** (cambian frecuentemente)

Por eso las dependencias apuntan hacia adentro: lo estable no depende de lo volátil.

---

## Capa 1: Dominio (Entities)

**Contiene:** Las reglas de negocio más fundamentales y universales.

**Características:**
- Java puro. Sin imports de frameworks.
- Contiene entidades, objetos de valor, y excepciones de dominio.
- Es el código más estable del sistema: cambia SOLO cuando cambian las reglas fundamentales del negocio.

**En nuestro proyecto:**
```
domain/
├── model/
│   ├── Student.java         ← Entidad
│   ├── Course.java          ← Entidad
│   ├── Professor.java       ← Entidad
│   └── Enrollment.java      ← Entidad de relación
└── exception/
    ├── StudentNotFoundException.java
    └── CourseFullException.java
```

**Pregunta de verificación:** ¿Si cambias de Spring a Quarkus, necesitas tocar algo en `domain/`? La respuesta debe ser NO.

---

## Capa 2: Aplicación (Use Cases)

**Contiene:** La lógica específica de la aplicación. Qué puede hacer el sistema.

**Características:**
- Solo conoce la capa de Dominio.
- Define los puertos (interfaces) de entrada y salida.
- Los servicios implementan los puertos de entrada.
- No sabe nada de HTTP, SQL, ni frameworks.

**En nuestro proyecto:**
```
application/
├── port/
│   ├── input/               ← Lo que el sistema puede hacer
│   │   ├── EnrollStudentUseCase.java
│   │   ├── RegisterStudentUseCase.java
│   │   └── GetStudentCoursesUseCase.java
│   └── output/              ← Lo que el sistema necesita
│       ├── StudentRepository.java
│       └── CourseRepository.java
└── service/                 ← Implementaciones
    ├── EnrollStudentService.java
    └── RegisterStudentService.java
```

---

## Capa 3: Adaptadores de Interfaz (Interface Adapters)

**Contiene:** Código que traduce entre el mundo exterior y el dominio/aplicación.

**Características:**
- Conoce Aplicación y Dominio.
- Los controllers traducen HTTP → Use Case → HTTP.
- Los adapters de persistencia traducen Use Case → JPA → Use Case.
- No contiene lógica de negocio.

**En nuestro proyecto:**
```
adapter/
├── in/
│   └── web/
│       ├── StudentController.java
│       └── dto/
│           ├── request/RegisterStudentRequest.java
│           └── response/StudentResponse.java
└── out/
    └── persistence/
        ├── StudentJpaAdapter.java
        └── entity/StudentJpaEntity.java
```

---

## Capa 4: Frameworks y Drivers

**Contiene:** Los detalles técnicos concretos.

**Características:**
- Conoce todo, pero el código de las capas internas no la conoce a ella.
- Aquí vive Spring Boot, JPA, Hibernate, H2, el servidor HTTP.
- La configuración de inyección de dependencias conecta las capas.

**En nuestro proyecto:**
```
infrastructure/
├── config/
│   └── BeanConfiguration.java  ← Conecta los adaptadores con los use cases
└── UniversityApplication.java  ← @SpringBootApplication
```

---

## La metáfora del enchufe

Un enchufe (adaptador) conecta un aparato (aplicación) con la red eléctrica (infraestructura). El aparato no sabe si la red es de 110V o 220V. El enchufe hace la traducción. Si cambias de país (infraestructura), cambias el enchufe, no el aparato.
