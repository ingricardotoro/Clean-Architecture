package com.universidad.cleanarch.m02.dip;

import com.universidad.cleanarch.m02.dip.correcto.EnrollStudentService;
import com.universidad.cleanarch.m02.dip.correcto.InMemoryStudentRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

@DisplayName("DIP — EnrollStudentService (Depende de abstracciones)")
class EnrollStudentServiceTest {

    @Test
    @DisplayName("Inscribe correctamente usando implementaciones en memoria")
    void enrolls_student_with_in_memory_repositories() {
        // Usamos implementaciones en memoria: SIN MySQL, SIN Spring
        InMemoryStudentRepository studentRepo = new InMemoryStudentRepository();
        var courseRepo = new InMemoryCourseRepo();

        EnrollStudentService service = new EnrollStudentService(studentRepo, courseRepo);

        String result = service.enroll(1L, 10L);

        assertThat(result).contains("Ana García");
        assertThat(result).contains("Arquitectura de Software");
    }

    @Test
    @DisplayName("Lanza excepción si el estudiante no existe")
    void throws_when_student_not_found() {
        InMemoryStudentRepository studentRepo = new InMemoryStudentRepository();
        var courseRepo = new InMemoryCourseRepo();

        EnrollStudentService service = new EnrollStudentService(studentRepo, courseRepo);

        assertThatThrownBy(() -> service.enroll(99L, 10L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("99");
    }

    // Implementación en memoria para el test (sin base de datos)
    static class InMemoryCourseRepo implements com.universidad.cleanarch.m02.dip.correcto.CourseRepository {
        private final Map<Long, String> courses = Map.of(
                10L, "Arquitectura de Software",
                11L, "Patrones de Diseño"
        );

        @Override
        public Optional<String> findNameById(Long id) {
            return Optional.ofNullable(courses.get(id));
        }
    }
}
