# Cómo Testear los Casos de Uso

## Principio

Los tests de casos de uso verifican la **lógica de orquestación**: ¿el caso de uso llama a los puertos correctos en el orden correcto? ¿Respeta las reglas de negocio de la aplicación?

Usamos **Mockito** para simular los puertos de salida (repositorios). No necesitamos base de datos real.

---

## Test del caso de uso RegisterStudent

```java
@ExtendWith(MockitoExtension.class)
class RegisterStudentServiceTest {

    @Mock
    StudentRepository studentRepository;  // ← Puerto de salida mockeado

    @InjectMocks
    RegisterStudentService service;       // ← Sujeto bajo prueba

    @Test
    void registers_student_successfully_when_email_is_unique() {
        // given: el email no existe en el sistema
        given(studentRepository.existsByEmail("ana@uni.edu")).willReturn(false);
        given(studentRepository.save(any(Student.class)))
            .willReturn(new Student(1L, "Ana García", "ana@uni.edu"));

        // when: ejecutamos el caso de uso
        RegisterStudentCommand command = new RegisterStudentCommand("Ana García", "ana@uni.edu");
        Student result = service.execute(command);

        // then: el estudiante fue creado y guardado
        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.name()).isEqualTo("Ana García");
        verify(studentRepository).save(any(Student.class));
    }

    @Test
    void throws_exception_when_email_already_exists() {
        // given: el email YA existe
        given(studentRepository.existsByEmail("ana@uni.edu")).willReturn(true);

        // when / then: el caso de uso lanza excepción y NO guarda nada
        RegisterStudentCommand command = new RegisterStudentCommand("Ana García", "ana@uni.edu");
        assertThatThrownBy(() -> service.execute(command))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("ana@uni.edu");

        verify(studentRepository, never()).save(any());
    }
}
```

---

## Test del caso de uso EnrollStudent

```java
@ExtendWith(MockitoExtension.class)
class EnrollStudentServiceTest {

    @Mock StudentRepository studentRepository;
    @Mock CourseRepository courseRepository;
    @Mock EnrollmentRepository enrollmentRepository;

    @InjectMocks EnrollStudentService service;

    @Test
    void enrolls_student_when_course_has_available_spots() {
        // given
        Student student = new Student(1L, "Ana", "ana@uni.edu");
        Course course = new Course(1L, "Arquitectura", "Desc", 30);

        given(studentRepository.findById(1L)).willReturn(Optional.of(student));
        given(courseRepository.findById(1L)).willReturn(Optional.of(course));
        given(courseRepository.countEnrollmentsByCourseId(1L)).willReturn(10); // hay espacio
        given(enrollmentRepository.existsByStudentIdAndCourseId(1L, 1L)).willReturn(false);
        given(enrollmentRepository.save(any())).willAnswer(inv -> inv.getArgument(0));

        // when
        EnrollStudentCommand command = new EnrollStudentCommand(1L, 1L);
        Long enrollmentId = service.execute(command);

        // then
        verify(enrollmentRepository).save(any(Enrollment.class));
    }

    @Test
    void throws_exception_when_course_is_full() {
        // given
        Student student = new Student(1L, "Ana", "ana@uni.edu");
        Course course = new Course(1L, "Arquitectura", "Desc", 30);

        given(studentRepository.findById(1L)).willReturn(Optional.of(student));
        given(courseRepository.findById(1L)).willReturn(Optional.of(course));
        given(courseRepository.countEnrollmentsByCourseId(1L)).willReturn(30); // LLENO

        // when / then
        EnrollStudentCommand command = new EnrollStudentCommand(1L, 1L);
        assertThatThrownBy(() -> service.execute(command))
            .isInstanceOf(CourseFullException.class);

        verify(enrollmentRepository, never()).save(any());
    }
}
```

---

## El patrón Given-When-Then (BDD)

Estructura recomendada para tests:

```
@Test
void [descripción en lenguaje de negocio]() {
    // given (precondiciones)
    // when (acción)
    // then (verificaciones)
}
```

El nombre del test debe describir el COMPORTAMIENTO, no la implementación:
- ✅ `enrolls_student_when_course_has_available_spots`
- ❌ `testEnrollMethod`
- ❌ `testEnrollStudentService_execute`
