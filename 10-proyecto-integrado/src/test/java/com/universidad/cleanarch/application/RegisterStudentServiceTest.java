package com.universidad.cleanarch.application;

import com.universidad.cleanarch.application.command.RegisterStudentCommand;
import com.universidad.cleanarch.application.port.output.StudentRepository;
import com.universidad.cleanarch.application.service.RegisterStudentService;
import com.universidad.cleanarch.domain.model.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.*;

/**
 * Tests del caso de uso RegisterStudent.
 *
 * <p>OBSERVA: Usamos @ExtendWith(MockitoExtension.class) pero NO @SpringBootTest.
 * Mockito simula el repositorio. Spring no está involucrado.
 * Estos tests son rápidos (~5ms cada uno).
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("RegisterStudentService — Caso de Uso")
class RegisterStudentServiceTest {

    @Mock
    StudentRepository studentRepository;

    @InjectMocks
    RegisterStudentService service;

    @Test
    @DisplayName("Registra un estudiante exitosamente cuando el email es único")
    void registers_student_successfully_when_email_is_unique() {
        // given
        given(studentRepository.existsByEmail("ana@uni.edu")).willReturn(false);
        given(studentRepository.save(any(Student.class)))
                .willReturn(new Student(1L, "Ana García", "ana@uni.edu", 0.0));

        // when
        RegisterStudentCommand command = new RegisterStudentCommand("Ana García", "ana@uni.edu");
        Student result = service.execute(command);

        // then
        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.name()).isEqualTo("Ana García");
        assertThat(result.email()).isEqualTo("ana@uni.edu");
        then(studentRepository).should().save(any(Student.class));
    }

    @Test
    @DisplayName("Falla si el email ya está registrado en el sistema")
    void fails_when_email_already_registered() {
        // given
        given(studentRepository.existsByEmail("ana@uni.edu")).willReturn(true);

        // when / then
        RegisterStudentCommand command = new RegisterStudentCommand("Ana García", "ana@uni.edu");
        assertThatThrownBy(() -> service.execute(command))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("ana@uni.edu");

        // Verificar que NO se intentó guardar
        then(studentRepository).should(never()).save(any());
    }

    @Test
    @DisplayName("El nuevo estudiante se crea con GPA inicial de 0.0")
    void new_student_starts_with_zero_gpa() {
        // given
        given(studentRepository.existsByEmail(any())).willReturn(false);
        given(studentRepository.save(any(Student.class)))
                .willAnswer(invocation -> {
                    Student s = invocation.getArgument(0);
                    assertThat(s.gpa()).isEqualTo(0.0); // Verificamos el GPA inicial
                    return new Student(1L, s.name(), s.email(), s.gpa());
                });

        // when
        service.execute(new RegisterStudentCommand("Carlos", "carlos@uni.edu"));

        // then — verificado dentro del willAnswer
    }
}
