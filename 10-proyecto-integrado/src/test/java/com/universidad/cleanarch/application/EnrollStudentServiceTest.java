package com.universidad.cleanarch.application;

import com.universidad.cleanarch.application.command.EnrollStudentCommand;
import com.universidad.cleanarch.application.port.output.CourseRepository;
import com.universidad.cleanarch.application.port.output.EnrollmentRepository;
import com.universidad.cleanarch.application.port.output.StudentRepository;
import com.universidad.cleanarch.application.service.EnrollStudentService;
import com.universidad.cleanarch.domain.exception.AlreadyEnrolledException;
import com.universidad.cleanarch.domain.exception.CourseFullException;
import com.universidad.cleanarch.domain.exception.StudentNotFoundException;
import com.universidad.cleanarch.domain.model.Course;
import com.universidad.cleanarch.domain.model.Enrollment;
import com.universidad.cleanarch.domain.model.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("EnrollStudentService — Caso de Uso")
class EnrollStudentServiceTest {

    @Mock StudentRepository studentRepository;
    @Mock CourseRepository courseRepository;
    @Mock EnrollmentRepository enrollmentRepository;

    @InjectMocks
    EnrollStudentService service;

    private final Student STUDENT = new Student(1L, "Ana García", "ana@uni.edu", 3.5);
    private final Course  COURSE  = new Course(1L, "Arquitectura", "Desc", 30);

    @Test
    @DisplayName("Inscribe al estudiante cuando hay cupos disponibles")
    void enrolls_student_when_spots_available() {
        // given
        given(studentRepository.findById(1L)).willReturn(Optional.of(STUDENT));
        given(courseRepository.findById(1L)).willReturn(Optional.of(COURSE));
        given(enrollmentRepository.countByCourseId(1L)).willReturn(10);
        given(enrollmentRepository.existsByStudentIdAndCourseId(1L, 1L)).willReturn(false);
        given(enrollmentRepository.save(any())).willAnswer(inv -> {
            Enrollment e = inv.getArgument(0);
            return new Enrollment(99L, e.studentId(), e.courseId(), e.enrollmentDate(), e.status());
        });

        // when
        EnrollStudentCommand command = new EnrollStudentCommand(1L, 1L);
        Enrollment result = service.execute(command);

        // then
        assertThat(result.studentId()).isEqualTo(1L);
        assertThat(result.courseId()).isEqualTo(1L);
        assertThat(result.status()).isEqualTo(Enrollment.EnrollmentStatus.ACTIVE);
        then(enrollmentRepository).should().save(any(Enrollment.class));
    }

    @Test
    @DisplayName("Lanza CourseFullException cuando el curso no tiene cupos")
    void throws_when_course_is_full() {
        // given: el curso tiene exactamente su capacidad máxima (30/30)
        given(studentRepository.findById(1L)).willReturn(Optional.of(STUDENT));
        given(courseRepository.findById(1L)).willReturn(Optional.of(COURSE));
        given(enrollmentRepository.countByCourseId(1L)).willReturn(30); // LLENO

        // when / then
        assertThatThrownBy(() -> service.execute(new EnrollStudentCommand(1L, 1L)))
                .isInstanceOf(CourseFullException.class);

        then(enrollmentRepository).should(never()).save(any());
    }

    @Test
    @DisplayName("Lanza AlreadyEnrolledException cuando el estudiante ya está inscrito")
    void throws_when_student_already_enrolled() {
        // given
        given(studentRepository.findById(1L)).willReturn(Optional.of(STUDENT));
        given(courseRepository.findById(1L)).willReturn(Optional.of(COURSE));
        given(enrollmentRepository.countByCourseId(1L)).willReturn(5);
        given(enrollmentRepository.existsByStudentIdAndCourseId(1L, 1L)).willReturn(true); // ya inscrito

        // when / then
        assertThatThrownBy(() -> service.execute(new EnrollStudentCommand(1L, 1L)))
                .isInstanceOf(AlreadyEnrolledException.class);
    }

    @Test
    @DisplayName("Lanza StudentNotFoundException cuando el estudiante no existe")
    void throws_when_student_not_found() {
        // given
        given(studentRepository.findById(99L)).willReturn(Optional.empty());

        // when / then
        assertThatThrownBy(() -> service.execute(new EnrollStudentCommand(99L, 1L)))
                .isInstanceOf(StudentNotFoundException.class);
    }
}
