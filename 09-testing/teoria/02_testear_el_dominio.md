# Cómo Testear el Dominio

## Principio

Los tests del dominio son los más simples de escribir y los más valiosos. No necesitan mocks, no necesitan Spring, no necesitan base de datos. Solo necesitan el JDK y JUnit.

Si un test del dominio es difícil de escribir, es una señal de que el dominio tiene demasiadas dependencias externas — una violación de Clean Architecture.

---

## Tests de Value Objects

```java
class EmailTest {

    @Test
    void valid_email_is_created_successfully() {
        // No debería lanzar excepción
        Email email = new Email("ana@universidad.edu");
        assertThat(email.value()).isEqualTo("ana@universidad.edu");
    }

    @Test
    void email_without_at_symbol_throws_exception() {
        assertThatThrownBy(() -> new Email("no-es-un-email"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("no tiene un formato válido");
    }

    @Test
    void null_email_throws_exception() {
        assertThatThrownBy(() -> new Email(null))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void two_emails_with_same_value_are_equal() {
        Email e1 = new Email("ana@uni.edu");
        Email e2 = new Email("ana@uni.edu");
        // Los records implementan equals por valor automáticamente
        assertThat(e1).isEqualTo(e2);
    }
}
```

---

## Tests de Entidades

```java
class StudentTest {

    @Test
    void student_with_gpa_below_3_is_at_risk() {
        Student student = new Student(1L, "Ana", new Email("ana@uni.edu"), new GradePoint(2.8));
        assertThat(student.isAtRisk()).isTrue();
    }

    @Test
    void student_with_gpa_3_or_above_is_not_at_risk() {
        Student student = new Student(1L, "Carlos", new Email("carlos@uni.edu"), new GradePoint(3.0));
        assertThat(student.isAtRisk()).isFalse();
    }

    @Test
    void student_with_gpa_3_5_or_above_is_eligible_for_scholarship() {
        Student student = new Student(1L, "María", new Email("maria@uni.edu"), new GradePoint(3.7));
        assertThat(student.isEligibleForScholarship()).isTrue();
    }

    @Test
    void student_cannot_be_created_without_name() {
        assertThatThrownBy(() ->
            new Student(1L, "", new Email("ana@uni.edu"), new GradePoint(3.0))
        ).isInstanceOf(IllegalArgumentException.class);
    }
}
```

---

## Tests de Reglas de Negocio de Entidades

```java
class CourseTest {

    @Test
    void course_is_full_when_enrollments_reach_max_capacity() {
        Course course = new Course(1L, "Arquitectura", "Desc", 30);
        assertThat(course.isFull(30)).isTrue();
    }

    @Test
    void course_is_not_full_when_enrollments_below_max_capacity() {
        Course course = new Course(1L, "Arquitectura", "Desc", 30);
        assertThat(course.isFull(29)).isFalse();
    }

    @Test
    void available_spots_is_zero_when_course_is_full() {
        Course course = new Course(1L, "Arquitectura", "Desc", 30);
        assertThat(course.availableSpots(30)).isEqualTo(0);
    }

    @Test
    void course_cannot_be_created_with_zero_capacity() {
        assertThatThrownBy(() -> new Course(1L, "Test", "Desc", 0))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
```

---

## Velocidad vs infraestructura

```
Ejecutar StudentTest + CourseTest + EmailTest + GradePointTest
(~20 tests)

Sin Spring Boot: ~30ms ✅
Con @SpringBootTest: ~8000ms ❌ (267x más lento, sin razón)
```

La velocidad importa porque los tests se ejecutan docenas de veces al día.
